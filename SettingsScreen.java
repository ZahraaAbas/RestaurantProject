import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SettingsScreen {

    public SettingsScreen() {

        JFrame f6 = new JFrame("Uncle Joe's - الإعدادات");
        f6.setSize(900, 600);
        f6.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f6.setLocationRelativeTo(null);
        f6.setLayout(null);
        f6.getContentPane().setBackground(AppSettings.darkMode ? new Color(30, 30, 30) : new Color(245, 245, 245));

        JPanel sidebar = new JPanel();
        sidebar.setBounds(0, 0, 90, 600);
        sidebar.setBackground(AppSettings.darkMode ? new Color(20, 20, 20) : Color.WHITE);
        sidebar.setLayout(null);

        JLabel logo = new JLabel("UJ", SwingConstants.CENTER);
        logo.setBounds(17, 15, 55, 55);
        logo.setOpaque(true);
        logo.setBackground(new Color(29, 158, 117));
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 20));
        sidebar.add(logo);

        String[] navLabels = {"Tables", "Menu", "Orders", "Bill", "Settings"};
        int[] navY = {90, 150, 210, 270, 330};

        for (int i = 0; i < navLabels.length; i++) {
            JLabel nav = new JLabel(navLabels[i], SwingConstants.CENTER);
            nav.setBounds(5, navY[i], 75, 40);
            nav.setFont(new Font("Arial", Font.PLAIN, 12));
            nav.setOpaque(true);
            nav.setBackground(i == 4 ? new Color(225, 245, 238) : (AppSettings.darkMode ? new Color(20, 20, 20) : Color.WHITE));
            nav.setForeground(i == 4 ? new Color(15, 110, 86) : new Color(120, 120, 120));
            nav.setCursor(new Cursor(Cursor.HAND_CURSOR));
            final int idx = i;
            nav.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    f6.setVisible(false);
                    if (idx == 0) new TablesScreen();
                    else if (idx == 1) new MenuScreen(0);
                    else if (idx == 2) new OrdersScreen();
                    else if (idx == 3) new BillScreen(0);
                }
            });
            sidebar.add(nav);
        }
        f6.add(sidebar);

        JLabel pageTitle = new JLabel("الإعدادات");
        pageTitle.setBounds(110, 20, 200, 30);
        pageTitle.setFont(new Font("Arial", Font.BOLD, 18));
        pageTitle.setForeground(AppSettings.darkMode ? Color.WHITE : Color.BLACK);
        f6.add(pageTitle);

        JPanel darkRow = new JPanel();
        darkRow.setBounds(110, 80, 760, 55);
        darkRow.setBackground(AppSettings.darkMode ? new Color(45, 45, 45) : Color.WHITE);
        darkRow.setLayout(null);
        darkRow.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));

        JLabel darkLbl = new JLabel("الوضع الداكن");
        darkLbl.setBounds(15, 15, 300, 25);
        darkLbl.setFont(new Font("Arial", Font.PLAIN, 13));
        darkLbl.setForeground(AppSettings.darkMode ? Color.WHITE : Color.BLACK);
        darkRow.add(darkLbl);

        JButton darkBtn = new JButton(AppSettings.darkMode ? "Off" : "On");
        darkBtn.setBounds(620, 12, 100, 30);
        darkBtn.setBackground(new Color(29, 158, 117));
        darkBtn.setForeground(Color.WHITE);
        darkBtn.setFont(new Font("Arial", Font.BOLD, 12));
        darkBtn.setFocusPainted(false);
        darkBtn.setBorderPainted(false);
        darkRow.add(darkBtn);
        f6.add(darkRow);

        JPanel helpRow = new JPanel();
        helpRow.setBounds(110, 150, 760, 55);
        helpRow.setBackground(AppSettings.darkMode ? new Color(45, 45, 45) : Color.WHITE);
        helpRow.setLayout(null);
        helpRow.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));

        JLabel helpLbl = new JLabel("المساعدة");
        helpLbl.setBounds(15, 15, 300, 25);
        helpLbl.setFont(new Font("Arial", Font.PLAIN, 13));
        helpLbl.setForeground(AppSettings.darkMode ? Color.WHITE : Color.BLACK);
        helpRow.add(helpLbl);

        JButton helpBtn = new JButton("عرض");
        helpBtn.setBounds(620, 12, 100, 30);
        helpBtn.setBackground(new Color(24, 95, 165));
        helpBtn.setForeground(Color.WHITE);
        helpBtn.setFont(new Font("Arial", Font.BOLD, 12));
        helpBtn.setFocusPainted(false);
        helpBtn.setBorderPainted(false);
        helpRow.add(helpBtn);
        f6.add(helpRow);

        JButton logoutBtn = new JButton("تسجيل الخروج");
        logoutBtn.setBounds(110, 220, 760, 50);
        logoutBtn.setBackground(new Color(220, 53, 69));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFont(new Font("Arial", Font.BOLD, 14));
        logoutBtn.setFocusPainted(false);
        logoutBtn.setBorderPainted(false);
        logoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        f6.add(logoutBtn);

        darkBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                AppSettings.darkMode = !AppSettings.darkMode;
                f6.setVisible(false);
                new SettingsScreen();
            }
        });
        helpBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(f6,
                        "للتواصل والدعم:\nzahraaabood27@gmail.com",
                        "المساعدة",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        logoutBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                f6.setVisible(false);
                new Main();
            }
        });
        f6.setVisible(true);
    }
}