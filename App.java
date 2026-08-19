/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.ana.app;

/**
 *
 * @author ana15
 */
public class App {

    public static void main(String[] args){
        System.out.println("---RAINY WEATHER DATA---");
        Climate rainyClimate = new Rainy (21, 70, 6);
        rainyClimate.getData();
        System.out.println("---SUNNY WEATHER DATA---");
        Climate sunnyClimate = new Sunny (41, 33, 4);
        sunnyClimate.getData();
    }
}
