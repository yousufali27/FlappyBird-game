
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

interface Game {
    public void startGame();

    public void placePipes();

}

public class FlappyBird extends JPanel implements Game, ActionListener, KeyListener {

    // Images
    Image backgroundImg;
    Image birdImg;
    Image topPipeImg;
    Image bottomPipeImg;

    // Objects
    Bird bird;
    ArrayList<Pipe> pipes;

    // Physics
    int velocityX = -4;
    int velocityY = 0;
    int gravity = 1;

    // Timers
    Timer gameLoop;
    Timer pipeTimer;

    // Game State
    boolean gameStarted = false;
    boolean gameOver = false;

    Difficulty difficulty;

    double score = 0;

    // Buttons
    JButton startButton;

    JButton easyButton;
    JButton mediumButton;
    JButton hardButton;

    JButton exitButton;

    public FlappyBird() {

        setPreferredSize(
                Toolkit.getDefaultToolkit().getScreenSize());

        setLayout(null);

        setFocusable(true);

        addKeyListener(this);

        // Load Images
        backgroundImg = new ImageIcon(
                getClass().getResource("/assets/flappybirdbg.png"))
                .getImage();

        birdImg = new ImageIcon(
                getClass().getResource("/assets/flappybird.png"))
                .getImage();

        topPipeImg = new ImageIcon(
                getClass().getResource("/assets/toppipe.png"))
                .getImage();

        bottomPipeImg = new ImageIcon(
                getClass().getResource("/assets/bottompipe.png"))
                .getImage();

        // Bird
        bird = new Bird(birdImg);

        // Pipes
        pipes = new ArrayList<>();

        // START BUTTON
        startButton = new JButton("Start Game");
        add(startButton);

        // EASY BUTTON
        easyButton = new JButton("Easy");
        easyButton.setVisible(false);
        add(easyButton);

        // MEDIUM BUTTON
        mediumButton = new JButton("Medium");
        mediumButton.setVisible(false);
        add(mediumButton);

        // HARD BUTTON
        hardButton = new JButton("Hard");
        hardButton.setVisible(false);
        add(hardButton);

        // EXIT BUTTON
        exitButton = new JButton("Exit Game");
        exitButton.setVisible(false);
        add(exitButton);

        // START BUTTON ACTION
        startButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                startButton.setVisible(false);

                easyButton.setVisible(true);
                mediumButton.setVisible(true);
                hardButton.setVisible(true);

                repaint();
            }
        });

        // EASY MODE
        easyButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                difficulty = new EasyDifficulty();

                velocityX = difficulty.getVelocityX();
                gravity = difficulty.getGravity();

                startGame();

                
            }
        });

        // MEDIUM MODE
        mediumButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                difficulty = new MediumDifficulty();

                velocityX = difficulty.getVelocityX();
                gravity = difficulty.getGravity();

                startGame();
            }
        });

        // HARD MODE
        hardButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                difficulty = new HardDifficulty();

                velocityX = difficulty.getVelocityX();
                gravity = difficulty.getGravity();

                startGame();
            }
        });

        // EXIT BUTTON
        exitButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                System.exit(0);
            }
        });

        // PIPE TIMER
        pipeTimer = new Timer(3000, new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                placePipes();
            }
        });

        // GAME LOOP
        gameLoop = new Timer(1000 / 60, this);
    }

    // START GAME
    public void startGame() {

        bird.y = bird.birdY;

        velocityY = 0;

        pipes.clear();

        score = 0;

        gameStarted = true;

        gameOver = false;

        easyButton.setVisible(false);
        mediumButton.setVisible(false);
        hardButton.setVisible(false);

        exitButton.setVisible(false);

        repaint();

        gameLoop.restart();

        placePipes();

        pipeTimer.restart();

        requestFocusInWindow();
    }
    // CREATE PIPES

