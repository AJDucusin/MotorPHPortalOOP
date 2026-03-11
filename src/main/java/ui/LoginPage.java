package ui;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import model.Credentials;
import model.Employee;
import service.AuthService;

import utils.PortalColorPalette;

public class LoginPage extends JFrame {
    private final AuthService authService = new AuthService();
    private JTextField usernameTextField = new JTextField();
    private JPasswordField passwordTextField = new JPasswordField();
    private JButton loginButton = new JButton("Login");
    private JLabel messageLabel = new JLabel("Please login to continue.");
    
    public LoginPage() {
        setupLayout();
        loginButton.addActionListener(e -> login());
    }
    
    private void setupLayout() {
        setTitle("MotorPH - Login");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(PortalColorPalette.PRIMARY_COLOR.getColor());
        setLayout(null);
        
        usernameTextField.setBounds(100,80,200,30);
        passwordTextField.setBounds(100,120,200,30);
        loginButton.setBounds(150,170,100,30);
        loginButton.setBackground(PortalColorPalette.SECONDARY_COLOR.getColor());
        loginButton.setForeground(PortalColorPalette.TEXT_PRIMARY_COLOR.getColor());
        messageLabel.setBounds(100,40,250,30);
        messageLabel.setForeground(PortalColorPalette.TEXT_PRIMARY_COLOR.getColor());
        
        add(usernameTextField);
        add(passwordTextField);
        add(loginButton);
        add(messageLabel);
        
        setVisible(true);
    }
    
    private void login() {
        Credentials user = authService.login(
                usernameTextField.getText(),
                new String(passwordTextField.getPassword())
        );
        
        if (user != null) {
            dispose();
            MainPage homePage = new MainPage(user);
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Credentials");
        }
    }
}