package LoginSystem;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

public class MyFrame extends JFrame implements ActionListener {

	TextField EnterUsername;
	JPasswordField EnterPassword;
	JButton Submit;
	JButton SignUp;
	JLabel label;
	ImageIcon image;
	
	public static String username;
	public String password;
	public static volatile int FlappyBirdMaxScore;
	public static volatile int SnakeMaxScore;
	
	static final int SCREEN_WIDTH = 600;
	static final int SCREEN_HEIGHT = 500;
	static final int LABEL_WIDTH = 200;
	static final int LABEL_HEIGHT = 250;
	static final int PASS_WIDTH = 300;
	static final int USER_WIDTH = 300;
	
	private Properties dbProperties;
	
	MyFrame(){
		
		loadDatabaseProperties();
		
		EnterUsername = new TextField();
		EnterPassword = new JPasswordField();
		Submit = new JButton("Submit");
		SignUp = new JButton("Sign Up");
		image = new ImageIcon("resources/Login.png");
		label = new JLabel();
		
		label.setText("Login To Your Account");
		label.setIcon(image);
		label.setHorizontalTextPosition(JLabel.CENTER);
		label.setVerticalTextPosition(JLabel.TOP);
		label.setIconTextGap(10);
		label.setBounds((SCREEN_WIDTH - LABEL_WIDTH)/2, 50, LABEL_WIDTH, LABEL_HEIGHT);
		
		EnterPassword.setFont(new Font("mv Boli", Font.PLAIN, 15));
		EnterPassword.setBackground(Color.BLACK);
		EnterPassword.setForeground(Color.GREEN);
		EnterPassword.setText("Password");
		EnterPassword.setBounds((SCREEN_WIDTH - PASS_WIDTH)/2, 350, PASS_WIDTH, 50);
		
		EnterUsername.setFont(new Font("mv Boli", Font.PLAIN, 15));
		EnterUsername.setBackground(Color.BLACK);
		EnterUsername.setForeground(Color.GREEN);
		EnterUsername.setText("Username");
		EnterUsername.setBounds((SCREEN_WIDTH - USER_WIDTH)/2, 300, USER_WIDTH, 50);
		
		Submit.addActionListener(this);
		Submit.setFont(new Font("Consolas",Font.BOLD,15));
		Submit.setForeground(Color.BLUE);
		Submit.setBounds(180, 400, 100, 50);
		Submit.setFocusable(false);
		
		SignUp.addActionListener(this);
		SignUp.setFont(new Font("Consolas",Font.BOLD,15));
		SignUp.setForeground(Color.RED);
		SignUp.setBounds(290, 400, 150, 50);
		SignUp.setFocusable(false);
		
		this.setSize(new Dimension(SCREEN_WIDTH,SCREEN_HEIGHT));
		this.setLocationRelativeTo(null);
		this.setIconImage(image.getImage());
		this.add(Submit);
		this.add(SignUp);
		this.add(EnterPassword);
		this.add(EnterUsername);
		this.add(label);
		this.setTitle("Login window");
		this.setResizable(false);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLayout(null);
		this.setVisible(true);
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

	@Override
	public void actionPerformed(ActionEvent event) {
		if(event.getSource() == Submit) {
			username = EnterUsername.getText();
			password = String.valueOf(EnterPassword.getPassword());
			
			try {
				boolean exists = checkAccount(username, password);
				
				if(exists) {
					loadMaxScores(username);
					this.dispose();
					JOptionPane.showMessageDialog(null, "Account Found Successfully!", "Success!", JOptionPane.INFORMATION_MESSAGE);
					Thread.sleep(1000);
					new GameMenuFrame(); 
				} else {
					JOptionPane.showMessageDialog(null, "Input Account Was Not Recognized. Try Again", "Unknown Account", JOptionPane.OK_OPTION);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
	
	public boolean checkAccount(String username, String password) {
		String query = "SELECT 1 FROM ACCOUNTS WHERE username = ? AND password = ?";
		
		try (Connection connection = getDatabaseConnection();
			 PreparedStatement preparedStatement = connection.prepareStatement(query)) {
			
			preparedStatement.setString(1, username);
			preparedStatement.setString(2, password);
			
			try (ResultSet resultSet = preparedStatement.executeQuery()) {
				return resultSet.next(); 
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	
	private void loadMaxScores(String username) {
		String query = "SELECT Snake_Max, Flappy_Max FROM Accounts WHERE username = ?";
		
		try (Connection connection = getDatabaseConnection();
			 PreparedStatement preparedStatement = connection.prepareStatement(query)) {
			
			preparedStatement.setString(1, username);
			
			try (ResultSet resultSet = preparedStatement.executeQuery()) {
				if (resultSet.next()) {
					SnakeMaxScore = resultSet.getInt("Snake_Max");
					FlappyBirdMaxScore = resultSet.getInt("Flappy_Max");
					System.out.println("Snake Max Score in MyFrame: " + SnakeMaxScore);
					System.out.println(username);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}