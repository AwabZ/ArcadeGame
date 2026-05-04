package LoginSystem;
import java.awt.*;
import java.io.*;
import javax.sound.sampled.*;
import javax.swing.*;


public class GameMenuFrame extends JFrame{
	

	//static final int SCREEN_WIDTH = GameMenuPanel.SCREEN_WIDTH;
	//static final int SCREEN_HEIGHT = GameMenuPanel.SCREEN_HEIGHT;

	File SoundFile;
	AudioInputStream audioStream;
	public static Clip clip;
	FloatControl AudioControl;
	
	ImageIcon HeaderIcon;
	
	GameMenuPanel gameMenuPanel;
	PlayPanel playPanel;
	SettingsPanel settingsPanel;
	ComingSoonPanel comingSoonPanel;
	SnakePanel snakePanel;
	PongPanel pongPanel;
	TicTacToePanel ticTacToePanel;
	
	CardLayout cardLayout;
	JPanel cardPanel;
	
	GraphicsDevice device;

	GameMenuFrame(){
		
		
		
		HeaderIcon = new ImageIcon("resources/Header.png");
		
		gameMenuPanel = new GameMenuPanel(this);
		settingsPanel = new SettingsPanel(this);
		playPanel = new PlayPanel(this);
		comingSoonPanel = new ComingSoonPanel(this);
		snakePanel = new SnakePanel(this);
		pongPanel = new PongPanel(this);
		ticTacToePanel = new TicTacToePanel(this);
		
		cardLayout = new CardLayout();
		cardPanel = new JPanel(cardLayout);
		
		cardPanel.add(comingSoonPanel, "comingSoon");
		cardPanel.add(settingsPanel, "settings");
		cardPanel.add(playPanel, "play");
		cardPanel.add(gameMenuPanel, "gameMenu");
		cardPanel.add(snakePanel, "snakePanel");
		cardPanel.add(pongPanel, "pongPanel");
		cardPanel.add(ticTacToePanel, "ticTacToePanel");
		
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setResizable(false);
		this.add(cardPanel);
		this.setExtendedState(JFrame.MAXIMIZED_BOTH);
		this.setUndecorated(true);
		this.pack();
		this.setTitle("Awwab's Games");
		this.setLocationRelativeTo(null);
		this.setIconImage(GameMenuPanel.HeaderIcon.getImage());
		
		showGameMenuPanel();
		
		device = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
		device.setFullScreenWindow(this);
		
		this.setVisible(true);
		
		try {
			playMenuMusic();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "An Unexpected Audio Error Occured :( ", "Audio Error", JOptionPane.WARNING_MESSAGE);
	}
	}
	
	public void setVolume(float volume) {
	    if (clip != null && AudioControl != null) {
	        AudioControl.setValue(volume);
	        
	    }
	}

	
	public void playMenuMusic() {
		
	try {	
		SoundFile = new File("resources/ArcadeMusic.wav");
		audioStream = AudioSystem.getAudioInputStream(SoundFile);
		clip = AudioSystem.getClip();
		clip.open(audioStream);	
		
		AudioControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
		
		clip.loop(Clip.LOOP_CONTINUOUSLY);
	}catch(Exception e) {
    	System.out.println("AN ERROR OCCURRED AT 'PLAYMENUMUSIC' AT 'GAMEMENUFRAME'");
    }
		
		//Music from #Uppbeat (free for Creators!):
			//https://uppbeat.io/t/kevin-macleod/bit-shift
			//License code: MNPNLTMZXIR3KC8A
	}
	
	public void pauseMenuMusic() {
	    if (clip != null && clip.isRunning()) {
	        clip.stop();
	    }
	}
	
	public void resumeMenuMusic() {
		clip.start();
		clip.loop(Clip.LOOP_CONTINUOUSLY);
	}
	

	
	
	public void showPlayPanel() {
        cardLayout.show(cardPanel, "play");
	}
	
	public void showSettingsPanel() {
        cardLayout.show(cardPanel, "settings");
	}
	
	public void showComingSoonPanel() {
        cardLayout.show(cardPanel, "comingSoon");
	}
	
	public void showGameMenuPanel() {
        cardLayout.show(cardPanel, "gameMenu");
	}
	
	public void showSnakePanel() {
		cardLayout.show(cardPanel, "snakePanel");
	    snakePanel.requestFocusInWindow();
	    snakePanel.startGame();

	}
	
	public void showPongPanel() {
		cardLayout.show(cardPanel, "pongPanel");
		pongPanel.requestFocusInWindow();
		pongPanel.startGame();
	}
	
	public void showFlappyBirdPanel() {
		
	}
	
	public void showTicTacToePanel() {
		cardLayout.show(ticTacToePanel, "ticTacToePanel");
		ticTacToePanel.requestFocusInWindow();
		ticTacToePanel.startGame();
	}
	
	

}
