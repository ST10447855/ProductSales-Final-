/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

package productsales;

public class ProductSalesTest {
    public static void main(String[] args) {
        System.out.println("--------------------------------------------------");
        System.out.println("          RUNNING UNIT TESTS FOR APP              ");
        System.out.println("--------------------------------------------------\n");

        IProductSales salesApp = (IProductSales) new ProductSales();

        // Test 1: Verify Total Products Sold (Expected: 153)
        int expectedTotal = 153;
        if (salesApp.GetTotalProductSold() == expectedTotal) {
            System.out.println("[PASS] GetTotalProductSold Test: PASSED (Expected: " + expectedTotal + ", Got: " + salesApp.GetTotalProductSold() + ")");
        } else {
            System.out.println("[FAIL] GetTotalProductSold Test: FAILED");
        }

        // Test 2: Verify Average Number Sold (Expected: 51.0)
        double expectedAverage = 17;
        if (salesApp.GetAverageProductSold() == expectedAverage) {
            System.out.println("[PASS] GetAverageProductSold Test: PASSED (Expected: " + expectedAverage + ", Got: " + salesApp.GetAverageProductSold() + ")");
        } else {
            System.out.println("[FAIL] GetAverageProductSold Test: FAILED");
        }

        // Test 3: Verify Most Popular Product Return
        if (salesApp.GetMostPopularProduct() != null && !salesApp.GetMostPopularProduct().isEmpty()) {
            System.out.println("[PASS] GetMostPopularProduct Test: PASSED (Got: " + salesApp.GetMostPopularProduct() + ")");
        } else {
            System.out.println("[FAIL] GetMostPopularProduct Test: FAILED");
        }

        System.out.println("\n--------------------------------------------------");
        System.out.println("              ALL TESTS COMPLETED                 ");
        System.out.println("--------------------------------------------------");
    }
}