package LoginSystem;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.sound.sampled.*;
import javax.swing.*;


public class GameMenuPanel extends JPanel{
	
	//static final int SCREEN_WIDTH = 1340;
	//static final int SCREEN_HEIGHT = 688;
	static final int HEADER_LABEL_WIDTH = 150;
	static final int HEADER_LABEL_HEIGHT = 150;
	static final int BUTTONS_WIDTH = 450;
	
	/*I am here using JLabels instead of buttons by making JLabels use the MousePressed method
	Of the MouseListener, and I am doing this because the images of labels look much better
	Than those of buttons. I came up with this on my own so it makes me feel pretty good too!
	*/
	
	JLabel SettingsLabel;
	JLabel ComingSoonLabel;
	JLabel SwitchAccountLabel;
	JLabel GamesLabel;
	JLabel QuitLabel;
	JLabel HeaderLabel;
	
	ImageIcon ComingSoonIcon;
	ImageIcon SwitchAccountIcon;
	static ImageIcon HeaderIcon;
	ImageIcon SettingsIcon;
	ImageIcon QuitIcon;
	ImageIcon GamesIcon;
	
    Image background;
    GameMenuFrame parentFrame;

    public GameMenuPanel(GameMenuFrame parentFrame) {
    	
    	this.parentFrame = parentFrame;
    	
    	GamesIcon = new ImageIcon("resources/PlayBig.gif");
    	GamesLabel = new JLabel();
    	GamesLabel.setIcon(GamesIcon);
    	
    	SettingsIcon = new ImageIcon("resources/SettingsBig.gif");
    	SettingsLabel = new JLabel();
    	SettingsLabel.setIcon(SettingsIcon);
    	
    	ComingSoonIcon = new ImageIcon("resources/ComingSoonBig.gif");
    	ComingSoonLabel = new JLabel();
    	ComingSoonLabel.setIcon(ComingSoonIcon);
    	
        QuitIcon = new ImageIcon("resources/ExitBig.gif");
    	QuitLabel = new JLabel();
    	QuitLabel.setIcon(QuitIcon);
    	
    	SwitchAccountIcon = new ImageIcon("resources/SwitchAccountBig.gif");
    	SwitchAccountLabel = new JLabel();
    	SwitchAccountLabel.setIcon(SwitchAccountIcon);
    	
    	
    	GamesLabel.setBounds(1100, 465, BUTTONS_WIDTH, 193);
    	SettingsLabel.setBounds(1100, 660, BUTTONS_WIDTH, 133);
    	ComingSoonLabel.setBounds(1100, 790, BUTTONS_WIDTH, 99);
    	SwitchAccountLabel.setBounds(1100, 900, BUTTONS_WIDTH, 122);
    	QuitLabel.setBounds(150, 270, 300, 161);
    	
    	
    	GamesLabel.addMouseListener(new MyMouseAdapter());
    	SettingsLabel.addMouseListener(new MyMouseAdapter());
    	ComingSoonLabel.addMouseListener(new MyMouseAdapter());
    	SwitchAccountLabel.addMouseListener(new MyMouseAdapter());
    	QuitLabel.addMouseListener(new MyMouseAdapter());


    	HeaderLabel = new JLabel();
		HeaderIcon = new ImageIcon("resources/AWABLOGO1SMALL.png");
		HeaderLabel.setIcon(HeaderIcon);
		HeaderLabel.setBounds(635, 110, HEADER_LABEL_WIDTH, HEADER_LABEL_HEIGHT);

        background = new ImageIcon("resources/ArcadeBackground1.gif").getImage();
        
        //this.add(HeaderLabel);
        this.add(GamesLabel);
        this.add(QuitLabel);
        this.add(SwitchAccountLabel);
        this.add(ComingSoonLabel);
        this.add(SettingsLabel);
        this.setLayout(null);
        this.setPreferredSize(new Dimension(parentFrame.getWidth(), parentFrame.getHeight()));
        this.setVisible(true);
        this.setFocusable(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }
    
    public void draw(Graphics g) {
    	g.drawImage(background, 0, 0, this);
    }


	
   public class MyMouseAdapter extends MouseAdapter{
		
		File SoundFile;
		AudioInputStream audioStream;
		Clip clip;
		
		
		@Override
		public void mouseEntered(MouseEvent event) {
			
			try {
				playSound();
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		}
		
		@Override
		public void mousePressed(MouseEvent event) {
			
			if(event.getSource()==GamesLabel) {
				 parentFrame.showPlayPanel();
			}
			
			if(event.getSource()==QuitLabel) {
				System.exit(0);
			}
			
			if(event.getSource()==SwitchAccountLabel) {
				parentFrame.dispose();
				new MyFrame();
			}
						
			if(event.getSource()==ComingSoonLabel) {
				parentFrame.showComingSoonPanel();
			}
			
			if(event.getSource()==SettingsLabel) {
				parentFrame.showSettingsPanel();
			}
		}
		
		public void playSound() throws UnsupportedAudioFileException, IOException, LineUnavailableException {
			SoundFile = new File("resources/ButtonSound.wav");
			audioStream = AudioSystem.getAudioInputStream(SoundFile);
			clip = AudioSystem.getClip();
			clip.open(audioStream);
			
			clip.start();
			
		}
		
		public void playButtonSound() {
			
		}
	}
	
	
}

