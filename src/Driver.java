import javax.swing.*;
import java.awt.*;
import impl.*;

class Driver {
  public static void main(String[] args) {
    SwingUtilities.invokeLater(Driver::createAndShowGui);
  }

  private static void createAndShowGui() {
    JFrame frame = new JFrame("Tokenizers");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(1080, 720);
    frame.setLocationRelativeTo(null);

    JPanel panel = new JPanel(new BorderLayout(10, 10));
    panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

    JComboBox<String> dropdown = new JComboBox<>(TokenizerConstants.ALGORITHMS);
    JButton button = new JButton("Run");

    JTextArea corpusTextArea = textArea("This is the corpus.");
    JTextArea inputTextArea = textArea("Input");
    JTextArea output = textArea("");
    output.setEditable(false);

    JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
    inputPanel.add(new JLabel("Select an algorithm:"), BorderLayout.WEST);
    inputPanel.add(dropdown, BorderLayout.CENTER);
    inputPanel.add(button, BorderLayout.EAST);

    JPanel textPanel = new JPanel(new GridLayout(3, 1, 10, 10));
    textPanel.add(titledScrollPane("Training corpus", corpusTextArea));
    textPanel.add(titledScrollPane("Text to tokenize", inputTextArea));
    textPanel.add(titledScrollPane("Output", output));

    panel.add(inputPanel, BorderLayout.NORTH);
    panel.add(textPanel, BorderLayout.CENTER);

    button.addActionListener(e -> {
      String algorithm = (String) dropdown.getSelectedItem();
      try {
        TokenizerContract result = TokenizerStrategy.run(
            algorithm, corpusTextArea.getText(), inputTextArea.getText());
        output.append(result.name() + ": " + result.tokens() + "\n");
        output.append("Decoded: " + result.decoded() + "\n\n");
      } catch (UnsupportedOperationException ex) {
        output.append(ex.getMessage() + "\n\n");
      }
    });
    frame.getRootPane().setDefaultButton(button);

    frame.setContentPane(panel);
    frame.setVisible(true);
  }

  private static JTextArea textArea(String text) {
    JTextArea area = new JTextArea(text);
    area.setLineWrap(true);
    area.setWrapStyleWord(true);
    return area;
  }

  private static JScrollPane titledScrollPane(String title, JTextArea area) {
    JScrollPane scrollPane = new JScrollPane(area);
    scrollPane.setBorder(BorderFactory.createTitledBorder(title));
    return scrollPane;
  }
}