/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ana.app;

/**
 *
 * @author ana15
 */
public class Rainy extends Climate {
    int hoursRain;
    
    Rainy (double temperature, int humedity, int hoursRain){
        super (temperature, humedity);
        this.hoursRain = hoursRain;
    }
    
    @Override
    public void getData(){
        super.getData();
        System.out.println("Hours Rain: " + hoursRain);
    }
}