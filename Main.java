import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main {
    public static void main(String[] args) {
        new Main();
    }
    public Main() {
        JFrame f1 = new JFrame("Uncle Joe's Restaurant");
        f1.setSize(900, 600);
        f1.setLayout(null);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f1.setLocationRelativeTo(null);
        f1.getContentPane().setBackground(new Color(245, 245, 245));

        JLabel logo = new JLabel("UJ", SwingConstants.CENTER);
        logo.setBounds(375, 80, 150, 150);
        logo.setOpaque(true);
        logo.setBackground(new Color(29, 158, 117));
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 40));
        f1.add(logo);

        JLabel title = new JLabel("Uncle Joe's", SwingConstants.CENTER);
        title.setBounds(300, 240, 300, 35);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        f1.add(title);

        JLabel subtitle = new JLabel("نظام إدارة المطعم", SwingConstants.CENTER);
        subtitle.setBounds(300, 275, 300, 25);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 18));
        subtitle.setForeground(new Color(120, 120, 120));
        f1.add(subtitle);

        JLabel userLbl = new JLabel("اسم المستخدم");
        userLbl.setBounds(320, 320, 260, 20);
        userLbl.setFont(new Font("Arial", Font.PLAIN, 16));
        f1.add(userLbl);

        JTextField userField = new JTextField();
        userField.setBounds(320, 342, 260, 36);
        f1.add(userField);

        JLabel passLbl = new JLabel("كلمة المرور");
        passLbl.setBounds(320, 390, 260, 20);
        passLbl.setFont(new Font("Arial", Font.PLAIN, 16));
        f1.add(passLbl);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(320, 412, 260, 36);
        f1.add(passField);

        JButton loginBtn = new JButton("تسجيل الدخول");
        loginBtn.setBounds(320, 465, 260, 42);
        loginBtn.setBackground(new Color(29, 158, 117));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFont(new Font("Arial", Font.BOLD, 20));
        loginBtn.setFocusPainted(false);
        loginBtn.setBorderPainted(false);
        f1.add(loginBtn);

        loginBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String user = userField.getText();
                String pass = new String(passField.getPassword());
                if ((user.equals("zozy") && pass.equals("2003")) ||
                        (user.equals("ahmed") && pass.equals("1234")) ||
                        (user.equals("sara") && pass.equals("5678")))  {
                    f1.setVisible(false);
                    new TablesScreen();
                } else {
                    JOptionPane.showMessageDialog(f1, "رجاءً أدخل اسم المستخدم وكلمة المرور");
                }
            }
        });
        f1.setVisible(true);
    }
}