@Override
public void placePipes() {
    int openingSpace = difficulty.getPipeGap();
    
    int screenHeight = Constants.baseHeight; 
    
    int pad = 100; 
    
    int minGapY = pad;
    int maxGapY = screenHeight - openingSpace - pad;
    
    int randomGapY = (int) (Math.random() * (maxGapY - minGapY + 1)) + minGapY;

    Pipe topPipe = new Pipe(topPipeImg);
    topPipe.y = randomGapY - topPipe.height; 
    pipes.add(topPipe);

    Pipe bottomPipe = new Pipe(bottomPipeImg);
    bottomPipe.y = randomGapY + openingSpace;
    pipes.add(bottomPipe);
}

    // DRAW
    @Override
    public void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;

        // Better Quality
        g2d.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BILINEAR);

        int currentWidth = getWidth();
        int currentHeight = getHeight();

        // Background
        g.drawImage(
                backgroundImg,
                0,
                0,
                currentWidth,
                currentHeight,
                null);

        // CENTER START BUTTON
        if (!gameStarted) {

            startButton.setBounds(
                    currentWidth / 2 - 75,
                    currentHeight / 2,
                    150,
                    40);
        }

        // LEVEL BUTTONS
        if (!gameStarted
                && easyButton.isVisible()) {

            easyButton.setBounds(
                    currentWidth / 2 - 75,
                    currentHeight / 2 - 60,
                    150,
                    40);

            mediumButton.setBounds(
                    currentWidth / 2 - 75,
                    currentHeight / 2,
                    150,
                    40);

            hardButton.setBounds(
                    currentWidth / 2 - 75,
                    currentHeight / 2 + 50,
                    150,
                    40);
        }

        // Bird Position
        int birdDrawX;
        int birdDrawY;

        // Before Start
        if (!gameStarted) {

            birdDrawX = currentWidth / 2 - 40;
            birdDrawY = currentHeight / 2 - 150;
        }

        // During Game
        else {

            birdDrawX = bird.x * currentWidth / Constants.baseWidth;

            birdDrawY = bird.y * currentHeight / Constants.baseHeight;
        }

        // Draw Bird
        g.drawImage(
                bird.img,
                birdDrawX,
                birdDrawY,
                80,
                60,
                null);

        // Draw Pipes
        for (Pipe pipe : pipes) {

            int pipeX = pipe.x * currentWidth / Constants.baseWidth;

            int pipeY = pipe.y * currentHeight / Constants.baseHeight;

            int pipeWidth = pipe.width * currentWidth / Constants.baseWidth;

            int pipeHeight = pipe.height * currentHeight / Constants.baseHeight;

            g.drawImage(
                    pipe.img,
                    pipeX,
                    pipeY,
                    pipeWidth,
                    pipeHeight,
                    null);
        }

        // SCORE
        g.setColor(Color.WHITE);

        g.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        35));

        if (gameStarted && !gameOver) {

            g.drawString(
                    "Score : " + (int) score,
                    30,
                    50);

            g.drawString(
                    "Level : " + difficulty.getName(),
                    30,
                    100);
        }

        // GAME OVER
        if (gameOver) {

            g.setFont(
                    new Font(
                            "Arial",
                            Font.BOLD,
                            60));

            g.drawString(
                    "GAME OVER",
                    currentWidth / 2 - 200,
                    currentHeight / 2 - 100);

            g.setFont(
                    new Font(
                            "Arial",
                            Font.BOLD,
                            40));

            g.drawString(
                    "Score : " + (int) score,
                    currentWidth / 2 - 100,
                    currentHeight / 2 - 40);

            // Show Buttons
            easyButton.setVisible(true);
            mediumButton.setVisible(true);
            hardButton.setVisible(true);

            exitButton.setVisible(true);

            // Button Positions
            easyButton.setBounds(
                    currentWidth / 2 - 75,
                    currentHeight / 2 + 50,
                    150,
                    40);

            mediumButton.setBounds(
                    currentWidth / 2 - 75,
                    currentHeight / 2 + 110,
                    150,
                    40);

            hardButton.setBounds(
                    currentWidth / 2 - 75,
                    currentHeight / 2 + 170,
                    150,
                    40);

            exitButton.setBounds(
                    currentWidth / 2 - 75,
                    currentHeight / 2 + 230,
                    150,
                    40);
        }
    }

    // MOVE
    void move() {

        velocityY += gravity;

        bird.y += velocityY;

        if (bird.y < 0) {

            bird.y = 0;
        }

        for (int i = 0; i < pipes.size(); i++) {

            Pipe pipe = pipes.get(i);

            pipe.x += velocityX;

            // Score
            if (!pipe.passed
                    && bird.x > pipe.x + pipe.width) {

                score += 0.5;

                pipe.passed = true;
            }

            // Collision
            if (collision(bird, pipe)) {

                gameOver = true;
            }

            // Remove Pipes
            if (pipe.x + pipe.width < 0) {

                pipes.remove(i);

                i--;
            }
        }

        // Bird Fell
        if (bird.y + bird.height >= Constants.baseHeight) {

            gameOver = true;
        }
    }

    // COLLISION
    boolean collision(Bird a, Pipe b) {

        return a.x < b.x + b.width
                && a.x + a.width > b.x
                && a.y < b.y + b.height
                && a.y + a.height > b.y;
    }

    // GAME LOOP
    @Override
    public void actionPerformed(ActionEvent e) {

        if (gameStarted && !gameOver) {

            move();
        }

        if (gameOver) {

            gameLoop.stop();

            pipeTimer.stop();
        }

        repaint();
    }

    // SPACE KEY
    @Override
    public void keyPressed(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_SPACE) {

            if (gameStarted && !gameOver) {
                Sound.play("assets/wing.wav");
                velocityY = -9;
            }
        }

    }

    @Override
    public void keyTyped(KeyEvent e) {
    
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}
