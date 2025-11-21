/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author valen
 */
public class ClientesPSP extends Thread{
    private final String nombre;
    private SalonPSP salon;
    private boolean vip;
    public ClientesPSP(String nombre, boolean vip, SalonPSP salon){
        this.nombre = nombre;
        this.vip = vip;
        this.salon = salon;
    }
    @Override
    public void run(){
        try{
            salon.entrarSalon();
            salon.entrarCola(this, vip);
            
            
        } catch (InterruptedException e){
            System.out.println(nombre + " interrumpido.");
            Thread.currentThread().interrupt();
        }
    }
}
