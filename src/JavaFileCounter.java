import javax.swing.*;
import java.io.File;

public class JavaFileCounter implements Runnable {

    private File folder;
    private JLabel output;

    public JavaFileCounter(File folder, JLabel output) {
        this.folder = folder;
        this.output = output;
    }

    @Override
    public void run() {
        try {
            int count = 0;

            File[] files = folder.listFiles();
            if (files == null) {
                output.setText("Java Files: 0");
                return;
            }

            for (File f : files) {
                if (f.isFile() && f.getName().endsWith(".java")) {
                    count++;
                }
            }

            output.setText("Java Files: " + count);

        } catch (Exception e) {
            output.setText("Java Files: Error");
        }
    }
}
