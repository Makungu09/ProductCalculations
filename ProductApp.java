/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iproductcalculations;

/**
 *
 * @author LENOVO
 */
import javax.swing.*;
import java.io.FileWriter;
import java.io.IOException;

public class ProductApp extends JFrame {
    private final JTextField txtCustomerName;
    private final JComboBox<String> cmbProduct;
    private final JTextField txtPrice;
    private final JButton btnProcess;

    public ProductApp() {
        setTitle("Product App");
        setSize(450, 280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        // --- MENU SYSTEM - Q2.4 ---
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenu toolsMenu = new JMenu("Tools");
        JMenu editMenu = new JMenu("Edit");

        JMenuItem exitItem = new JMenuItem("Exit");
        JMenuItem processItem = new JMenuItem("Process");
        JMenuItem clearItem = new JMenuItem("Clear");

        fileMenu.add(exitItem);
        toolsMenu.add(processItem);
        toolsMenu.add(clearItem);
        
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(toolsMenu);
        setJMenuBar(menuBar);

        // --- FORM - Q2.2 ---
        JLabel lblCustomer = new JLabel("Customer Name:");
        lblCustomer.setBounds(30, 20, 120, 25);
        add(lblCustomer);

        txtCustomerName = new JTextField();
        txtCustomerName.setBounds(160, 20, 200, 25);
        add(txtCustomerName);

        JLabel lblProduct = new JLabel("Select Product:");
        lblProduct.setBounds(30, 60, 120, 25);
        add(lblProduct);

        cmbProduct = new JComboBox<>(new String[]{
            "Cosy Nights Monarch",
            "Restonic Barbados",
            "Sealy Phuket"
        });
        cmbProduct.setBounds(160, 60, 200, 25);
        add(cmbProduct);

        JLabel lblPrice = new JLabel("Enter Price:");
        lblPrice.setBounds(30, 100, 120, 25);
        add(lblPrice);

        txtPrice = new JTextField();
        txtPrice.setBounds(160, 100, 200, 25);
        add(txtPrice);

        btnProcess = new JButton("PROCESS");
        btnProcess.setBounds(160, 150, 150, 35);
        add(btnProcess);

        // --- ACTIONS ---
        btnProcess.addActionListener(e -> processSale());
        processItem.addActionListener(e -> processSale()); // Tools > Process = same as button

        clearItem.addActionListener(e -> clearForm()); // Tools > Clear

        exitItem.addActionListener(e -> System.exit(0)); // File > Exit = close app
    }

    private void processSale() {
        try {
            String customerName = txtCustomerName.getText();
            String productName = (String) cmbProduct.getSelectedItem();
            double price = Double.parseDouble(txtPrice.getText());

            ProductCalculations calc = new ProductCalculations(price);
            double vat = calc.GetVat();
            double commission = calc.GetCommission();
            double total = calc.GetTotal();

            // Show Message Dialog 
            String message = "Customer Name: " + customerName +
                    "\nProduct: " + productName +
                    "\nVAT: R " + vat +
                    "\nCOMMISSION: R " + commission +
                    "\nTOTAL: R " + total;
            JOptionPane.showMessageDialog(this, message, "Message", JOptionPane.INFORMATION_MESSAGE);

            // Save to data.txt - Q2.3
            try (FileWriter writer = new FileWriter("data.txt", true)) {
                writer.write("******************************************\n");
                writer.write("DATA LOG\n");
                writer.write("******************************************\n");
                writer.write("Customer Name: " + customerName + "\n");
                writer.write("Product: " + productName + "\n");
                writer.write("VAT: R " + vat + "\n");
                writer.write("COMMISSION: R " + commission + "\n");
                writer.write("TOTAL: R " + total + "\n");
                writer.write("******************************************\n");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error saving file: " + ex.getMessage());
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid price.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        txtCustomerName.setText("");
        txtPrice.setText("");
        cmbProduct.setSelectedIndex(0); // Q2.4 - set combo to 0
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ProductApp().setVisible(true));
    }
}
