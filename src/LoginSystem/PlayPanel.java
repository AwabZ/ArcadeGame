package LoginSystem;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.sound.sampled.*;
import javax.swing.*;

public class PlayPanel extends JPanel{
    
    public static final int SnakeMachineStartingX = 1170;
    public static final int SnakeMachineStartingY = 394;
    public static final int SnakeMachineHeight = 278;
    public static final int SnakeMachineWidth = 198;
    
    public static final int PongMachineStartingX = 716;
    public static final int PongMachineStartingY = 408;
    public static final int PongMachineHeight = 463;
    public static final int PongMachineWidth = 175;
    
    public static final int TicTacToeMachineStartingX = 479;
    public static final int TicTacToeMachineStartingY = 406;
    public static final int TicTacToeMachineHeight = 278;
    public static final int TicTacToeMachineWidth = 196;
    
    public static final int FlappyBirdMachineStartingX = 930;
    public static final int FlappyBirdMachineStartingY = 405;
    public static final int FlappyBirdMachineHeight = 468;
    public static final int FlappyBirdMachineWidth = 198;
    
    public String selectedGame = null;
    public boolean showingInstructions = false;
    
    public static Image DefaultArcadeBackground;
    
    JLabel SnakeHoverLabel;
    JLabel PongHoverLabel;
    JLabel FlappyBirdHoverLabel;
    JLabel TicTacToeHoverLabel;

    File HoverSoundFile;
    AudioInputStream HoverAudioStream;
    Clip HoverClip;
    
    File SelectSoundFile;
    AudioInputStream SelectAudioStream;
    Clip SelectClip;
    
    GameMenuFrame parentFrame;
    
    PlayPanel(GameMenuFrame parentFrame){
        this.parentFrame = parentFrame;

        DefaultArcadeBackground = new ImageIcon("resources/GeneralArcade.png").getImage(); // Updated path
        
        TicTacToeHoverLabel = new JLabel();
        FlappyBirdHoverLabel = new JLabel();
        SnakeHoverLabel = new JLabel();
        PongHoverLabel = new JLabel();
        
        setUpLabel(TicTacToeHoverLabel, TicTacToeMachineStartingX, TicTacToeMachineStartingY, TicTacToeMachineWidth, TicTacToeMachineHeight );
        setUpLabel(FlappyBirdHoverLabel, FlappyBirdMachineStartingX, FlappyBirdMachineStartingY, FlappyBirdMachineWidth, FlappyBirdMachineHeight );
        setUpLabel(SnakeHoverLabel, SnakeMachineStartingX, SnakeMachineStartingY, SnakeMachineWidth, SnakeMachineHeight );
        setUpLabel(PongHoverLabel, PongMachineStartingX, PongMachineStartingY, PongMachineWidth, PongMachineHeight );

        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    switch (selectedGame) {
                        case "Snake":
                            parentFrame.showSnakePanel();
                            break;
                        case "Pong":
                            parentFrame.showPongPanel();
                            break;
                        case "FlappyBird":
                            parentFrame.showFlappyBirdPanel();
                            break;
                        case "TicTacToe":
                            parentFrame.showTicTacToePanel();
                            break;
                    }
                    showingInstructions = false;
                }
               
