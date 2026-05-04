package LoginSystem;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Random;
import javax.sound.sampled.*;
import javax.swing.*;

public class PongPanel extends JPanel implements ActionListener{
	
	public final int PANEL_WIDTH = 1920; //The Width Of The Panel
	public final int PANEL_HEIGHT = 1080; //The Height Of The Panel
	public final int PADDLE_HEIGHT = 300; //The Height Of Every Paddle
	public final int PADDLE_WIDTH = 50; //The Width Of Every Paddle
	public final int SPACE_BEHIND_PADDLES = 10; //The Empty Space Behind The Paddles
	public final int MOVEMENT_UNIT = 20; //The Amount Of Pixels A Pressed Key Moves Each Paddle
	public final int BALL_DIAMETER = 40;
	
	public int BallX = (int)((PANEL_WIDTH/2) - (BALL_DIAMETER/2)); //Ensures The Ball Starts In The Center Horizontally
	public int BallY = (int)((PANEL_HEIGHT/2) - (BALL_DIAMETER/2)); //Ensures The Ball Starts In The Center Vertically
	public int BallXVelocity;
	public int BallYVelocity; 
	public int BallRandomXDirection;
	public int BallRandomYDirection;
	public int XVelocityModifier = 13;
	public int YVelocityModifier = 13;
	public int Player1Score = 0; //The Current Score Of Player1
	public int Player2Score = 0; //The Current Score Of Player2
	public int Player1Y = (PANEL_HEIGHT/2) - (PADDLE_HEIGHT/2); //Ensures Player1 Is Positioned In The Middle Vertically
	public int Player1X = PADDLE_WIDTH + SPACE_BEHIND_PADDLES; //Ensures Player1 Is At The Left Of The Screen
	public int Player2Y = (PANEL_HEIGHT/2) - (PADDLE_HEIGHT/2); //Ensures Player2 Is Positioned In The Middle Vertically
	public int Player2X = PANEL_WIDTH - PADDLE_WIDTH - SPACE_BEHIND_PADDLES; //Ensures Player2 Is At The Right Of The Screen
	
	boolean player1UpPressed = false;
	boolean player1DownPressed = false;
	boolean player2UpPressed = false;
	boolean player2DownPressed = false;
	boolean running = false; //Determines Whether The Game Is Currently Running Or Not
	
	Color BallColor = Color.ORANGE;
	Color BorderColor = Color.WHITE;
	Color Player1Color = Color.BLUE;
	Color Player2Color = Color.RED;
	
	Timer timer; //The "Game-Loop" that "refreshes" the screen every set amount of milis by calling repaint() and actionPerformed() etc.
	Random random; //Generates a Random int dedicating the starting x and y directions of the ball
	GameMenuFrame parentFrame; //Reference To The GameMenuFrame
	
	File PongPointSoundFile; 
    AudioInputStream PongPointAudioStream;
    Clip PongPointClip;

    File CollisionSoundFile;
    AudioInputStream CollisionAudioStream;
    Clip CollisionClip;
    
    File PongSoundFile;
    AudioInputStream PongAudioStream;
    Clip PongClip;
    
	
	PongPanel(GameMenuFrame parentFrame){
		
		this.parentFrame = parentFrame;
		random = new Random();
		
		this.setBackground(Color.BLACK);
		this.setFocusable(true);
		this.setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
		this.addKeyListener(new MyKeyAdapter());
	}
	

	public void startGame() {
		parentFrame.pauseMenuMusic();
		playPongMusic();
		newBall();
		running = true;
		timer = new Timer(5, this);
		timer.start();
	}
	
	public void move() {
		
		BallX += BallXVelocity;
		BallY += BallYVelocity;
		
		//If Player1 is Pressing On W
		if (player1UpPressed && Player1Y > 0) {
	        Player1Y -= MOVEMENT_UNIT;
	    }
		
		//If Player1 is Pressing On S
	    if (player1DownPressed && Player1Y < PANEL_HEIGHT - PADDLE_HEIGHT) {
	        Player1Y += MOVEMENT_UNIT;
	    }
	    
		//If Player2 is Pressing On UpArrow
	    if (player2UpPressed && Player2Y > 0) {
	        Player2Y -= MOVEMENT_UNIT;
	    }
	    
		//If Player2 is Pressing On DownArrow
	    if (player2DownPressed && Player2Y < PANEL_HEIGHT - PADDLE_HEIGHT) {
	        Player2Y += MOVEMENT_UNIT;
	    }
	}
	
