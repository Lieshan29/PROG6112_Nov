package com.mycompany.productsale;


public interface Product {

    
    int TotalSales(int[][] productSales);

    
    double AverageSales(int[][] productSales);

   
    int MaxSale(int[][] productSales);

    
    int MinSale(int[][] productSales);
}
