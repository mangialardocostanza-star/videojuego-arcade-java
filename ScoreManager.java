
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ScoreManager {
    private final File file;
    private final List<ScoreEntry> scores;

    public ScoreManager(String filePath) {
        this.file = new File(filePath);
        this.scores = new ArrayList<>();
        loadScores();
    }

    public void addScore(String playerName, int score) {
        String cleanName = (playerName == null || playerName.trim().isEmpty())
                ? "JUGADOR"
                : playerName.trim().toUpperCase();
        if (cleanName.length() > 10) {
            cleanName = cleanName.substring(0, 10);
        }
        scores.add(new ScoreEntry(cleanName, score));
        Collections.sort(scores);
        if (scores.size() > 10) {
            scores.subList(10, scores.size()).clear();
        }
        saveScores();
    }

    public List<ScoreEntry> getTopScores() {
        return Collections.unmodifiableList(scores);
    }

    private void loadScores() {
        scores.clear();
        if (!file.exists()) {
            return;
        }
        try (DataInputStream dis = new DataInputStream(new BufferedInputStream(new FileInputStream(file)))) {
            int count = dis.readInt();
            for (int i = 0; i < count; i++) {
                String name = dis.readUTF();
                int score = dis.readInt();
                scores.add(new ScoreEntry(name, score));
            }
            Collections.sort(scores);
        } catch (IOException e) {
            System.err.println("No se pudo leer el archivo binario de puntuaciones: " + e.getMessage());
        }
    }

    private void saveScores() {
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }
        try (DataOutputStream dos = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file)))) {
            dos.writeInt(scores.size());
            for (ScoreEntry entry : scores) {
                dos.writeUTF(entry.getPlayerName());
                dos.writeInt(entry.getScore());
            }
        } catch (IOException e) {
            System.err.println("Error al guardar el archivo binario de puntuaciones: " + e.getMessage());
        }
    }
}