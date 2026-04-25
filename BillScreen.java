import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class BillScreen {

    public BillScreen(int tableNum) {

        JFrame f5 = new JFrame("Uncle Joe's - الحساب");
        f5.setSize(900, 600);
        f5.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f5.setLocationRelativeTo(null);
        f5.setLayout(null);
        f5.getContentPane().setBackground(new Color(245, 245, 245));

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
            nav.setBackground(i == 3 ? new Color(225, 245, 238) : Color.WHITE);
            nav.setForeground(i == 3 ? new Color(15, 110, 86) : new Color(120, 120, 120));
            nav.setCursor(new Cursor(Cursor.HAND_CURSOR));
            final int idx = i;
            nav.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    f5.setVisible(false);
                    if (idx == 0) new TablesScreen();
                    else if (idx == 1) new MenuScreen(0);
                    else if (idx == 2) new OrdersScreen();
                    else if (idx == 4) new SettingsScreen();
                }
            });
            sidebar.add(nav);
        }
        f5.add(sidebar);

        JLabel pageTitle = new JLabel("الحساب");
        pageTitle.setBounds(110, 20, 200, 30);
        pageTitle.setFont(new Font("Arial", Font.BOLD, 18));
        f5.add(pageTitle);

        if (OrderManager.tableOrders.isEmpty()) {
            JLabel empty = new JLabel("لا توجد طلبات حالياً", SwingConstants.CENTER);
            empty.setBounds(110, 200, 760, 40);
            empty.setFont(new Font("Arial", Font.BOLD, 16));
            empty.setForeground(new Color(150, 150, 150));
            f5.add(empty);
        } else {
            int y = 70;
            int grandTotal = 0;

            for (int tNum : OrderManager.tableOrders.keySet()) {
                ArrayList<String> items = OrderManager.getItems(tNum);
                if (items.isEmpty()) continue;

                JLabel tableHeader = new JLabel("طاولة " + tNum);
                tableHeader.setBounds(110, y, 760, 25);
                tableHeader.setFont(new Font("Arial", Font.BOLD, 14));
                tableHeader.setForeground(new Color(29, 158, 117));
                f5.add(tableHeader);
                y += 28;
                int tableTotal = 0;

                for (String orderItem : items) {
                    JPanel row = new JPanel();
                    row.setBounds(110, y, 760, 38);
                    row.setBackground(Color.WHITE);
                    row.setLayout(null);
                    row.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 220, 220)));

                    JLabel itemLbl = new JLabel(orderItem);
                    itemLbl.setBounds(15, 8, 600, 20);
                    itemLbl.setFont(new Font("Arial", Font.PLAIN, 12));
                    row.add(itemLbl);

                    try {
                        String priceStr = orderItem.split(" - ")[1].replace(" ل.ل", "").trim();
                        int price = Integer.parseInt(priceStr);
                        tableTotal += price;
                        grandTotal += price;
                    } catch (Exception ex) {}
                    f5.add(row);
                    y += 40;
                }
                JPanel subRow = new JPanel();
                subRow.setBounds(110, y, 760, 35);
                subRow.setBackground(new Color(240, 248, 244));
                subRow.setLayout(null);

                JLabel subLbl = new JLabel("مجموع طاولة " + tNum);
                subLbl.setBounds(15, 8, 400, 20);
                subLbl.setFont(new Font("Arial", Font.BOLD, 12));
                subLbl.setForeground(new Color(29, 158, 117));
                subRow.add(subLbl);

                JLabel subAmt = new JLabel(tableTotal + " ل.ل");
                subAmt.setBounds(600, 8, 140, 20);
                subAmt.setFont(new Font("Arial", Font.BOLD, 12));
                subAmt.setForeground(new Color(29, 158, 117));
                subRow.add(subAmt);

                f5.add(subRow);
                y += 45;
            }

            JPanel totalPanel = new JPanel();
            totalPanel.setBounds(110, y, 760, 45);
            totalPanel.setBackground(new Color(29, 158, 117));
            totalPanel.setLayout(null);

            JLabel totalLbl = new JLabel("المجموع الكلي");
            totalLbl.setBounds(15, 12, 300, 20);
            totalLbl.setFont(new Font("Arial", Font.BOLD, 14));
            totalLbl.setForeground(Color.WHITE);
            totalPanel.add(totalLbl);

            final int finalTotal = grandTotal;
            JLabel totalAmt = new JLabel(grandTotal + " ل.ل");
            totalAmt.setBounds(580, 12, 160, 20);
            totalAmt.setFont(new Font("Arial", Font.BOLD, 14));
            totalAmt.setForeground(Color.WHITE);
            totalPanel.add(totalAmt);

            f5.add(totalPanel);
            y += 55;

            JButton payBtn = new JButton("تأكيد الدفع - " + grandTotal + " ل.ل");
            payBtn.setBounds(110, y, 760, 45);
            payBtn.setBackground(Color.WHITE);
            payBtn.setForeground(new Color(29, 158, 117));
            payBtn.setFont(new Font("Arial", Font.BOLD, 14));
            payBtn.setFocusPainted(false);
            payBtn.setBorder(BorderFactory.createLineBorder(new Color(29, 158, 117)));
            payBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            f5.add(payBtn);

            payBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // clear all orders after payment
                    OrderManager.tableOrders.clear();
                    JOptionPane.showMessageDialog(f5, "تم تأكيد الدفع بنجاح!\nالمجموع: " + finalTotal + " ل.ل");
                    f5.setVisible(false);
                    new TablesScreen();
                }
            });
        }

        f5.setVisible(true);
    }
}