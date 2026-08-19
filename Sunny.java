/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ana.app;

/**
 *
 * @author ana15
 */
public class Sunny extends Climate {
    int hoursSun;
    
    Sunny (double temperature, int humedity, int hoursSun){
        super (temperature, humedity);
        this.hoursSun = hoursSun;
    }
    
    @Override
    public void getData(){
        super.getData();
        System.out.println("hours Sun: " + hoursSun);
    }
}