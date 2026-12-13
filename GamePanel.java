
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.List;
import javax.swing.JPanel;

public class GamePanel extends JPanel {
    private GameController controller;

    public GamePanel() {
        setPreferredSize(new Dimension(GameController.WIDTH, GameController.HEIGHT));
        setBackground(new Color(20, 24, 36));
        setFocusable(true);
    }

    public void setController(GameController controller) {
        this.controller = controller;
        addKeyListener(controller);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (controller == null) return;

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 18));
        g2.drawString("Puntaje: " + controller.getScore(), 24, 32);
        g2.drawString("Vidas: " + controller.getLives(), GameController.WIDTH - 110, 32);

        boolean[][] bricks = controller.getBricks();
        Color[] rowColors = {
            new Color(239, 71, 111),
            new Color(255, 209, 102),
            new Color(6, 214, 160),
            new Color(17, 138, 178),
            new Color(131, 56, 236)
        };

        for (int r = 0; r < bricks.length; r++) {
            g2.setColor(rowColors[r % rowColors.length]);
            for (int c = 0; c < bricks[r].length; c++) {
                if (bricks[r][c]) {
                    int bx = controller.getBrickOffsetLeft() + c * (controller.getBrickWidth() + controller.getBrickPadding());
                    int by = controller.getBrickOffsetTop() + r * (controller.getBrickHeight() + controller.getBrickPadding());
                    g2.fillRoundRect(bx, by, controller.getBrickWidth(), controller.getBrickHeight(), 8, 8);
                }
            }
        }

        g2.setColor(new Color(248, 249, 250));
        g2.fillRoundRect(controller.getPaddleX(), controller.getPaddleY(),
                controller.getPaddleWidth(), controller.getPaddleHeight(), 10, 10);

        g2.setColor(new Color(255, 183, 3));
        g2.fillOval(controller.getBallX(), controller.getBallY(),
                controller.getBallSize(), controller.getBallSize());

        if (!controller.isRunning()) {
            g2.setColor(new Color(0, 0, 0, 185));
            g2.fillRect(0, 0, GameController.WIDTH, GameController.HEIGHT);

            g2.setColor(Color.WHITE);
            g2.setFont(new Font("SansSerif", Font.BOLD, 32));
            String title = controller.isVictory() ? "¡VICTORIA!"
                    : (controller.isGameOver() ? "GAME OVER" : "ARCADE BREAKOUT");
            drawCenteredString(g2, title, 120);

            g2.setFont(new Font("SansSerif", Font.PLAIN, 18));
            drawCenteredString(g2, "Presiona ESPACIO para jugar | Controles: A / D o Flechas", 160);

            g2.setFont(new Font("SansSerif", Font.BOLD, 20));
            drawCenteredString(g2, "TOP PUNTUACIONES (Archivo Binario)", 220);

            List<ScoreEntry> top = controller.getTopScores();
            g2.setFont(new Font("Monospaced", Font.PLAIN, 17));
            if (top.isEmpty()) {
                drawCenteredString(g2, "Aún no hay puntuaciones guardadas.", 260);
            } else {
                int y = 260;
                for (int i = 0; i < top.size(); i++) {
                    ScoreEntry entry = top.get(i);
                    String line = String.format("%2d. %-10s  %6d pts", i + 1, entry.getPlayerName(), entry.getScore());
                    drawCenteredString(g2, line, y);
                    y += 26;
                }
            }
        }
    }

    private void drawCenteredString(Graphics2D g2, String text, int y) {
        FontMetrics fm = g2.getFontMetrics();
        int x = (GameController.WIDTH - fm.stringWidth(text)) / 2;
        g2.drawString(text, x, y);
    }
}