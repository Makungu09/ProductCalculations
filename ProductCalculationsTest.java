/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ProductCalculationsTest;

import com.mycompany.iproductcalculations.ProductCalculations;


/**
 *
 * @author Student
 */
import org.junit.jupiter.api.Test; 

import static org.junit.jupiter.api.Assertions.*; 

  

public class ProductCalculationsTest { 

  

    @Test 

    public void GetVat_WithValidData_ReturnsCorrectValue() { 

        // Arrange - Price 3500 from sample 

        ProductCalculations calc = new ProductCalculations(3500); 

  

        // Act 

        double result = calc.GetVat(); 

  

        // Assert - 15% of 3500 = 525 

        assertEquals(525.0, result, 0.001); 

    } 

} 