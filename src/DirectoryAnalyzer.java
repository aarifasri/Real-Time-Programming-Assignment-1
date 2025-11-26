import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;

public class DirectoryAnalyzer extends JFrame implements ActionListener {

    JButton selectBtn;
    JLabel resultJava, resultProblems;

    public DirectoryAnalyzer() {
        this.setTitle("Directory Analyzer");
        this.setLayout(new FlowLayout());
        this.setSize(300, 200);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        selectBtn = new JButton("Select Folder");
        selectBtn.addActionListener(this);

        resultJava = new JLabel("Java Files: -");
        resultProblems = new JLabel("Issues Found: -");

        this.add(selectBtn);
        this.add(resultJava);
        this.add(resultProblems);

        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        // Select Folder
        int option = chooser.showOpenDialog(this);

        if (option == JFileChooser.APPROVE_OPTION) {
            File folder = chooser.getSelectedFile();

            if (folder == null || !folder.exists() || !folder.isDirectory()) {
                JOptionPane.showMessageDialog(this, "Invalid folder selected!");
                return;
            }

            // THREAD 1 → Count .java files
            Thread javaThread = new Thread(new JavaFileCounter(folder, resultJava));
            javaThread.start();

            // THREAD 2 → Count problems files
            Thread problemThread = new Thread(new ProblemFileCounter(folder, resultProblems));
            problemThread.start();
        }
    }

    public static void main(String[] args) {
        new DirectoryAnalyzer();
    }
}
