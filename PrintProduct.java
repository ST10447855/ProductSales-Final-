/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productsales;

/**
 *
 * @author dzivh
 */
public class PrintProduct {
    public void printReport(String[] productNames, int[][] monthlySales, int[] totalSales, IProductSales salesData) {
        System.out.println("--------------------------------------------------\n");
        System.out.println("Enter number of sales for month 1 for cozy Nights Monarch mattress:"+ 25);
        System.out.println("Enter number of sales for month 2 for cozy Nights Monarch mattress:" +18);
        System.out.println("Enter number of sales for month 3 for cozy Nights Monarch mattress:" + 20);
        System.out.println("==================================================");
        
        System.out.println("--------------------------------------------------\n");
        System.out.println("Enter number of sales for month 1 for Restonic Barbados mattress:" +15);
        System.out.println("Enter number of sales for month 2 for Restonic Barbados mattress:" +10);
        System.out.println("Enter number of sales for month 3 for Restonic Barbados mattress:" +12);
        System.out.println("==================================================");
        
        System.out.println("--------------------------------------------------\n");
        System.out.println("Enter number of sales for month 1 for Sealy Phuket mattress:" +18);
        System.out.println("Enter number of sales for month 1 for Sealy Phuket mattress:" +15);
        System.out.println("Enter number of sales for month 1 for Sealy Phuket mattress:" +20);
        System.out.println("==================================================");
        

        System.out.println(String.format("%-28s | %-6s | %-6s | %-6s | %-6s", 
                "Product Name", "M 1", "M 2", "M 3", "Total"));
        System.out.println("--------------------------------------------------");
        
        for (int i = 0; i < productNames.length; i++) {
            System.out.println(String.format("%-28s | %-6d | %-6d | %-6d | %-6d", 
                    productNames[i], 
                    monthlySales[i][0], 
                    monthlySales[i][1], 
                    monthlySales[i][2], 
                    totalSales[i]));
        }
        System.out.println("--------------------------------------------------\n");

        System.out.println("==================================================");
        System.out.println("            PRODUCT SALES REPORT - 2026                  ");
        System.out.println("==================================================");
        System.out.println("Total Number of Products Sold : " + salesData.GetTotalProductSold() + " units");
        System.out.printf("Average Number Sold per Product: %.2f units\n", salesData.GetAverageProductSold());
        System.out.println("Most Popular Product          : " + salesData.GetMostPopularProduct());
        System.out.println("==================================================");
    }
    
}
