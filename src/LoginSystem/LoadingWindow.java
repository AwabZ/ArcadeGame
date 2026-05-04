package LoginSystem;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.Border;

public class LoadingWindow extends JFrame{

	JProgressBar loadingBar;
	JLabel label;
	ImageIcon image;
	Border border;
	FontMetrics metrics;
	
	static final int SCREEN_WIDTH = 700;
	static final int SCREEN_HEIGHT = 500;
	static final int LOADING_WIDTH = 400;
	static final int LOADING_HEIGHT = 100;
	static final int LABEL_WIDTH = 170;
	static final int LABEL_HEIGHT = 170;
	
	
    LoadingWindow() throws InterruptedException{
    	
    	border = BorderFactory.createLineBorder(Color.BLACK);
    	image = new ImageIcon("resources/loading.png");
    	loadingBar = new JProgressBar(0,100);
    	label = new JLabel();    	
    	
    	label.setIcon(image);
    	//label.setBackground(Color.BLACK);
    	//label.setOpaque(true);
    	label.setBounds((SCREEN_WIDTH - LABEL_WIDTH)/2, 100, LABEL_WIDTH, LABEL_HEIGHT);
    	
    	loadingBar.setValue(0);
        loadingBar.setStringPainted(true);
		loadingBar.setFont(new Font("mv Boli",Font.BOLD,25));
		loadingBar.setForeground(Color.RED);
		loadingBar.setBorder(border);
		loadingBar.setBounds((SCREEN_WIDTH - LOADING_WIDTH)/2, 300, LOADING_WIDTH, LOADING_HEIGHT);
    	
    	this.add(label);
    	this.add(loadingBar);
    	this.setIconImage(image.getImage());
    	this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    	this.setLocationRelativeTo(null);
    	this.setResizable(false);
    	this.setSize(new Dimension(SCREEN_WIDTH,SCREEN_HEIGHT));
    	this.setVisible(true);
    	
    	Load();
    }
    
    public void Load() throws InterruptedException {
    	
    	while(loadingBar.getValue() != 100) {
    		Thread.sleep(100);
    		loadingBar.setValue(loadingBar.getValue()+1);
    	}
    	
    	this.dispose();
    	runGameMenu();
    }
    
    public void runGameMenu() {
    	new GameMenuFrame();
    }
    
    //We need to override the paint method directly because we are specifically drawing over the
    //frame itself, not a component, you'd normally have a "paintComponent" method that has a super of
    //"paintComponents" to set up your g, but since this is the frame itself and not one of its 
    //Components, we override paint, send it to the super class of paint to set up g, then give it to the draw method to use
    
	public void paint(Graphics g) { 
		super.paint(g);
		draw(g);
		
	}
	
	
    //Since we are drawing a string of text specifically that we always want to center, but the string contains an unknown value
	//Can be up to 20 characters long, then we cannot try to perfect a middle spot by setting a specific coordinate
	//Therefore, we just draw the string of text and use FontMetrics to get the exact length in real time after the user had
	//input the username. Through a simple formula, we can easily place it in the middle
	
	public void draw(Graphics g) {
		
		    g.setColor(Color.BLUE);
	        g.setFont(new Font("Times new Roman", Font.BOLD, 20));
	        String message = "Please Standby As your Game Menu Is Loading " + MyFrame.username + "!";
	        FontMetrics metrics = getFontMetrics(g.getFont());
	        int x = (SCREEN_WIDTH - metrics.stringWidth(message)) / 2;
	        int y = 100;
	        g.drawString(message, x, y);
	}
}
