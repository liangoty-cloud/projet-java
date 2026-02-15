import javax.swing.*;
import java.awt.*;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.concurrent.CountDownLatch;

public class Screen {
    private static JFrame frame;
    private static JTextArea logArea;
    private static JPanel buttonPanel;
    private static PrintStream originalOut = System.out;
    private static volatile String selection = null;

    public static void init() {
        SwingUtilities.invokeLater(() -> {
            frame = new JFrame("Screen");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1200, 600);
            frame.setLayout(new BorderLayout());

            JPanel mainPanel = new JPanel(new BorderLayout());

            logArea = new JTextArea();
            logArea.setEditable(false);
            logArea.setLineWrap(true);
            logArea.setWrapStyleWord(true);

            JScrollPane scroll = new JScrollPane(
                    logArea,
                    JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
                    JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

            mainPanel.add(scroll, BorderLayout.CENTER);

            buttonPanel = new JPanel(new BorderLayout());
            mainPanel.add(buttonPanel, BorderLayout.SOUTH);

            frame.add(mainPanel, BorderLayout.CENTER);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            redirectSystemOut();
        });
    }

    private static void redirectSystemOut() {
        final PrintStream orig = originalOut;
        PrintStream tee = new PrintStream(new OutputStream() {
            StringBuilder sb = new StringBuilder();

            @Override
            public void write(int b) {
                orig.write(b);
                char c = (char) b;
                sb.append(c);
                if (c == '\n') {
                    final String line = sb.toString();
                    sb.setLength(0);
                    appendLog(line);
                }
            }
        }, true);
        System.setOut(tee);
        System.setErr(tee);
    }

    public static void appendLog(String text) {
        if (logArea == null)
            return;
        SwingUtilities.invokeLater(() -> {
            logArea.append(text);
            if (!text.endsWith("\n"))
                logArea.append("\n");
            logArea.setCaretPosition(logArea.getDocument().getLength());
        });
    }

    public static String askForSelection(String prompt, String[] options) {
        selection = null;
        CountDownLatch latch = new CountDownLatch(1);
        SwingUtilities.invokeLater(() -> {
            buttonPanel.removeAll();
            // Prompt label at top
            JLabel lbl = new JLabel(prompt);
            buttonPanel.add(lbl, BorderLayout.NORTH);
            // Buttons go into a grid so they can appear on up to two rows and always fit
            int rows = Math.min(2, Math.max(1, options.length));
            int cols = (int) Math.ceil((double) options.length / rows);
            JPanel buttonsGrid = new JPanel(new GridLayout(rows, cols, 6, 6));
            for (String opt : options) {
                JButton b = new JButton(opt);
                b.addActionListener(e -> {
                    selection = opt;
                    latch.countDown();
                });
                buttonsGrid.add(b);
            }
            buttonPanel.add(buttonsGrid, BorderLayout.CENTER);
            buttonPanel.revalidate();
            buttonPanel.repaint();
        });

        try {
            latch.await();
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }

        final String res = selection;
        SwingUtilities.invokeLater(() -> {
            buttonPanel.removeAll();
            buttonPanel.revalidate();
            buttonPanel.repaint();
        });
        return res;
    }
}
