package com.mycompany.productsale;

/
public class Mainclass {

    public static void main(String[] args) {
        
        
        int[][] productSales = {
            {300, 150, 700}, 
            {250, 200, 600}  
        };
        
        
        ProductSale. calculator = new ProductSale();
        
        
        System.out.println("PRODUCT SALES REPORT - 2025");
        System.out.println("----------------------------------------");
        System.out.println("Total Sales:   " + calculator.TotalSales(productSales));
        System.out.println("Average Sales: " + Math.round(calculator.AverageSales(productSales)));
        System.out.println("Maximum Sale:  " + calculator.MaxSale(productSales));
        System.out.println("Minimum Sale:  " + calculator.MinSale(productSales));
    }
}