              if(e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                  DefaultArcadeBackground = new ImageIcon("resources/GeneralArcade.png").getImage(); // Updated path
                  repaint();
                  showingInstructions = false;
              }
            }
        });
        
        this.setLayout(null);
        this.setPreferredSize(new Dimension(parentFrame.getWidth(), parentFrame.getHeight()));
        this.setVisible(true);
        this.setFocusable(true);
    }
    
    public void setUpLabel(JLabel label, int xPos, int yPos, int width, int height) {
        
        label.setBounds(xPos, yPos, width, height);
        label.setBackground(Color.BLACK);
        //label.setOpaque(true);
        label.setVisible(true);
        //label.setVisible(false);
        label.addMouseListener(new MyMouseAdapter());
        this.add(label);
    }

    
      @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            draw(g);
        }
        
        public void draw(Graphics g) {
            g.drawImage(DefaultArcadeBackground, 0, 0, this);
        }
        
        @Override
        public void addNotify() {
            super.addNotify();
            this.requestFocusInWindow();
        }
    
    public class MyMouseAdapter extends MouseAdapter{
        
        @Override
        public void mouseEntered(MouseEvent event) {
            playHoverSound();       

            
            if(event.getSource() == SnakeHoverLabel && !showingInstructions) {
                DefaultArcadeBackground = new ImageIcon("resources/SnakeHover.png").getImage(); // Updated path
                repaint();
            }
            
            if(event.getSource() == PongHoverLabel && !showingInstructions) {
                DefaultArcadeBackground = new ImageIcon("resources/PongArcadeHover.png").getImage(); // Updated path
                repaint();
            }
            
            if(event.getSource() == FlappyBirdHoverLabel && !showingInstructions) {
                DefaultArcadeBackground = new ImageIcon("resources/FlappyBirdArcadeHover.png").getImage(); // Updated path
                repaint();
            }
            
            if(event.getSource() == TicTacToeHoverLabel && !showingInstructions) {
                DefaultArcadeBackground = new ImageIcon("resources/TicTacToeArcadeHover.png").getImage(); // Updated path
                repaint();
            }
        }
        
        @Override
        public void mouseExited(MouseEvent event) {
            
            if(!showingInstructions) {
                DefaultArcadeBackground = new ImageIcon("resources/GeneralArcade.png").getImage(); // Updated path
                repaint();
            }
        }
        
        @Override
        public void mousePressed(MouseEvent event) {
            
            playSelectSound();
            
            if(event.getSource() == SnakeHoverLabel && !showingInstructions) {
                selectedGame = "Snake";
                DefaultArcadeBackground = new ImageIcon("resources/SnakeSelect.png").getImage(); // Updated path
                repaint();
                sleep(1000);
                DefaultArcadeBackground = new ImageIcon("resources/SnakeGameInstructions.png").getImage(); // Updated path
                repaint();
                PlayPanel.this.requestFocusInWindow();
                showingInstructions = true;

            }
            if(event.getSource() == PongHoverLabel && !showingInstructions) {
                selectedGame = "Pong";
                DefaultArcadeBackground = new ImageIcon("resources/PongSelect.png").getImage(); // Updated path
                repaint();
                sleep(1000);
                DefaultArcadeBackground = new ImageIcon("resources/PongGameInstructions.png").getImage(); // Updated path
                repaint();
                PlayPanel.this.requestFocusInWindow();
                showingInstructions = true;

            }
            if(event.getSource() == FlappyBirdHoverLabel && !showingInstructions) {
                selectedGame = "FlappyBird";
                DefaultArcadeBackground = new ImageIcon("resources/FlappyBirdSelect.png").getImage(); // Updated path
                repaint();
                sleep(1000);
                DefaultArcadeBackground = new ImageIcon("resources/FlappyBirdInstructions.png").getImage(); // Updated path
                repaint();
                PlayPanel.this.requestFocusInWindow();
                showingInstructions = true;

            }
            if(event.getSource() == TicTacToeHoverLabel && !showingInstructions) {
                selectedGame = "TicTacToe";
                DefaultArcadeBackground = new ImageIcon("resources/TicTacToeSelect.png").getImage(); // Updated path
                repaint();
                sleep(1000);
                DefaultArcadeBackground = new ImageIcon("resources/TicTacToeInstructions.png").getImage(); // Updated path
                repaint();
                PlayPanel.this.requestFocusInWindow();
                showingInstructions = true;

            }
        }
        
        public void playHoverSound() {
            
        if(!showingInstructions) {
            try {
                HoverSoundFile = new File("resources/Button.wav"); // Updated path
                HoverAudioStream = AudioSystem.getAudioInputStream(HoverSoundFile);
                HoverClip = AudioSystem.getClip();
                HoverClip.open(HoverAudioStream);
                HoverClip.start();
            
            }catch(Exception e) {
                System.out.println("A Hover Sound Error Occurred");
            }
        }
        }
        
        public void playSelectSound() {
            
        if(!showingInstructions) {
            try {
                SelectSoundFile = new File("resources/Accept2.wav"); // Updated path
                SelectAudioStream = AudioSystem.getAudioInputStream(SelectSoundFile);
                SelectClip = AudioSystem.getClip();
                SelectClip.open(SelectAudioStream);
                SelectClip.start();
            
            }catch(Exception e) {
                System.out.println("A Select Sound Error Occurred");
            }
        }
        }
        
        public void sleep(int milis) {
            
            try {
                Thread.sleep(milis);
            }catch(Exception e) {
                System.out.println("A THREAD ERROR OCCURRED IN PLAYPANEL");
            }
        }
    }
}
    