/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ana.app;

/**
 *
 * @author ana15
 */
public abstract class Climate {
    private double temperature;
    private int humidity;
    
    public Climate (double temperature, int humidity){
        this.temperature = temperature;
        this.humidity = humidity;
    }
    
    public void getData(){
        System.out.println("Temperature: " + temperature);
        System.out.println("Humidity: " + humidity);
    }
}