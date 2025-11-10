package com.mycompany.productsale

public class ProductSale implements Product {

    
    @Override
    public int TotalSales(int[][] productSales) {
        if (productSales == null) {
            return 0;
        }

        int total = 0;
        for (int[] yearSales : productSales) {
            if (yearSales != null) {
                for (int sale : yearSales) {
                    total += sale;
                }
            }
        }
        return total;
    }

    
    @Override
    public double AverageSales(int[][] productSales) {
        if (productSales == null) {
            return 0;
        }

        int total = 0;
        int count = 0;

        for (int[] yearSales : productSales) {
            if (yearSales != null) {
                for (int sale : yearSales) {
                    total += sale;
                    count++;
                }
            }
        }

        return count > 0 ? (double) total / count : 0;
    }

    
    @Override
    public int MaxSale(int[][] productSales) {
        if (productSales == null || productSales.length == 0) {
            return 0;
        }

        int max = Integer.MIN_VALUE;
        for (int[] yearSales : productSales) {
            if (yearSales != null) {
                for (int sale : yearSales) {
                    if (sale > max) {
                        max = sale;
                    }
                }
            }
        }
        return max;
    }

    
    @Override
    public int MinSale(int[][] productSales) {
        if (productSales == null || productSales.length == 0) {
            return 0;
        }

        int min = Integer.MAX_VALUE;
        for (int[] yearSales : productSales) {
            if (yearSales != null) {
                for (int sale : yearSales) {
                    if (sale < min) {
                        min = sale;
                    }
                }
            }
        }
        return min;
    }
}
