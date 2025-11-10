package com.mycompany.iproductsales;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;


public class ProductSalesApplication extends JFrame {

    private final JTextArea txtDisplay;
    private final JLabel lblYears;
    private final ProductSales productSales;

    public ProductSalesApplication() {
        super("Product Sales Application");

        productSales = new ProductSales();
        txtDisplay = new JTextArea(10, 30);
        lblYears = new JLabel("Years Processed: 0");

        JButton btnLoad = new JButton("Load Product Data");
        JButton btnSave = new JButton("Save Product Data");

        // --- Menu setup ---
        JMenuBar menuBar = new JMenuBar();

        JMenu menuFile = new JMenu("File");
        JMenuItem menuExit = new JMenuItem("Exit");
        menuExit.addActionListener(e -> System.exit(0));
        menuFile.add(menuExit);

        JMenu menuTools = new JMenu("Tools");
        JMenuItem menuLoad = new JMenuItem("Load Product Data");
        JMenuItem menuSave = new JMenuItem("Save Product Data");
        JMenuItem menuClear = new JMenuItem("Clear");

        menuLoad.addActionListener(e -> loadProductData());
        menuSave.addActionListener(e -> saveProductData());
        menuClear.addActionListener(e -> clearData());

        menuTools.add(menuLoad);
        menuTools.add(menuSave);
        menuTools.add(menuClear);

        menuBar.add(menuFile);
        menuBar.add(menuTools);
        setJMenuBar(menuBar);

        
        btnLoad.addActionListener(e -> loadProductData());
        btnSave.addActionListener(e -> saveProductData());

        
        JPanel panelButtons = new JPanel();
        panelButtons.add(btnLoad);
        panelButtons.add(btnSave);

        JScrollPane scrollPane = new JScrollPane(txtDisplay);
        txtDisplay.setEditable(false);

        setLayout(new BorderLayout());
        add(panelButtons, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(lblYears, BorderLayout.SOUTH);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    
    private void loadProductData() {
        StringBuilder report = new StringBuilder();
        report.append("Total Sales: ").append(productSales.GetTotalSales()).append("\n");
        report.append("Average Sales: ").append(Math.round(productSales.GetAverageSales())).append("\n");
        report.append("Sales over limit: ").append(productSales.GetSalesOverLimit()).append("\n");
        report.append("Sales under limit: ").append(productSales.GetSalesUnderLimit()).append("\n");

        txtDisplay.setText(report.toString());
        lblYears.setText("Years Processed: " + productSales.GetProductsProcessed());
    }

    
    private void saveProductData() {
        try (FileWriter writer = new FileWriter("data.txt")) {
            writer.write("DATA LOG\n");
            writer.write(txtDisplay.getText());
            JOptionPane.showMessageDialog(this, "Data saved to data.txt");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving file: " + ex.getMessage());
        }
    }

    
    private void clearData() {
        txtDisplay.setText("");
        lblYears.setText("Years Processed: 0");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ProductSalesApplication::new);
    }
}
