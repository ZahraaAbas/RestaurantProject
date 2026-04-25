import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TablesScreen {
    public TablesScreen() {

        JFrame f2 = new JFrame("Uncle Joe's - الطاولات");
        f2.setSize(900, 600);
        f2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f2.setLocationRelativeTo(null);
        f2.setLayout(null);
        f2.getContentPane().setBackground(AppSettings.darkMode ? new Color(30, 30, 30) : new Color(245, 245, 245));
        JPanel sidebar = new JPanel();
        sidebar.setBounds(0, 0, 90, 600);
        sidebar.setBackground(AppSettings.darkMode ? new Color(20, 20, 20) : Color.WHITE);
        sidebar.setLayout(null);

        JLabel logoLbl = new JLabel("UJ", SwingConstants.CENTER);
        logoLbl.setBounds(20, 15, 55, 55);
        logoLbl.setOpaque(true);
        logoLbl.setBackground(new Color(29, 158, 117));
        logoLbl.setForeground(Color.WHITE);
        logoLbl.setFont(new Font("Arial", Font.BOLD, 20));
        sidebar.add(logoLbl);

        // nav items without loop
        JLabel nav1 = new JLabel("Tables", SwingConstants.CENTER);
        nav1.setBounds(5, 90, 75, 40);
        nav1.setFont(new Font("Arial", Font.PLAIN, 12));
        nav1.setOpaque(true);
        nav1.setBackground(new Color(225, 245, 238));
        nav1.setForeground(new Color(15, 110, 86));
        sidebar.add(nav1);

        JLabel nav2 = new JLabel("Menu", SwingConstants.CENTER);
        nav2.setBounds(5, 150, 75, 40);
        nav2.setFont(new Font("Arial", Font.PLAIN, 12));
        nav2.setOpaque(true);
        nav2.setBackground(Color.WHITE);
        nav2.setForeground(new Color(120, 120, 120));
        nav2.setCursor(new Cursor(Cursor.HAND_CURSOR));
        nav2.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                f2.setVisible(false);
                new MenuScreen(0);
            }
        });
        sidebar.add(nav2);

        JLabel nav3 = new JLabel("Orders", SwingConstants.CENTER);
        nav3.setBounds(5, 210, 75, 40);
        nav3.setFont(new Font("Arial", Font.PLAIN, 12));
        nav3.setOpaque(true);
        nav3.setBackground(Color.WHITE);
        nav3.setForeground(new Color(120, 120, 120));
        nav3.setCursor(new Cursor(Cursor.HAND_CURSOR));
        nav3.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                f2.setVisible(false);
                new OrdersScreen();
            }
        });
        sidebar.add(nav3);

        JLabel nav4 = new JLabel("Bill", SwingConstants.CENTER);
        nav4.setBounds(5, 270, 75, 40);
        nav4.setFont(new Font("Arial", Font.PLAIN, 12));
        nav4.setOpaque(true);
        nav4.setBackground(Color.WHITE);
        nav4.setForeground(new Color(120, 120, 120));
        nav4.setCursor(new Cursor(Cursor.HAND_CURSOR));
        nav4.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                f2.setVisible(false);
                new BillScreen(0);
            }
        });
        sidebar.add(nav4);

        JLabel nav5 = new JLabel("Settings", SwingConstants.CENTER);
        nav5.setBounds(5, 330, 75, 40);
        nav5.setFont(new Font("Arial", Font.PLAIN, 12));
        nav5.setOpaque(true);
        nav5.setBackground(Color.WHITE);
        nav5.setForeground(new Color(120, 120, 120));
        nav5.setCursor(new Cursor(Cursor.HAND_CURSOR));
        nav5.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                f2.setVisible(false);
                new SettingsScreen();
            }
        });
        sidebar.add(nav5);
        f2.add(sidebar);

        JLabel pageTitle = new JLabel("الطاولات");
        pageTitle.setBounds(110, 20, 200, 30);
        pageTitle.setFont(new Font("Arial", Font.BOLD, 18));
        f2.add(pageTitle);

        String[] statusLabels = {
                "فارغة","فارغة","مشغولة","فارغة","انتظار","مشغولة",
                "فارغة","فارغة","مشغولة","فارغة","فارغة","انتظار"
        };
        Color[] bgColors = {
                new Color(225,245,238), new Color(225,245,238), new Color(252,235,235),
                new Color(225,245,238), new Color(250,238,218), new Color(252,235,235),
                new Color(225,245,238), new Color(225,245,238), new Color(252,235,235),
                new Color(225,245,238), new Color(225,245,238), new Color(250,238,218)
        };
        Color[] textColors = {
                new Color(15,110,86), new Color(15,110,86), new Color(163,45,45),
                new Color(15,110,86), new Color(133,79,11), new Color(163,45,45),
                new Color(15,110,86), new Color(15,110,86), new Color(163,45,45),
                new Color(15,110,86), new Color(15,110,86), new Color(133,79,11)
        };

        for (int i = 0; i < 12; i++) {
            int x = 110 + (i % 4) * 185;
            int y = 100 + (i / 4) * 95;
            final int tableNum = i + 1;
            final int idx = i;

            JButton table = new JButton(
                    "طاولة " + tableNum + " " + statusLabels[i]
            );
            table.setBounds(x, y, 170, 80);
            table.setBackground(bgColors[i]);
            table.setForeground(textColors[i]);
            table.setFont(new Font("Arial", Font.BOLD, 13));
            table.setFocusPainted(false);
            table.setBorderPainted(false);
            table.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    if (statusLabels[idx].equals("فارغة")) {
                        f2.setVisible(false);
                        new MenuScreen(tableNum);
                    }
                }
            });
            f2.add(table);
        }
        f2.setVisible(true);
    }
}