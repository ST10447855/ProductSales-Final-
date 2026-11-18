/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package productsales;



public class ProductSales implements IProductSales {

    // 1D Array for Product Names
    private String[] productNames = {
        "Cozy Nights Monarch mattress", 
        "Restonic Barbados mattress", 
        "Sealy Phuket mattresss"
    };

    // 2D Array for Monthly Sales [Product Index][Month Index (0=M1, 1=M2, 2=M3)]
    private int[][] monthlySales = {
        {25, 18, 20}, 
        {15, 10, 12}, 
        {18, 15, 20}  
    };

    // 1D Array to store individual product totals
    private int[] totalSales = new int[monthlySales.length];
    
    private int totalProductsSold = 0;
    private double averageProductsSold = 0.0;
    private String mostPopularProduct = "";

    // Constructor
    public ProductSales() {
        calculateSalesData();
    }

    private void calculateSalesData() {
        int maxSales = -1;

        // Iterate through the 2D array to calculate totals per row/product
        for (int i = 0; i < monthlySales.length; i++) {
            int productTotal = 0;
            for (int j = 0; j < monthlySales[i].length; j++) {
                productTotal += monthlySales[i][j];
            }
            
            totalSales[i] = productTotal;
            totalProductsSold += productTotal;

            // Identify highest selling product
            if (productTotal > maxSales) {
                maxSales = productTotal;
                mostPopularProduct = productNames[i] + " (" + productTotal + " total )";
            }
        }

        // Calculate average
        averageProductsSold = (double) totalProductsSold / monthlySales.length;
    }

    @Override
    public int GetTotalProductSold() {
        return totalProductsSold;
    }

    @Override
    public double GetAverageProductSold() {
        return averageProductsSold;
    }

    @Override
    public String GetMostPopularProduct() {
        return mostPopularProduct;
    }

    public void displayReport() {
        PrintProduct printer = new PrintProduct();
        printer.printReport(productNames, monthlySales, totalSales, this);
    }

    public int[] getTotalSales() { 
        return totalSales; 
    }

    public static void main(String[] args) {
        ProductSales app = new ProductSales();
        app.displayReport();
    }
}