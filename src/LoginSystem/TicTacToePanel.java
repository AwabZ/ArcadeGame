package LoginSystem;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Random;
import javax.sound.sampled.*;
import javax.swing.*;

@SuppressWarnings("serial")
public class TicTacToePanel extends JPanel implements ActionListener {
	
	public static final int PANEL_HEIGHT = 1080;
	public static final int PANEL_WIDTH = 1920;
	public static final int AMOUNT_OF_PANELS = 9;
	
	public boolean xWinDetected = false;
	public boolean oWinDetected = false;
	public boolean XTurn; 
	public int OWins = 0;
	public int XWins = 0;
	public boolean running = false;
	
	JLabel[] labels;
	
	ImageIcon DefaultXOBackground;
	ImageIcon XLabel;
	ImageIcon OLabel;
	
	Random random;
	Timer timer;
	GameMenuFrame parentFrame;
	
	File TicTacToeMusicSoundFile;
    AudioInputStream TicTacToeMusicAudioStream;
    Clip TicTacToeMusicClip;
    
    File OccupiedSoundFile;
    AudioInputStream OccupiedAudioStream;
    Clip OccupiedClip;
    
    File WinnerSoundFile;
    AudioInputStream WinnerAudioStream;
    Clip WinnerClip;
    
    JPanel leftPanel;
    JPanel topPanel;
    JPanel rightPanel;
    
	
	TicTacToePanel(GameMenuFrame parentFrame){
		this.parentFrame = parentFrame;
		
		random = new Random();
		
		this.setBackground(Color.BLACK);
		this.setFocusable(true);
		this.setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
		
		this.addKeyListener(new KeyAdapter() {
			
			public void keyPressed(KeyEvent e) {
				if(e.getKeyCode() == KeyEvent.VK_ENTER) {
					resetGame();
				}
			}
			
		});
		
		labels = new JLabel[9];
		for (int i = 0; i < labels.length; i++) {
		    labels[i] = new JLabel();
		    labels[i].setIcon(DefaultXOBackground);
		    
		    labels[i].addMouseListener(new MouseAdapter() {
		    	
		    	@Override
		    	public void mousePressed(MouseEvent e) {
		    		JLabel clickedLabel = (JLabel) e.getSource();
		    		if(XTurn && !isOccupied(clickedLabel) && running) {
		    			clickedLabel.setIcon(XLabel);
		    			XTurn = false;
		    		}
		    		
		    		else { //This is O's Turn
		    			if(!isOccupied(clickedLabel) && running) {
		    				clickedLabel.setIcon(OLabel);
			    			XTurn = true;
		    			}
		    			else {
		    				playOccupiedSound();
		    			}
		    			
		    		}
		    	
		    	}
		    });
		    this.add(labels[i]); 
		}
		

		this.setLayout(new GridLayout());
		this.setVisible(true);
	}

	
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		draw(g);
	}
	
	public void draw(Graphics g) {
		
		if(running) {
			
			if(XTurn) {
				
			}
			
			else {
				
			}
		}
		
		else {
			winner(g);
		}
	}
	
	public void startGame() {
		pauseMenuMusic();
		playTicTacToeMusic();
		XTurn = random.nextBoolean();
		xWinDetected = false;
		oWinDetected = false;
		running = true;
		timer = new Timer(5, this);
		timer.start();
		
	}
	
	public void resetGame() {
		resetScores();
		restartGame();
		
	}
	
	public void resetScores() {
		XWins = 0;
		OWins = 0;
	}

	
	public void restartGame() {
		//You should reset the game without reseting the scores in this scenario.
		
		for(int i = 0; i <= AMOUNT_OF_PANELS; i++) {
			labels[i].setIcon(DefaultXOBackground);
		}
		XTurn = random.nextBoolean();
        xWinDetected = false;
        oWinDetected = false;
		startGame();
	}
	
	public void winner(Graphics g) {
		
		if(xWinDetected) {
			
		}
		else {
			
		}
	}
	
	public void checkWin() {
		checkXWin();
		checkOWin();
	}
	
	public void checkXWin() {
		//X-Middle Straight Vertical Line
		if(labels[1].getIcon() == XLabel && labels[4].getIcon() == XLabel && labels[7].getIcon() == XLabel) {
			xWinDetected = true;
			XWins++;
		}
		//X-First Straight Vertical Line
		if(labels[0].getIcon() == XLabel && labels[3].getIcon() == XLabel && labels[6].getIcon() == XLabel) {
			xWinDetected = true;
			XWins++;
		}
		//X-Last Straight Vertical Line
		if(labels[2].getIcon() == XLabel && labels[5].getIcon() == XLabel && labels[8].getIcon() == XLabel) {
			xWinDetected = true;
			XWins++;
		}
		//X-Top Straight Horizontal Line
		if(labels[0].getIcon() == XLabel && labels[1].getIcon() == XLabel && labels[2].getIcon() == XLabel) {
			xWinDetected = true;
			XWins++;
	    }
		//X-Middle Straight Horizontal Line
		if(labels[3].getIcon() == XLabel && labels[4].getIcon() == XLabel && labels[5].getIcon() == XLabel) {
			xWinDetected = true;
			XWins++;
		}
		//X-Bottom Straight Horizontal Line
		if(labels[6].getIcon() == XLabel && labels[7].getIcon() == XLabel && labels[8].getIcon() == XLabel) {
			xWinDetected = true;
		    XWins++;
		}
		//X-Curved Line \
		if(labels[0].getIcon() == XLabel && labels[4].getIcon() == XLabel && labels[8].getIcon() == XLabel) {
			xWinDetected = true;
			XWins++;
		}
		//X-Curved Line /
		if(labels[2].getIcon() == XLabel && labels[4].getIcon() == XLabel && labels[6].getIcon() == XLabel) {
			xWinDetected = true;
			XWins++;
		}
		
		if(xWinDetected) {
			running = false;
		}
	}
	
	public void checkOWin() {
		//O-Middle Straight Vertical Line
		if(labels[1].getIcon() == OLabel && labels[4].getIcon() == OLabel && labels[7].getIcon() == OLabel) {
			oWinDetected = true;
			OWins++;
		}
		//O-First Straight Vertical Line
		if(labels[0].getIcon() == OLabel && labels[3].getIcon() == OLabel && labels[6].getIcon() == OLabel) {
			oWinDetected = true;
			OWins++;
		}
		//O-Last Straight Vertical Line
		if(labels[2].getIcon() == OLabel && labels[5].getIcon() == OLabel && labels[8].getIcon() == OLabel) {
			oWinDetected = true;
			OWins++;
		}
		//O-Top Straight Horizontal Line
		if(labels[0].getIcon() == OLabel && labels[1].getIcon() == OLabel && labels[2].getIcon() == OLabel) {
			oWinDetected = true;
			OWins++;
	    }
		//O-Middle Straight Horizontal Line
		if(labels[3].getIcon() == OLabel && labels[4].getIcon() == OLabel && labels[5].getIcon() == OLabel) {
			oWinDetected = true;
			OWins++;
		}
		//O-Bottom Straight Horizontal Line
		if(labels[6].getIcon() == OLabel && labels[7].getIcon() == OLabel && labels[8].getIcon() == OLabel) {
			oWinDetected = true;
			OWins++;
		}
		//O-Curved Line \
		if(labels[0].getIcon() == OLabel && labels[4].getIcon() == OLabel && labels[8].getIcon() == OLabel) {
			oWinDetected = true;
			OWins++;
		}
		//O-Curved Line /
		if(labels[2].getIcon() == OLabel && labels[4].getIcon() == OLabel && labels[6].getIcon() == OLabel) {
			oWinDetected = true;
			OWins++;
		}
		
		if(oWinDetected) {
			running = false;
		}
	}
	
	public boolean isOccupied(JLabel label) {
		if(label.getIcon() == XLabel || label.getIcon() == OLabel)
			return true;
		return false;
	}
	
	public void playOccupiedSound() {
		try {
			
			OccupiedSoundFile = new File("resources/PongCollisionSound.wav");
			OccupiedAudioStream = AudioSystem.getAudioInputStream(OccupiedSoundFile);
			OccupiedClip = AudioSystem.getClip();
			OccupiedClip.open(OccupiedAudioStream);  
			OccupiedClip.start();
			
		}catch(Exception e) {
			System.out.println("An Audio Error Occured In 'PlayOccupiedSound' in 'TicTacToePanel' !!");
		}
	}
	
	public void pauseMenuMusic() {
	    if (GameMenuFrame.clip != null && GameMenuFrame.clip.isRunning()) {
	        GameMenuFrame.clip.stop();
	    }
	}
	
	public void resumeMenuMusic() {
		if (GameMenuFrame.clip != null && !GameMenuFrame.clip.isRunning()) {
	        GameMenuFrame.clip.start();
	    }
	}
	
	public void playWinSound() {
		try {
			
			WinnerSoundFile = new File("resources/PongCollisionSound.wav");
			WinnerAudioStream = AudioSystem.getAudioInputStream(WinnerSoundFile);
			WinnerClip = AudioSystem.getClip();
			WinnerClip.open(WinnerAudioStream);  
			WinnerClip.start();
			
		}catch(Exception e) {
			System.out.println("An Audio Error Occured In 'PlayWinSound' in 'TicTacToePanel' !!");
		}
	}

	public void playTicTacToeMusic() {
		try {
			
			 TicTacToeMusicSoundFile = new File("resources/PongMusic.wav");
			 TicTacToeMusicAudioStream = AudioSystem.getAudioInputStream(TicTacToeMusicSoundFile);
			 TicTacToeMusicClip = AudioSystem.getClip();
			 TicTacToeMusicClip.open(TicTacToeMusicAudioStream);  
			 TicTacToeMusicClip.start();
			 TicTacToeMusicClip.loop(Clip.LOOP_CONTINUOUSLY);
	        
		}catch(Exception e) {
			System.out.println("An Audio Error Occured In 'PlayTicTacToeMusic' in 'TicTacToePanel' !!");
		}
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		if(running) {
			checkWin();
			
		}
		repaint();
		
	}
	
	public class MyMouseAdapter extends MouseAdapter{
		
		@Override 
		public void mousePressed(MouseEvent e) {
			
		}
	}
     
	public class LeftPanel extends JPanel{
		
		public LeftPanel(){
			
		}
		
		public void paintComponent(Graphics g) {
			super.paintComponent(g);
			draw(g);
		}
		
		public void draw(Graphics g) {
			
			if(running) {
				
			}
			else {
				
			}
		}
	}
	
	public class RightPanel extends JPanel{
		
		public RightPanel(){
			
		}
		
		public void paintComponent(Graphics g) {
			super.paintComponent(g);
			draw(g);
		}
		
		public void draw(Graphics g) {
			
			if(running) {
				
			}
			else {
				
			}
		}
	}
	
	public class TopPanel extends JPanel{
		
		public TopPanel(){
			
		}
		
		public void paintComponent(Graphics g) {
			super.paintComponent(g);
			draw(g);
		}
		
		public void draw(Graphics g) {
			
			if(running) { //Nobody won yet
				
				if(XTurn) {
					
				}
				
				else {
					
				}
			}
			else { //Someone Won
				winner(g);
			}
		}
	}




	
}


