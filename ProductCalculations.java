/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iproductcalculations;

/**
 *
 * @author LENOVO
 */
public class ProductCalculations implements IProductCalculations { 

    private final double price; 

  

    public ProductCalculations(double price) { 

        this.price = price; 

    } 

  

    @Override 

    public double GetVat() { 

        return price * 0.15; // VAT: 15% of product price 

    } 

  

    @Override 

    public double GetCommission() { 

        return price * 0.05; // Commission: 5% of product price 

    } 

  

    @Override 

    public double GetTotal() { 

        return price + GetVat() + GetCommission(); // Price + VAT + Commission 

    } 

} 