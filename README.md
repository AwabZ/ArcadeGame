# 🕹️ ArcadeGames System:
The ArcadeGames System provides a centralized hub for multiple classic games. Users can create accounts, log in, and compete for high scores. The project emphasizes a high-fidelity user experience with custom image-based components, background music, and interactive sound effects.
### Key Components:
- Authentication System: A secure login and sign-up portal.  
- Persistent Storage: SQL-backed database for user accounts and high-score tracking.  
- Multimedia Integration: Implements the Java Sound API for immersive background music and interactive sound effects.  
- Dynamic GUI: Utilizes CardLayout for seamless transitions between the main menu, settings, and gameplay.

# 🎮 Included Games
## 1. Snake
A classic implementation where the player controls a growing snake to eat apples.

- Features: Random apple generation, collision detection (walls and self), and persistent high-score updates to the database.  

- Controls: Arrow keys for navigation.  

## 2. Pong
A competitive two-player local sports game.

- Features: Physics-based ball collisions, scoring system, and distinct player colors.  

- Controls: Player 1 uses W/S; Player 2 uses Up/Down arrows.  

## ⚠️ Status Updates:
- Tic-Tac-Toe: Core gameplay and win-detection logic are implemented; however, the UI and scoring integration are currently under construction.  

- Flappy Bird: This module is currently a placeholder and is not yet implemented.

# 🛠️ Technical Implementation:
### Graphics & UI:
The project makes extensive use of Graphics2D for custom rendering. A unique feature of the Main Menu is the use of image-based JLabels with MouseAdapters instead of standard buttons, allowing for a more aesthetic, retro-arcade look.  
### Audio Engine:
The system manages audio through the javax.sound.sampled package:
- Background Loops: Continuous arcade music in the menu and game-specific tracks.
- Sound Triggers: Specific events like eating an apple, hitting a paddle, or breaking a record trigger unique WAV files.
### Database Connectivity:
The system uses JDBC to connect to a relational database. It utilizes a DatabaseInfo.properties file for secure configuration of the database URL, username, and password.  
- Account Logic: Validates users using PreparedStatement to prevent SQL injection.
- Score Sync: Automatically fetches and updates Snake_Max and Flappy_Max scores during the session.

# 🚀 How to Run
- Database Setup: Ensure a SQL database is running with an Accounts table containing columns: username, password, Snake_Max, and Flappy_Max.

- Configuration: Update the DatabaseInfo.properties file with your database credentials.

- Resources: Ensure the resources/ folder contains all necessary .png, .gif, and .wav files.

- Main Entry: Run MyFrame.java to start the application at the Login window.  
