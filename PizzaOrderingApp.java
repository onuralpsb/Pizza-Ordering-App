import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.util.Locale;

public class PizzaOrderingApp {
    private static JTextField nameField;
    private static JTextField quantityField;
    private static JCheckBox cheese, mushrooms, olives, sucuk, peppers, corn, delivery;
    private static JLabel totalLabel;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(PizzaOrderingApp::createAndShowGUI);
    }

    private static void createAndShowGUI() {
        JFrame frame = new JFrame("Pizza Ordering App");
        frame.setLayout(new BorderLayout(5, 5));

        JPanel northPanel = new JPanel(new FlowLayout());
        northPanel.add(new JLabel("Customer name:"));
        nameField = new JTextField(12);
        northPanel.add(nameField);
        northPanel.add(new JLabel("Quantity:"));
        quantityField = new JTextField("1", 5);
        northPanel.add(quantityField);

        JPanel centerPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        centerPanel.setBorder(BorderFactory.createTitledBorder("Toppings"));
        cheese = new JCheckBox("Cheese (30 ₺)");
        mushrooms = new JCheckBox("Mushrooms (25 ₺)");
        olives = new JCheckBox("Olives (20 ₺)");
        sucuk = new JCheckBox("Sucuk (40 ₺)");
        peppers = new JCheckBox("Peppers (20 ₺)");
        corn = new JCheckBox("Corn (15 ₺)");
        centerPanel.add(cheese);
        centerPanel.add(mushrooms);
        centerPanel.add(olives);
        centerPanel.add(sucuk);
        centerPanel.add(peppers);
        centerPanel.add(corn);

        JPanel southPanel = new JPanel(new FlowLayout());
        totalLabel = new JLabel("Total: 200.00 ₺");
        delivery = new JCheckBox("Home delivery (30 ₺)");
        JButton orderButton = new JButton("Place Order");
        JButton resetButton = new JButton("Reset");
        southPanel.add(totalLabel);
        southPanel.add(delivery);
        southPanel.add(orderButton);
        southPanel.add(resetButton);

        frame.add(northPanel, BorderLayout.NORTH);
        frame.add(centerPanel, BorderLayout.CENTER);
        frame.add(southPanel, BorderLayout.SOUTH);

        cheese.addItemListener(e -> updateTotal());
        mushrooms.addItemListener(e -> updateTotal());
        olives.addItemListener(e -> updateTotal());
        sucuk.addItemListener(e -> updateTotal());
        peppers.addItemListener(e -> updateTotal());
        corn.addItemListener(e -> updateTotal());
        delivery.addItemListener(e -> updateTotal());

        quantityField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { updateTotal(); }
            public void removeUpdate(DocumentEvent e) { updateTotal(); }
            public void changedUpdate(DocumentEvent e) { updateTotal(); }
        });

        orderButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            int quantity;
            try {
                quantity = Integer.parseInt(quantityField.getText().trim());
                if (quantity <= 0) {
                    JOptionPane.showMessageDialog(frame, "Quantity must be greater than zero!");
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid quantity!");
                return;
            }

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter customer name!");
                return;
            }

            double total = calculateTotal();
            JOptionPane.showMessageDialog(frame,
                    "Thank you, " + name + "!\nYour order has been placed.\nTotal: "
                            + String.format(Locale.US, "%.2f", total) + " ₺");
        });

        resetButton.addActionListener(e -> {
            nameField.setText("");
            quantityField.setText("1");
            cheese.setSelected(false);
            mushrooms.setSelected(false);
            olives.setSelected(false);
            sucuk.setSelected(false);
            peppers.setSelected(false);
            corn.setSelected(false);
            delivery.setSelected(false);
            updateTotal();
        });

        frame.setSize(650, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    static double calculateTotal() {
        double toppingsPrice = 0;
        if (cheese.isSelected()) toppingsPrice += 30;
        if (mushrooms.isSelected()) toppingsPrice += 25;
        if (olives.isSelected()) toppingsPrice += 20;
        if (sucuk.isSelected()) toppingsPrice += 40;
        if (peppers.isSelected()) toppingsPrice += 20;
        if (corn.isSelected()) toppingsPrice += 15;

        int quantity;
        try {
            quantity = Integer.parseInt(quantityField.getText().trim());
            if (quantity <= 0) return 0;
        } catch (NumberFormatException ex) {
            return 0;
        }

        double total = (200 + toppingsPrice) * quantity;
        if (delivery.isSelected()) total += 30;
        return total;
    }

    private static void updateTotal() {
        double total = calculateTotal();
        totalLabel.setText("Total: " + String.format(Locale.US, "%.2f", total) + " ₺");
    }
}