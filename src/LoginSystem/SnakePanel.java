package LoginSystem;

import javax.sound.sampled.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Properties;
import java.util.Random;

public class SnakePanel extends JPanel implements ActionListener {

    static final int SCREEN_WIDTH = 1920;
    static final int SCREEN_HEIGHT = 1080;
    static final int UNIT_SIZE = 40;
    static final int GAME_UNITS = (SCREEN_WIDTH * SCREEN_HEIGHT) / UNIT_SIZE;
    static final int DELAY = 75;
    
    final int[] x = new int[GAME_UNITS];
    final int[] y = new int[GAME_UNITS];
    int bodyParts = 5;
    int applesEaten = 0;
    int appleX;
    int appleY;
    char direction = 'R';
    boolean running = false;
    Timer timer;
    Random random;
    public GameMenuFrame parentFrame;
    boolean isGameOverSoundPlayed = false;
    
    File MaxScoreSoundFile;
    AudioInputStream MaxScoreAudioStream;
    Clip MaxScoreClip;
    
    File AppleEatenSoundFile;
    AudioInputStream AppleEatenAudioStream;
    Clip AppleEatenClip;
    
    File LossSoundFile;
    AudioInputStream LossAudioStream;
    Clip LossClip;
    
    File SnakeSoundFile;
    AudioInputStream SnakeAudioStream;
    Clip SnakeClip;

    private Properties dbProperties;

    SnakePanel(GameMenuFrame parentFrame) {
        this.parentFrame = parentFrame;
        random = new Random();
        
        loadDatabaseProperties(); // Load database config once upon creation
        
        this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        this.addKeyListener(new MyKeyAdapter());
    }

    private void loadDatabaseProperties() {
        dbProperties = new Properties();
        try (InputStream input = getClass().getResourceAsStream("DatabaseInfo.properties")) {
            if (input == null) {
                System.err.println("CRITICAL ERROR: Unable to find DatabaseInfo.properties");
                return;
            }
            dbProperties.load(input);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Connection getDatabaseConnection() throws SQLException {
        return DriverManager.getConnection(
                dbProperties.getProperty("db.url"),
                dbProperties.getProperty("db.username"),
                dbProperties.getProperty("db.password")
        );
    }
    
    public void startGame() {
        parentFrame.pauseMenuMusic();
        playSnakeMusic();
        newApple();
        running = true;
        timer = new Timer(DELAY, this);
        timer.start();
    }
    
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }
    
    public void draw(Graphics g) {
        if (running) {
            for (int i = 0; i <= SCREEN_WIDTH / UNIT_SIZE; i++) {
                g.drawLine(i * UNIT_SIZE, 0, i * UNIT_SIZE, SCREEN_HEIGHT);
            }
            for (int i = 0; i <= SCREEN_HEIGHT / UNIT_SIZE; i++) {
                g.drawLine(0, i * UNIT_SIZE, SCREEN_WIDTH, i * UNIT_SIZE);
            }
            
            int borderWidth = 5;
            g.setColor(Color.BLUE);
            for (int i = 0; i < borderWidth; i++) {
                g.drawRect(i, i, SCREEN_WIDTH - 1 - UNIT_SIZE - 2 * i, SCREEN_HEIGHT - 1 - UNIT_SIZE - 2 * i);
            }
        
            g.setColor(Color.RED);
            g.fillOval(appleX, appleY, UNIT_SIZE, UNIT_SIZE);
            
            for (int i = 0; i < bodyParts; i++) {
                if (i == 0) {
                    g.setColor(Color.GREEN);
                    g.fillRect(x[i], y[i], UNIT_SIZE, UNIT_SIZE);
                } else {
                    g.setColor(new Color(45, 180, 0));
                    g.fillRect(x[i], y[i], UNIT_SIZE, UNIT_SIZE);
                }
            }
            g.setColor(Color.RED);
            g.setFont(new Font("mv Boli", Font.BOLD, 35));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + applesEaten, (SCREEN_WIDTH - metrics.stringWidth("Score: " + applesEaten)) / 2, g.getFont().getSize());
        } else {
            gameOver(g);
        }
    }
    