	public void checkCollision() {
		
		//Ball Colliding With top/bottom edges
	    if (BallY <= 0 || BallY >= PANEL_HEIGHT - BALL_DIAMETER) {
	        BallYVelocity = -BallYVelocity;
	        playCollisionSound();
	    }

	    //Ball Colliding With Player 1's paddle
	    if (BallX <= Player1X + PADDLE_WIDTH && BallY >= Player1Y && BallY <= Player1Y + PADDLE_HEIGHT) {
	        BallXVelocity = -BallXVelocity;
	        playCollisionSound();
	    }

	    //Ball Colliding WIth Player 2's paddle
	    if (BallX >= Player2X - BALL_DIAMETER && BallY >= Player2Y && BallY <= Player2Y + PADDLE_HEIGHT) {
	        BallXVelocity = -BallXVelocity;
	        playCollisionSound();
	    }

	    //Ball Goes Past Player 1
	    if (BallX < 0) {
	        Player2Score++;
	        newBall();
	        playPongPointSound();
	    }
	    
	    //Ball Goes Past Player 2
	    if (BallX > PANEL_WIDTH - BALL_DIAMETER) {
	        Player1Score++;
	        newBall();
	        playPongPointSound();
	    }
	}
	
	
	public void newBall() {
		
		 BallX = (PANEL_WIDTH / 2) - (BALL_DIAMETER / 2);
		 BallY = (PANEL_HEIGHT / 2) - (BALL_DIAMETER / 2);

		BallRandomXDirection = random.nextInt(2);
		if(BallRandomXDirection == 0) {
			BallRandomXDirection--;
		}
		setBallXDirection(BallRandomXDirection);
		
		BallRandomYDirection = random.nextInt(2);
		if(BallRandomYDirection == 0) {
			BallRandomYDirection--;
		}
		setBallYDirection(BallRandomYDirection);
	}
	
	
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		draw(g);
	}
	
	public void draw(Graphics g) {
		
		if(running) {
			
			//Drawing The Line In The Middle
			g.setColor(BorderColor);
			int MiddleLineWidth = 5;
			for(int i = 0; i < MiddleLineWidth; i++) {
				g.drawLine(((PANEL_WIDTH/2) - (MiddleLineWidth/2) + i) , 0, ((PANEL_WIDTH/2) - (MiddleLineWidth/2) + i), PANEL_HEIGHT);
			}
			
			//Drawing The Borders Around The Game
			int BorderWidth = 3;
			for(int i = 0; i < BorderWidth; i++) {
				g.drawRect(i, i, PANEL_WIDTH - i, PANEL_HEIGHT - i);
			}
			
			//Drawing Player1's Paddle
			g.setColor(Player1Color);
			g.fillRect(Player1X, Player1Y, PADDLE_WIDTH, PADDLE_HEIGHT);
			
			//Drawing Player2's Paddle
			g.setColor(Player2Color);
			g.fillRect(Player2X, Player2Y, PADDLE_WIDTH, PADDLE_HEIGHT);

			//Drawing The Ball
			g.setColor(BallColor);
			g.fillOval(BallX, BallY, BALL_DIAMETER, BALL_DIAMETER);
			
			//Drawing Player1Score
			checkPlayer1Score(g);
			g.setFont(new Font("mv Boli", Font.BOLD, 50));
			FontMetrics metrics1 = getFontMetrics(g.getFont());
			g.drawString(Player1Score + "",(PANEL_WIDTH - metrics1.stringWidth(Player1Score + ""))/2 - 30, g.getFont().getSize());
			
			//Drawing Player2Score
			checkPlayer2Score(g);
			g.setFont(new Font("mv Boli", Font.BOLD, 50));
			FontMetrics metrics2 = getFontMetrics(g.getFont());
			g.drawString(Player2Score + "",(PANEL_WIDTH - metrics2.stringWidth(Player2Score + ""))/2 + 30, g.getFont().getSize());
			
		}
	}
	
	public void resetGame() {
		newBall();
		resetScores();
		resetPaddles();
		running = false;
		timer.stop();
	}
	
	public void resetScores() {
		Player1Score = 0;
		Player2Score = 0;
	}
	
	public void resetPaddles() {
		Player1Y = (PANEL_HEIGHT/2) - (PADDLE_HEIGHT/2); 
		Player1X = PADDLE_WIDTH + SPACE_BEHIND_PADDLES; 
		Player2Y = (PANEL_HEIGHT/2) - (PADDLE_HEIGHT/2); 
		Player2X = PANEL_WIDTH - PADDLE_WIDTH - SPACE_BEHIND_PADDLES;
	}


	public void checkPlayer1Score(Graphics g) {
		if(Player1Score > Player2Score)
			g.setColor(Color.GREEN);
		else if(Player1Score < Player2Score)
			g.setColor(Color.RED);
		else g.setColor(Color.WHITE);
	}
	
	public void checkPlayer2Score(Graphics g) {
		if(Player2Score > Player1Score)
			g.setColor(Color.GREEN);
		else if(Player2Score < Player1Score)
			g.setColor(Color.RED);
		else g.setColor(Color.WHITE);
	}
	
	public void setBallXDirection(int xDirection) {
		BallXVelocity = xDirection * XVelocityModifier;
	}
	
	public void setBallYDirection(int yDirection) {
		BallYVelocity = yDirection * YVelocityModifier;
	}
	

	@Override
	public void actionPerformed(ActionEvent e) {
			
		if(running) {
			move();
			checkCollision();
		}
		
		repaint();
	}

	
	public void playPongMusic() {
		
		try {
            PongSoundFile = new File("resources/PongMusic.wav");
            PongAudioStream = AudioSystem.getAudioInputStream(PongSoundFile);
            PongClip = AudioSystem.getClip();
            PongClip.open(PongAudioStream);  
            PongClip.start();
            PongClip.loop(Clip.LOOP_CONTINUOUSLY);
        
    } catch(Exception e) {
        System.out.println("Pong Game Audio Error Occurred");
    }
	}
	
	public void pausePongMusic() {
		if(PongClip != null && PongClip.isRunning())
			PongClip.stop();
	}
	
	public void playCollisionSound() {
		
		try {
            CollisionSoundFile = new File("resources/PongCollisionSound.wav");
            CollisionAudioStream = AudioSystem.getAudioInputStream(CollisionSoundFile);
            CollisionClip = AudioSystem.getClip();
            CollisionClip.open(CollisionAudioStream);  
            CollisionClip.start();
        
    } catch(Exception e) {
        System.out.println("Pong Collision Audio Error Occurred");
    }
	}
	
	public void playPongPointSound() {
		
		try {
            PongPointSoundFile = new File("resources/PongScoreSound.wav");
            PongPointAudioStream = AudioSystem.getAudioInputStream(PongPointSoundFile);
            PongPointClip = AudioSystem.getClip();
            PongPointClip.open(PongPointAudioStream);  
            PongPointClip.start();
        
    } catch(Exception e) {
        System.out.println("Pong Point Audio Error Occurred");
    }
	}
	
	
	class MyKeyAdapter extends KeyAdapter{
		
		@Override
		public void keyPressed(KeyEvent e) {
			
			 if (e.getKeyCode() == KeyEvent.VK_W) {
			        player1UpPressed = true;
			    }
			    if (e.getKeyCode() == KeyEvent.VK_S) {
			        player1DownPressed = true;
			    }
			    if (e.getKeyCode() == KeyEvent.VK_UP) {
			        player2UpPressed = true;
			    }
			    if (e.getKeyCode() == KeyEvent.VK_DOWN) {
			        player2DownPressed = true;
			    }
			    
			    if(e.getKeyCode() == KeyEvent.VK_ESCAPE) {
			    	
			    	pausePongMusic();
					parentFrame.resumeMenuMusic();
					resetGame();
					PlayPanel.DefaultArcadeBackground = new ImageIcon("resources/GeneralArcade.png").getImage();
					repaint();
					parentFrame.showPlayPanel();
			    }
		}
		
		@Override
		public void keyReleased(KeyEvent e) {
			
			if (e.getKeyCode() == KeyEvent.VK_W) {
		        player1UpPressed = false;
		    }
		    if (e.getKeyCode() == KeyEvent.VK_S) {
		        player1DownPressed = false;
		    }
		    if (e.getKeyCode() == KeyEvent.VK_UP) {
		        player2UpPressed = false;
		    }
		    if (e.getKeyCode() == KeyEvent.VK_DOWN) {
		        player2DownPressed = false;
		    }
		}
		
	}

	
	
}


