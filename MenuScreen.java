import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MenuScreen {

    int tableNum;
    JPanel itemsPanel;
    JFrame f3;

    String[] drinks   = {"عصير ليمون", "قهوة عربية", "عصير رمان", "لبن", "شاي بالنعناع"};
    String[] mains    = {"حمص", "تبولة", "لحم مشوي", "كباب"};
    String[] starters = {"فتوش", "سلطة خضراء", "متبل", "ورق عنب"};
    String[] desserts = {"كنافة", "بقلاوة", "مهلبية", "أم علي"};

    int[] drinksPrices   = {3500, 2000, 4000, 1500, 1500};
    int[] mainsPrices    = {5000, 4500, 18000, 12000};
    int[] startersPrices = {4000, 3500, 3000, 5000};
    int[] dessertsPrices = {6000, 5000, 4000, 7000};

    String[][] allItems  = {drinks, mains, starters, desserts};
    int[][]    allPrices = {drinksPrices, mainsPrices, startersPrices, dessertsPrices};

    public MenuScreen(int tableNum) {
        this.tableNum = tableNum;

        f3 = new JFrame("Uncle Joe's - المنيو");
        f3.setSize(900, 600);
        f3.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f3.setLocationRelativeTo(null);
        f3.setLayout(null);
        f3.getContentPane().setBackground(AppSettings.darkMode ? new Color(30, 30, 30) : new Color(245, 245, 245));

        // sidebar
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
            nav.setBackground(i == 1 ? new Color(225, 245, 238) : Color.WHITE);
            nav.setForeground(i == 1 ? new Color(15, 110, 86) : new Color(120, 120, 120));
            nav.setCursor(new Cursor(Cursor.HAND_CURSOR));
            final int idx = i;
            nav.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    f3.setVisible(false);
                    if (idx == 0) new TablesScreen();
                    else if (idx == 2) new OrdersScreen();
                    else if (idx == 3) new BillScreen(0);
                    else if (idx == 4) new SettingsScreen();
                }
            });
            sidebar.add(nav);
        }
        f3.add(sidebar);

        JLabel pageTitle = new JLabel("المنيو");
        pageTitle.setBounds(110, 20, 200, 30);
        pageTitle.setFont(new Font("Arial", Font.BOLD, 18));
        f3.add(pageTitle);

        JLabel tableLabel = new JLabel("طاولة " + tableNum);
        tableLabel.setBounds(720, 20, 160, 30);
        tableLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        tableLabel.setForeground(new Color(120, 120, 120));
        f3.add(tableLabel);

        String[] categories = {"المشروبات", "الأطباق الرئيسية", "المقبلات", "الحلويات"};
        JButton[] catBtns = new JButton[4];

        for (int i = 0; i < categories.length; i++) {
            catBtns[i] = new JButton(categories[i]);
            catBtns[i].setBounds(110 + i * 175, 65, 160, 32);
            catBtns[i].setFocusPainted(false);
            catBtns[i].setBorderPainted(false);
            catBtns[i].setFont(new Font("Arial", Font.PLAIN, 12));
            catBtns[i].setBackground(i == 0 ? new Color(29, 158, 117) : Color.WHITE);
            catBtns[i].setForeground(i == 0 ? Color.WHITE : new Color(120, 120, 120));
            final int idx = i;
            catBtns[i].addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    for (int j = 0; j < catBtns.length; j++) {
                        catBtns[j].setBackground(j == idx ? new Color(29, 158, 117) : Color.WHITE);
                        catBtns[j].setForeground(j == idx ? Color.WHITE : new Color(120, 120, 120));
                    }
                    showItems(allItems[idx], allPrices[idx]);
                }
            });
            f3.add(catBtns[i]);
        }

        itemsPanel = new JPanel();
        itemsPanel.setBounds(110, 115, 760, 440);
        itemsPanel.setLayout(null);
        itemsPanel.setBackground(new Color(245, 245, 245));
        f3.add(itemsPanel);

        showItems(drinks, drinksPrices);
        f3.setVisible(true);
    }

    void showItems(String[] items, int[] prices) {
        itemsPanel.removeAll();

        for (int i = 0; i < items.length; i++) {
            int x = (i % 4) * 190;
            int y = (i / 4) * 105;

            final String itemName = items[i];
            final int itemPrice = prices[i];

            // item name label
            JLabel nameLbl = new JLabel(itemName, SwingConstants.CENTER);
            nameLbl.setBounds(x, y, 175, 40);
            nameLbl.setFont(new Font("Arial", Font.BOLD, 13));
            nameLbl.setOpaque(true);
            nameLbl.setBackground(Color.WHITE);
            nameLbl.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
            itemsPanel.add(nameLbl);

            JLabel priceLbl = new JLabel(itemPrice + " ل.ل", SwingConstants.CENTER);
            priceLbl.setBounds(x, y + 40, 175, 25);
            priceLbl.setFont(new Font("Arial", Font.PLAIN, 11));
            priceLbl.setForeground(new Color(29, 158, 117));
            priceLbl.setOpaque(true);
            priceLbl.setBackground(Color.WHITE);
            priceLbl.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
            itemsPanel.add(priceLbl);

            JButton addBtn = new JButton("اضغط للإضافة");
            addBtn.setBounds(x, y + 65, 175, 30);
            addBtn.setBackground(new Color(29, 158, 117));
            addBtn.setForeground(Color.WHITE);
            addBtn.setFont(new Font("Arial", Font.PLAIN, 11));
            addBtn.setFocusPainted(false);
            addBtn.setBorderPainted(false);
            addBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    OrderManager.addItem(tableNum, itemName + " - " + itemPrice + " ل.ل");
                    JOptionPane.showMessageDialog(f3, "تمت إضافة " + itemName + " للطلب");
                }
            });
            itemsPanel.add(addBtn);
        }
        itemsPanel.repaint();
        itemsPanel.revalidate();
    }
}