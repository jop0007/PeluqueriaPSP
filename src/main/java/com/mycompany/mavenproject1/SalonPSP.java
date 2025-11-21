/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject1;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Semaphore;

/**
 *
 * @author valen
 */
public class SalonPSP {
    private final Semaphore aforo;
    private final Queue<ClientesPSP> colaVip;
    private final Queue<ClientesPSP> colaNormal;
    private final boolean[] zonaClienteOcupada;
    public SalonPSP(){
        this.aforo=new Semaphore(10,true);
        colaVip = new LinkedList<>();
        colaNormal = new LinkedList<>();
        zonaClienteOcupada=new boolean[4];
        for(int i=0;i<zonaClienteOcupada.length;i++){
            zonaClienteOcupada[i]=false;
        }
    }
    public void entrarSalon()throws InterruptedException{
        aforo.acquire();
    }
    public synchronized void entrarCola(ClientesPSP cliente, boolean vip){
        if(vip){
            colaVip.add(cliente);
        }else{
            colaNormal.add(cliente);
        }
    }
    public synchronized void zonaLavadoCliente()throws InterruptedException{
        while(zonaClienteOcupada[0]){
            wait();
        }
        
    }
    public synchronized ClientesPSP  atenderCliente()throws InterruptedException{
        while (colaVip.isEmpty() && colaNormal.isEmpty()) {
            wait();  
        }
        if (!colaVip.isEmpty()) {
            return colaVip.poll();   
        } else {
            return colaNormal.poll();
        }
    }
}
