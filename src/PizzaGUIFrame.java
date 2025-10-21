import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

//Darnell Baldwin
public class PizzaGUIFrame extends JFrame {


    JRadioButton thinButton = new JRadioButton("Thin");
    JRadioButton regularButton = new JRadioButton("Regular");
    JRadioButton deepDishButton = new JRadioButton("Deep-dish");

    JComboBox<String> pizzaSizeBox = new JComboBox<>(
            new String[]{"Small", "Medium", "Large", "Super"}
    );
    JCheckBox pepperoniTopping = new JCheckBox("Pepperoni");
    JCheckBox pineappleTopping = new JCheckBox("Pineapple");
    JCheckBox fishTopping = new JCheckBox("Fish");
    JCheckBox lemonTopping = new JCheckBox("Lemon");
    JCheckBox chocolateTopping = new JCheckBox("Chocolate");
    JCheckBox chickenTopping = new JCheckBox("Chicken");

    JButton orderButton = new JButton("Order");
    JButton clearButton = new JButton("Clear");
    JButton clearQuit = new JButton("Quit");

    public PizzaGUIFrame() {
        setSize(2000,2000);
        setLocationRelativeTo(null);


        JPanel pizzaCrustPanel = new JPanel();
        pizzaCrustPanel.add(thinButton);
        pizzaCrustPanel.add(regularButton);
        pizzaCrustPanel.add(deepDishButton);
        pizzaCrustPanel.setBorder(new TitledBorder("Crust"));
        add(pizzaCrustPanel, BorderLayout.EAST);

        JPanel toppingsPanel = new JPanel();
        toppingsPanel.add(pepperoniTopping);
        toppingsPanel.add(pineappleTopping);
        toppingsPanel.add(fishTopping);
        toppingsPanel.add(lemonTopping);
        toppingsPanel.add(chocolateTopping);
        toppingsPanel.add(chickenTopping);
        toppingsPanel.setBorder(new TitledBorder("Toppings"));
        add(toppingsPanel, BorderLayout.NORTH);

        JPanel pizzaSizeBoxPanel = new JPanel();
        pizzaSizeBoxPanel.setBorder(new TitledBorder("Pizza Size"));
        add(pizzaSizeBoxPanel, BorderLayout.WEST);
        pizzaSizeBoxPanel.add(pizzaSizeBox);


        JPanel buttonPanel = new JPanel();
        buttonPanel.add(orderButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(clearQuit);
        add(buttonPanel, BorderLayout.SOUTH);



        setTitle("PizzaOrder");
        JPanel receiptPanel = new JPanel();
        JTextArea receiptPizzaText = new JTextArea();
        JScrollPane scrollReceipt = new JScrollPane(receiptPizzaText);
        receiptPanel.setBorder(new TitledBorder("Receipt"));
        receiptPanel.setLayout(new BorderLayout());
        add(receiptPanel, BorderLayout.CENTER);
        receiptPanel.add(scrollReceipt, BorderLayout.CENTER);

        JPanel pizzaPanelTop = new JPanel(new GridLayout(1, 5, 0, 0));
        pizzaPanelTop.add(pizzaSizeBoxPanel);
        pizzaPanelTop.add(toppingsPanel);
        pizzaPanelTop.add(pizzaCrustPanel);
        add(pizzaPanelTop, BorderLayout.NORTH);


        clearQuit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int confirmQuit = JOptionPane.showConfirmDialog(null, "Do you want to quit the order?");
                if (confirmQuit == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                regularButton.setSelected(false);
                thinButton.setSelected(false);
                deepDishButton.setSelected(false);
                pineappleTopping.setSelected(false);
                pepperoniTopping.setSelected(false);
                fishTopping.setSelected(false);
                lemonTopping.setSelected(false);
                chocolateTopping.setSelected(false);
                chickenTopping.setSelected(false);
                receiptPizzaText.setText("");
            }
        });
        orderButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                double pizzaSizePriceBase = 0.00;
                if(pizzaSizeBox.getSelectedItem() == null) return;
                String pizzaBoxSize = pizzaSizeBox.getSelectedItem().toString();
                if(pizzaBoxSize.contains("Small"))  pizzaSizePriceBase = 8;
                if (pizzaBoxSize.contains("Medium")) pizzaSizePriceBase = 12;
                if(pizzaBoxSize.contains("Large")) pizzaSizePriceBase = 16;
                if (pizzaBoxSize.contains("Super")) pizzaSizePriceBase = 20;

                    int toppingsPrice = 0;
                    if(pepperoniTopping.isSelected()) toppingsPrice++;
                    if(fishTopping.isSelected()) toppingsPrice++;
                    if(pineappleTopping.isSelected()) toppingsPrice++;
                    if(lemonTopping.isSelected()) toppingsPrice++;
                    if(chocolateTopping.isSelected()) toppingsPrice++;
                    if(chickenTopping.isSelected()) toppingsPrice++;

                        double subtotalPrice = pizzaSizePriceBase + toppingsPrice;
                        double tax = subtotalPrice * 0.07;
                        double totalPrice = subtotalPrice + tax;
    String crustReceipt = "";
        if(deepDishButton.isSelected()) crustReceipt = "Deep-dish Crust";
        if(thinButton.isSelected()) crustReceipt = "Thin Crust";
        if (regularButton.isSelected()) crustReceipt = "Regular Crust";
        String pizzaSize = pizzaSizeBox.getSelectedItem().toString();
    String receiptFormat = "=================================================\n" +
    crustReceipt + " / " + pizzaSize + " $ " + pizzaSizePriceBase + "\n" +
    "Ingredient\n";
        if(pepperoniTopping.isSelected()) receiptFormat += "Pepperoni - $1.00\n";
        if(pineappleTopping.isSelected()) receiptFormat += "Pineapple - $1.00\n";
        if(fishTopping.isSelected()) receiptFormat += "Fish - $1.00\n";
        if(chocolateTopping.isSelected()) receiptFormat += "Chocolate - $1.00\n";
        if(chickenTopping.isSelected()) receiptFormat += "Chicken - $1.00\n";
        if(lemonTopping.isSelected()) receiptFormat += "Lemon - $1.00\n";
    receiptFormat +=
            "=================================================\n" +
            "Sub-Total:" + String.format("%.2f",subtotalPrice) + "\n" +
                    "Tax:" +  String.format("%.2f",tax) + "\n" +
                    "---------------------------------------------------------------------\n" +
                    "Total:" + String.format("%.2f",totalPrice) + "\n" +
                    "=========================================\n";
    receiptPizzaText.setText(receiptFormat);
            }
        });
        setVisible(true);
    }
}