    public void newApple() {
        while (true) {
            appleX = random.nextInt((int) ((SCREEN_WIDTH - UNIT_SIZE) / UNIT_SIZE)) * UNIT_SIZE;  
            appleY = random.nextInt((int) ((SCREEN_HEIGHT - UNIT_SIZE) / UNIT_SIZE)) * UNIT_SIZE;

            boolean isOnSnake = false;
            for (int i = 0; i < bodyParts; i++) {
                if (x[i] == appleX && y[i] == appleY) {
                    isOnSnake = true;
                    break;
                }
            }
            if (!isOnSnake) {
                break;
            }
        }
    }
    
    public void move() {
        for (int i = bodyParts; i > 0; i--) {
            x[i] = x[i - 1];
            y[i] = y[i - 1];
        }
        switch (direction) {
            case 'U': y[0] = y[0] - UNIT_SIZE; break;
            case 'D': y[0] = y[0] + UNIT_SIZE; break;
            case 'L': x[0] = x[0] - UNIT_SIZE; break;
            case 'R': x[0] = x[0] + UNIT_SIZE; break;
        }
    }
    
    public void checkApple() {
        if (x[0] == appleX && y[0] == appleY) {
            bodyParts++;
            applesEaten++;
            newApple();
            playAppleSound();
        }
    }
    
    public void checkMaxScore(Graphics g) {
        if (applesEaten > MyFrame.SnakeMaxScore) {
            MyFrame.SnakeMaxScore = applesEaten;
            playMaxScoreSound();
            UpdateMaxScore(applesEaten);
            
            g.setColor(Color.YELLOW);
            g.setFont(new Font("mv Boli", Font.BOLD, 80));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("New Personal Best!!", (SCREEN_WIDTH - metrics.stringWidth("New Personal Best!")) / 2, 300);
        } else {
            playDefeatSound();
        }
    }
    
