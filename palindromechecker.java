import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class palindromechecker extends JFrame {
    
    private JTextField inputField;
    private JButton checkButton;
    private JLabel resultLabel;

    public PalindromeCheckerApp() {
        // Window title
        super("Palindrome Checker App - Welcome Page");

        // Set layout
        setLayout(new FlowLayout());

        // Welcome message
        JLabel welcomeLabel = new JLabel("Welcome to Palindrome Checker!");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(welcomeLabel);

        // Input field
        inputField = new JTextField(20);
        add(inputField);

        // Check button
        checkButton = new JButton("Check");
        add(checkButton);

        // Result label
        resultLabel = new JLabel("");
        add(resultLabel);

        // Button action
        checkButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = inputField.getText();
                if (text.isEmpty()) {
                    resultLabel.setText("Please enter a string!");
                    return;
                }

                if (isPalindrome(text)) {
                    resultLabel.setText("\"" + text + "\" is a palindrome!");
                } else {
                    resultLabel.setText("\"" + text + "\" is not a palindrome.");
                }
            }
        });

        // Window settings
        setSize(350, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // center the window
        setVisible(true);
    }

    // Palindrome check function
    private boolean isPalindrome(String str) {
        str = str.replaceAll("\\s+", "").toLowerCase(); // ignore spaces and case
        int n = str.length();
        for (int i = 0; i < n / 2; i++) {
            if (str.charAt(i) != str.charAt(n - i - 1)) {
                return false;
            }
        }
        return true;
    }

    // Main method
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PalindromeCheckerApp());
    }
}