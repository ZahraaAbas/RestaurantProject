import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class OrdersScreen {

    public OrdersScreen() {

        JFrame f4 = new JFrame("Uncle Joe's - الطلبات");
        f4.setSize(900, 600);
        f4.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f4.setLocationRelativeTo(null);
        f4.setLayout(null);
        f4.getContentPane().setBackground(AppSettings.darkMode ? new Color(30, 30, 30) : new Color(245, 245, 245));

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
            nav.setBackground(i == 2 ? new Color(225, 245, 238) : Color.WHITE);
            nav.setForeground(i == 2 ? new Color(15, 110, 86) : new Color(120, 120, 120));
            nav.setCursor(new Cursor(Cursor.HAND_CURSOR));
            final int idx = i;
            nav.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    f4.setVisible(false);
                    if (idx == 0) new TablesScreen();
                    else if (idx == 1) new MenuScreen(0);
                    else if (idx == 3) new BillScreen(0);
                    else if (idx == 4) new SettingsScreen();
                }
            });
            sidebar.add(nav);
        }
        f4.add(sidebar);

        JLabel pageTitle = new JLabel("الطلبات");
        pageTitle.setBounds(110, 20, 200, 30);
        pageTitle.setFont(new Font("Arial", Font.BOLD, 18));
        f4.add(pageTitle);

        if (OrderManager.tableOrders.isEmpty()) {
            JLabel noOrders = new JLabel("لا توجد طلبات حالياً", SwingConstants.CENTER);
            noOrders.setBounds(110, 200, 760, 40);
            noOrders.setFont(new Font("Arial", Font.BOLD, 16));
            noOrders.setForeground(new Color(150, 150, 150));
            f4.add(noOrders);
        } else {
            int y = 70;
            // loop through each table that has orders
            for (int tableNum : OrderManager.tableOrders.keySet()) {
                ArrayList<String> items = OrderManager.getItems(tableNum);
                if (items.isEmpty()) continue;

                // table header
                JLabel tableHeader = new JLabel("طاولة " + tableNum);
                tableHeader.setBounds(110, y, 760, 25);
                tableHeader.setFont(new Font("Arial", Font.BOLD, 14));
                tableHeader.setForeground(new Color(29, 158, 117));
                f4.add(tableHeader);
                y += 30;

                // loop through each item ordered by this table
                for (int i = 0; i < items.size(); i++) {
                    JPanel row = new JPanel();
                    row.setBounds(110, y, 760, 45);
                    row.setBackground(Color.WHITE);
                    row.setLayout(null);
                    row.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));

                    JLabel num = new JLabel("#" + (i + 1));
                    num.setBounds(15, 12, 40, 20);
                    num.setFont(new Font("Arial", Font.BOLD, 12));
                    num.setForeground(new Color(29, 158, 117));
                    row.add(num);

                    JLabel desc = new JLabel(items.get(i));
                    desc.setBounds(60, 12, 480, 20);
                    desc.setFont(new Font("Arial", Font.PLAIN, 13));
                    row.add(desc);

                    JLabel badge = new JLabel("جديد", SwingConstants.CENTER);
                    badge.setBounds(630, 8, 80, 25);
                    badge.setOpaque(true);
                    badge.setBackground(new Color(225, 245, 238));
                    badge.setForeground(new Color(15, 110, 86));
                    badge.setFont(new Font("Arial", Font.BOLD, 11));
                    row.add(badge);
                    f4.add(row);
                    y += 50;
                }
                y += 15;
            }
        }

        f4.setVisible(true);
    }
}