    // ==========================================
    // REFACTORED DATABASE UPDATE METHOD
    // ==========================================
    public void UpdateMaxScore(int newMax) {
        String query = "UPDATE Accounts SET Snake_Max = ? WHERE username = ?";
        
        try (Connection connection = getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            
            preparedStatement.setInt(1, newMax);
            preparedStatement.setString(2, MyFrame.username);
            
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "An Error Occurred in the DataBase!! ", "DataBase Error", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    public void playDefeatSound() {
        try {
            LossSoundFile = new File("resources/MarioDeath.wav");
            LossAudioStream = AudioSystem.getAudioInputStream(LossSoundFile);
            LossClip = AudioSystem.getClip();
            LossClip.open(LossAudioStream);  
            LossClip.start();
        } catch (Exception e) {
            System.out.println("Loss Sound Error Occurred");
        }
    }
    
    public void playSnakeMusic() {
        try {   
            SnakeSoundFile = new File("resources/SnakeGameMusic.wav");
            SnakeAudioStream = AudioSystem.getAudioInputStream(SnakeSoundFile);
            SnakeClip = AudioSystem.getClip();
            SnakeClip.open(SnakeAudioStream);   
            SnakeClip.loop(Clip.LOOP_CONTINUOUSLY);
        } catch (Exception e) {
            System.out.println("AN ERROR OCCURRED AT 'PLAYMENUMUSIC'");
        }
    }
    
    public void pauseSnakeMusic() {
        if (SnakeClip != null && SnakeClip.isRunning()) {
            SnakeClip.stop();
        }
    }
    
    public void playAppleSound() {
        try {
            AppleEatenSoundFile = new File("resources/MarioCoin.wav");
            AppleEatenAudioStream = AudioSystem.getAudioInputStream(AppleEatenSoundFile);
            AppleEatenClip = AudioSystem.getClip();
            AppleEatenClip.open(AppleEatenAudioStream); 
            AppleEatenClip.start();
        } catch (Exception e) {
            System.out.println("Apple Sound Error Occurred");
        }
    }

    public void playMaxScoreSound() {
        try {
            MaxScoreSoundFile = new File("resources/MarioVictory.wav");
            MaxScoreAudioStream = AudioSystem.getAudioInputStream(MaxScoreSoundFile);
            MaxScoreClip = AudioSystem.getClip();
            MaxScoreClip.open(MaxScoreAudioStream); 
            MaxScoreClip.start();
        } catch (Exception e) {
            System.out.println("Max Score Sound Error Occurred");
        }
    }
    
    public void checkCollision() {
        for (int i = bodyParts; i > 0; i--) 
            if (x[0] == x[i] && y[0] == y[i]) 
                running = false;
            
        if (x[0] < 0) running = false;
        if (x[0] >= SCREEN_WIDTH - UNIT_SIZE) running = false;
        if (y[0] < 0) running = false;
        if (y[0] >= SCREEN_HEIGHT - UNIT_SIZE) running = false;
        
        if (!running) timer.stop();
    }
    
    public void gameOver(Graphics g) {
        pauseSnakeMusic();
        checkMaxScore(g);
        
        g.setColor(Color.RED);
        g.setFont(new Font("mv Boli", Font.BOLD, 75));
        FontMetrics metrics1 = getFontMetrics(g.getFont());
        g.drawString("Game Over", (SCREEN_WIDTH - metrics1.stringWidth("Game Over")) / 2, SCREEN_HEIGHT / 2);
        
        g.setColor(Color.RED);
        g.setFont(new Font("mv Boli", Font.BOLD, 35));
        FontMetrics metrics2 = getFontMetrics(g.getFont());
        g.drawString("Score: " + applesEaten, (SCREEN_WIDTH - metrics2.stringWidth("Score: " + applesEaten)) / 2, g.getFont().getSize());
        
        g.setColor(Color.YELLOW);
        g.setFont(new Font("mv Boli", Font.BOLD, 50));
        FontMetrics metrics3 = getFontMetrics(g.getFont());
        g.drawString("Personal Best: " + MyFrame.SnakeMaxScore, (SCREEN_WIDTH - metrics3.stringWidth("Personal Best: " + MyFrame.SnakeMaxScore)) / 2, SCREEN_HEIGHT / 2 - 150);
        
        g.setColor(Color.MAGENTA);
        g.setFont(new Font("mv Boli", Font.BOLD, 30));
        FontMetrics metrics4 = getFontMetrics(g.getFont());
        g.drawString("Press Esc To Exit", (SCREEN_WIDTH - metrics4.stringWidth("Press Esc To Exit")) / 2, 970);
        
        g.setColor(Color.BLUE);
        g.setFont(new Font("mv Boli", Font.BOLD, 30));
        FontMetrics metrics5 = getFontMetrics(g.getFont());
        g.drawString("Press Enter To Restart", (SCREEN_WIDTH - metrics5.stringWidth("Press Enter To Restart")) / 2, 1000);
    }
    
    public void resetGame() {
        bodyParts = 5;
        applesEaten = 0;
        direction = 'R';
        isGameOverSoundPlayed = false;
        
        for (int i = 0; i < GAME_UNITS; i++) {
            x[i] = 0;
            y[i] = 0;
        }
        
        running = false;
        if (LossClip != null && LossClip.isRunning()) {
            LossClip.stop();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            move();
            checkApple();
            checkCollision();
        } else {
            timer.stop();
        }
        repaint(); 
    }
    
    public class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT: if (direction != 'R') direction = 'L'; break;
                case KeyEvent.VK_RIGHT: if (direction != 'L') direction = 'R'; break;
                case KeyEvent.VK_UP: if (direction != 'D') direction = 'U'; break;
                case KeyEvent.VK_DOWN: if (direction != 'U') direction = 'D'; break;
                case KeyEvent.VK_ESCAPE:
                    if (!running) {
                        pauseSnakeMusic();
                        parentFrame.resumeMenuMusic();
                        resetGame();
                        // PlayPanel.DefaultArcadeBackground = new ImageIcon("resources/GeneralArcade.png").getImage();
                        repaint();
                        parentFrame.showPlayPanel();
                    }
                    break;
                case KeyEvent.VK_ENTER:
                    if (!running) {
                        resetGame();
                        startGame();
                    }
                    break;
            }
        }
    }
}