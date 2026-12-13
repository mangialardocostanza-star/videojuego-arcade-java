
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.Timer;

public class GameController extends KeyAdapter implements ActionListener {
    public static final int WIDTH = 800;
    public static final int HEIGHT = 600;

    private final GamePanel view;
    private final ScoreManager scoreManager;
    private final Timer timer;

    private boolean running = false;
    private boolean gameOver = false;
    private boolean victory = false;
    private int score = 0;
    private int lives = 3;

    private int paddleX = 340;
    private final int paddleY = 540;
    private final int paddleWidth = 120;
    private final int paddleHeight = 14;
    private boolean moveLeft = false;
    private boolean moveRight = false;

    private int ballX = 392;
    private int ballY = 520;
    private final int ballSize = 16;
    private int ballDX = 4;
    private int ballDY = -4;

    private boolean[][] bricks;
    private final int rows = 5;
    private final int cols = 10;
    private final int brickWidth = 68;
    private final int brickHeight = 22;
    private final int brickPadding = 8;
    private final int brickOffsetTop = 60;
    private final int brickOffsetLeft = 24;

    public GameController(GamePanel view, ScoreManager scoreManager) {
        this.view = view;
        this.scoreManager = scoreManager;
        initBricks();
        this.timer = new Timer(16, this);
        this.timer.start();
    }

    private void initBricks() {
        bricks = new boolean[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                bricks[r][c] = true;
            }
        }
    }

    public void resetGame() {
        score = 0;
        lives = 3;
        gameOver = false;
        victory = false;
        running = true;
        initBricks();
        resetBallAndPaddle();
    }

    private void resetBallAndPaddle() {
        paddleX = (WIDTH - paddleWidth) / 2;
        ballX = WIDTH / 2 - ballSize / 2;
        ballY = paddleY - ballSize - 4;
        ballDX = 4;
        ballDY = -4;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running && !gameOver && !victory) {
            update();
        }
        view.repaint();
    }

    private void update() {
        int paddleSpeed = 8;
        if (moveLeft && paddleX > 0) {
            paddleX = Math.max(0, paddleX - paddleSpeed);
        }
        if (moveRight && paddleX + paddleWidth < WIDTH) {
            paddleX = Math.min(WIDTH - paddleWidth, paddleX + paddleSpeed);
        }

        ballX += ballDX;
        ballY += ballDY;

        if (ballX <= 0 || ballX + ballSize >= WIDTH) {
            ballDX = -ballDX;
        }
        if (ballY <= 0) {
            ballDY = -ballDY;
        }

        Rectangle ballRect = new Rectangle(ballX, ballY, ballSize, ballSize);
        Rectangle paddleRect = new Rectangle(paddleX, paddleY, paddleWidth, paddleHeight);
        if (ballRect.intersects(paddleRect) && ballDY > 0) {
            ballDY = -ballDY;
            int hitPos = (ballX + ballSize / 2) - (paddleX + paddleWidth / 2);
            ballDX = Math.max(-6, Math.min(6, hitPos / 10));
            if (ballDX == 0) ballDX = 2;
        }

        boolean anyBrickLeft = false;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (bricks[r][c]) {
                    anyBrickLeft = true;
                    int bx = brickOffsetLeft + c * (brickWidth + brickPadding);
                    int by = brickOffsetTop + r * (brickHeight + brickPadding);
                    Rectangle brickRect = new Rectangle(bx, by, brickWidth, brickHeight);

                    if (ballRect.intersects(brickRect)) {
                        bricks[r][c] = false;
                        ballDY = -ballDY;
                        score += 100;
                        break;
                    }
                }
            }
        }

        if (!anyBrickLeft) {
            victory = true;
            running = false;
            promptAndSaveScore("¡Ganaste! Ingresa tu nombre para guardar tu puntaje:");
            return;
        }

        if (ballY > HEIGHT) {
            lives--;
            if (lives <= 0) {
                gameOver = true;
                running = false;
                promptAndSaveScore("Game Over. Ingresa tu nombre para guardar tu puntaje:");
            } else {
                resetBallAndPaddle();
            }
        }
    }

    private void promptAndSaveScore(String message) {
        String name = JOptionPane.showInputDialog(view, message, "Guardar Puntuación", JOptionPane.PLAIN_MESSAGE);
        if (name != null) {
            scoreManager.addScore(name, score);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_LEFT || code == KeyEvent.VK_A) {
            moveLeft = true;
        } else if (code == KeyEvent.VK_RIGHT || code == KeyEvent.VK_D) {
            moveRight = true;
        } else if (code == KeyEvent.VK_SPACE) {
            if (!running) {
                resetGame();
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_LEFT || code == KeyEvent.VK_A) {
            moveLeft = false;
        } else if (code == KeyEvent.VK_RIGHT || code == KeyEvent.VK_D) {
            moveRight = false;
        }
    }

    public boolean isRunning() { return running; }
    public boolean isGameOver() { return gameOver; }
    public boolean isVictory() { return victory; }
    public int getScore() { return score; }
    public int getLives() { return lives; }
    public int getPaddleX() { return paddleX; }
    public int getPaddleY() { return paddleY; }
    public int getPaddleWidth() { return paddleWidth; }
    public int getPaddleHeight() { return paddleHeight; }
    public int getBallX() { return ballX; }
    public int getBallY() { return ballY; }
    public int getBallSize() { return ballSize; }
    public boolean[][] getBricks() { return bricks; }
    public int getBrickWidth() { return brickWidth; }
    public int getBrickHeight() { return brickHeight; }
    public int getBrickPadding() { return brickPadding; }
    public int getBrickOffsetTop() { return brickOffsetTop; }
    public int getBrickOffsetLeft() { return brickOffsetLeft; }
    public List<ScoreEntry> getTopScores() { return scoreManager.getTopScores(); }
}