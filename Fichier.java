import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.nio.charset.StandardCharsets;

public class Fichier {

    private final File file;

    public Fichier(String path) {
        this.file = new File(path);
    }

    // ---------- Private helper ----------
    private String[] readLines() throws IOException {
        StringBuilder content = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        new FileInputStream(file),
                        StandardCharsets.UTF_8))) {

            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        }

        String text = content.toString();

        // Remove UTF-8 BOM if present
        if (!text.isEmpty() && text.charAt(0) == '\uFEFF') {
            text = text.substring(1);
        }

        return text.split("\\R");
    }

    // ---------- Public API ----------

    public String[] splitStringByNewLine() throws IOException {
        return readLines();
    }

    public double[] splitDoubleByNewLine() throws IOException {
        String[] lines = readLines();
        double[] result = new double[lines.length];

        for (int i = 0; i < lines.length; i++) {
            result[i] = Double.parseDouble(lines[i].trim());
        }

        return result;
    }

    public String[][] splitString() throws IOException {
        String[] lines = readLines();
        String[][] result = new String[lines.length][];

        for (int i = 0; i < lines.length; i++) {
            result[i] = lines[i].split(",");
        }

        return result;
    }

    public int[][] splitInt() throws IOException {
        String[] lines = readLines();
        int[][] result = new int[lines.length][];

        for (int i = 0; i < lines.length; i++) {
            String[] values = lines[i].split(",");
            result[i] = new int[values.length];

            for (int j = 0; j < values.length; j++) {
                result[i][j] = Integer.parseInt(values[j].trim());
            }
        }

        return result;
    }
}
