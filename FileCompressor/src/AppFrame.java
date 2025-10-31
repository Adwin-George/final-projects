import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;

public class AppFrame extends JFrame implements ActionListener {

    JButton compressButton;
    JButton decompressButton;

    public AppFrame() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("File Compressor & Decompressor");
        this.setLayout(null);
        this.setSize(500, 250);
        this.getContentPane().setBackground(new Color(245, 245, 245));

        compressButton = new JButton("Compress File");
        compressButton.setBounds(80, 70, 150, 40);
        compressButton.addActionListener(this);

        decompressButton = new JButton("Decompress File");
        decompressButton.setBounds(260, 70, 150, 40);
        decompressButton.addActionListener(this);

        this.add(compressButton);
        this.add(decompressButton);

        this.setVisible(true);
        this.setLocationRelativeTo(null);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == compressButton) {
            JFileChooser fileChooser = new JFileChooser();
            int response = fileChooser.showOpenDialog(null);

            if (response == JFileChooser.APPROVE_OPTION) {
                File file = new File(fileChooser.getSelectedFile().getAbsolutePath());
                Compressor.compressFile(file.getAbsolutePath());
                JOptionPane.showMessageDialog(null, "File compressed successfully!");
            }
        }

        if (e.getSource() == decompressButton) {
            JFileChooser fileChooser = new JFileChooser();
            int response = fileChooser.showOpenDialog(null);

            if (response == JFileChooser.APPROVE_OPTION) {
                File file = new File(fileChooser.getSelectedFile().getAbsolutePath());
                Decompressor.decompressFile(file.getAbsolutePath());
                JOptionPane.showMessageDialog(null, "File decompressed successfully!");
            }
        }
    }

    public static void main(String[] args) {
        new AppFrame();
    }
}
