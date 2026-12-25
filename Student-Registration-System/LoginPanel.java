import javax.swing.*;

public class LoginPanel extends JFrame {
    private JPanel mainPanel;
    private JTextField username;
    private JPasswordField password;
    private JButton loginButton;
    private JButton exitButton;

    public LoginPanel() {
        setTitle("Student Registration");
        setSize(400, 300);
        setContentPane(mainPanel);

        loginButton.addActionListener(e -> {
            String usernameInput = username.getText();
            String passwordInput = password.getText();

            if(usernameInput.equals("admin") && passwordInput.equals("admin")) {
                this.dispose();
                new StudentsPanel();
            } else {
                JOptionPane.showMessageDialog(mainPanel, "Failed");
            }
        });

        exitButton.addActionListener(e -> System.exit(0));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
