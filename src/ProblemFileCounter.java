import javax.swing.*;
import java.io.File;

public class ProblemFileCounter implements Runnable {

    private File folder;
    private JLabel output;

    public ProblemFileCounter(File folder, JLabel output) {
        this.folder = folder;
        this.output = output;
    }

    @Override
    public void run() {
        try {
            int count = 0;

            File[] files = folder.listFiles();
            if (files == null) {
                output.setText("Problems: 0");
                return;
            }

            for (File f : files) {
                if (f.isFile() && f.getName().toLowerCase().contains("problem")) {
                    count++;
                }
            }

            output.setText("Problems: " + count);

        } catch (Exception e) {
            output.setText("Problems: Error");
        }
    }
}
