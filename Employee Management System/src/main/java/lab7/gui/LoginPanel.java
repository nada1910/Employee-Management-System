package lab7.gui;

import lab7.*;
import javax.swing.*;

import java.awt.*;
import java.net.URL;

public class LoginPanel extends JPanel implements Refreshable {

    private JTextField userField;
    private JPasswordField passField;
    private JButton loginButton, exitButton;
    private final Manager manager;
    private final MainFrame frame;

    public LoginPanel(MainFrame frame, Manager manager) {
        this.frame = frame;
        this.manager = manager;
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 20)); //NORTH / CENTER / SOUTH
        setBackground(Theme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));// let the main frame's background show through       
        
        JLabel title = new JLabel("Employee Management System", SwingConstants.CENTER);
        title.setFont(Theme.TITLE_FONT);
        title.setForeground(Theme.PRIMARY);
        title.setBorder(BorderFactory.createEmptyBorder(20, 20, 0, 20));
        add(title, BorderLayout.NORTH);

        userField = new JTextField();
        passField = new JPasswordField();
        
        userField.setFont(Theme.BODY_FONT);
        passField.setFont(Theme.BODY_FONT);
        userField.setPreferredSize(new Dimension(320, 40));
        passField.setPreferredSize(new Dimension(320, 40));
        //text fonts
        
        loginButton = new JButton("Login");
        exitButton = new JButton("Exit");

        Theme.styleButton(loginButton);
        Theme.styleDangerButton(exitButton);
        loginButton.setForeground(Theme.TEXT1);
        
 
        loginButton.setFont(Theme.LABEL_FONT);
        exitButton.setFont(Theme.LABEL_FONT);

        loginButton.addActionListener(e -> onLogin());
        exitButton.addActionListener(e -> onExit());
        passField.addActionListener(e -> onLogin());                       // Enter in password = login
        userField.addActionListener(e -> passField.requestFocusInWindow()); // Enter in username -> password

       
        JPanel buttons = new JPanel(new GridLayout(1, 2, 10, 10));//row colomuns and 2 gaps 1 row 2 colomun for 2 buttons
        buttons.setOpaque(false);
        buttons.add(loginButton);
        buttons.add(exitButton);

        JLabel animation = new JLabel(loadIcon("login_animation.gif"), SwingConstants.CENTER);

        JPanel form = new JPanel(new GridBagLayout());//places components in rows and coloumns
        
        form.setOpaque(false);//transparent
        addRow(form, new JLabel("Username"), 0);
        addRow(form, userField, 1);
        addRow(form, new JLabel("Password"), 2);
        addRow(form, passField, 3);
        addRow(form, buttons, 4);
        addRow(form, animation, 5);

        JPanel center = new JPanel(new GridBagLayout());   //placing the form inside another panel to center it because gridbag centers one component
        center.setOpaque(false);
        center.add(form);
        add(center, BorderLayout.CENTER);
    }
    private void addRow(JPanel form, Component c, int row) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        //leaves space above each components
        gbc.insets = new Insets(5, 0, 5, 0);
        form.add(c, gbc);
    }

  private void onLogin() {
        String user = userField.getText().trim(); //gets username as string
        String pass = new String(passField.getPassword()); //gets passwrod as array of char and 
        //converts it to string
        try {
            Validator.validateCredentials(user, pass);
            if (manager.login(user, pass)) {
                frame.showPanel(MainFrame.HOME);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Incorrect username or password.",
                        "Login Failed", JOptionPane.ERROR_MESSAGE);
                passField.setText("");// remove the passwrod from memory
            }
        } catch (ValidationException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Invalid Input", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void onExit() {
        System.exit(0);
    }



 private ImageIcon loadIcon(String fileName) {
        URL url = getClass().getResource("/images/" + fileName);
        if (url == null) {
            System.err.println("Image not found: " + fileName);
            return null;
        }
        return new ImageIcon(url);
    }

 
 
    //runs everytime the app starts and after logout
    @Override
    public void refresh() {
        userField.setText("");
        passField.setText("");
        userField.requestFocusInWindow();
    }
}