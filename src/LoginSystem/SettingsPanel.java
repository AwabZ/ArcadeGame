package LoginSystem;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.sound.sampled.*;
import javax.swing.*;
import javax.swing.border.Border;


public class SettingsPanel extends JPanel{

	GameMenuFrame parentFrame;
	
	Image background;
	
	JLabel MusicIncreaseButton;
	JLabel MusicDecreaseButton;
	JLabel AudioIncreaseButton;
	JLabel AudioDecreaseButton;
	//JLabel GamesVelocity;
	
	ImageIcon MusicIncreaseIcon;
	ImageIcon MusicDecreaseIcon;
	ImageIcon AudioDecreaseIcon;
	ImageIcon AudioIncreaseIcon;
	
	Border DecreaseBorder;
	Border IncreaseBorder;
	
	public static int volume = 0;
	
	
	
	SettingsPanel(GameMenuFrame parentFrame){
		this.parentFrame = parentFrame;
		
		background = new ImageIcon("resources/ArcadeBackground5.gif").getImage();
		
		DecreaseBorder = BorderFactory.createLineBorder(Color.RED, 5);
		IncreaseBorder = BorderFactory.createLineBorder(Color.GREEN,5);
		
		MusicIncreaseIcon = new ImageIcon("resources/Increase Audio.gif");
		MusicIncreaseButton = new JLabel();
		MusicIncreaseButton.setIcon(MusicIncreaseIcon);
		MusicIncreaseButton.setText("Increase Music");
		MusicIncreaseButton.setFont(new Font("mv Boli", Font.PLAIN, 15));
		MusicIncreaseButton.setForeground(Color.GREEN);
		MusicIncreaseButton.setIconTextGap(-5);
		MusicIncreaseButton.setHorizontalTextPosition(JLabel.CENTER);
		MusicIncreaseButton.setVerticalTextPosition(JLabel.TOP);
		MusicIncreaseButton.setBorder(IncreaseBorder);
		MusicIncreaseButton.setBounds(1400, 100, 140, 130);
        MusicIncreaseButton.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mousePressed(MouseEvent event) {
				volume = volume + 1;
				parentFrame.setVolume(volume);
				
				playButtonSound();
			}
			
		});
        
        MusicDecreaseIcon = new ImageIcon("resources/Decrease Audio.gif");
		MusicDecreaseButton = new JLabel();
		MusicDecreaseButton.setIcon(MusicDecreaseIcon);
		MusicDecreaseButton.setText("Decrease Music");
		MusicDecreaseButton.setFont(new Font("mv Boli", Font.PLAIN, 15));
		MusicDecreaseButton.setForeground(Color.RED);
		MusicDecreaseButton.setIconTextGap(-5);
		MusicDecreaseButton.setHorizontalTextPosition(JLabel.CENTER);
		MusicDecreaseButton.setVerticalTextPosition(JLabel.TOP);
		MusicDecreaseButton.setBounds(1600, 100, 140, 130);
		MusicDecreaseButton.setBorder(DecreaseBorder);
        MusicDecreaseButton.addMouseListener(new MouseAdapter() {
			
        	@Override
			public void mousePressed(MouseEvent event) {
        		volume = volume - 1;
				parentFrame.setVolume(volume);
				
				playButtonSound();
			}
        	
		});
	
        this.add(MusicDecreaseButton);
		this.add(MusicIncreaseButton);
		this.setLayout(null);
		this.setPreferredSize(new Dimension(parentFrame.getWidth(), parentFrame.getHeight()));
        this.setVisible(true);
        this.setFocusable(true);
	}
	
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		draw(g);
	}
	
	public void draw(Graphics g) {
		Graphics2D g2D = (Graphics2D)g;
		
		g.drawImage(background, 0, 0, this);
		
		g.setColor(new Color(100, 50, 200));
		g.fillRect(1300, 0, 620, 1080);
	}
	
	public void playButtonSound() {
		
	}

	
	
}
