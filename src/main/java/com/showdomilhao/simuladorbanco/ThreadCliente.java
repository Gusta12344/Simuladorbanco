/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.showdomilhao.simuladorbanco;

import java.util.Random;
/**
 *
 * @author gusta
 */
public class ThreadCliente extends Thread {

    private final FilaCompartilhada fila;
    private final Random random = new Random();
    private volatile boolean rodando = true;

    public ThreadCliente(FilaCompartilhada fila) {
        this.fila = fila;
        setDaemon(true);
        setName("ThreadCliente");
    }

    @Override
    public void run() {
        while (rodando) {
            try {
                Thread.sleep(random.nextInt(2000) + 1000); // chega a cada 1-3s
                boolean idoso = random.nextInt(100) < 30;  // 30% de chance de ser idoso
                fila.adicionar(new Cliente(idoso));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    public void encerrar() {
        rodando = false;
        interrupt();
    }
}
