/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.showdomilhao.simuladorbanco;

import java.util.PriorityQueue;
/**
 *
 * @author gusta
 */
public class FilaCompartilhada {

    private final PriorityQueue<Cliente> fila = new PriorityQueue<>();
    private static final int CAPACIDADE_MAX = 30;
    private boolean ativa = true;

    // Produtor: bloqueia se fila cheia
    public synchronized void adicionar(Cliente c) throws InterruptedException {
        while (fila.size() >= CAPACIDADE_MAX) {
            wait();
        }
        fila.add(c);
        notifyAll();
    }

    // Consumidor: bloqueia se fila vazia
    public synchronized Cliente remover() throws InterruptedException {
        while (fila.isEmpty() && ativa) {
            wait();
        }
        if (!ativa && fila.isEmpty()) return null; // sinal de encerramento
        Cliente c = fila.poll();
        notifyAll();
        return c;
    }

    public synchronized void encerrar() {
        ativa = false;
        notifyAll(); // acorda threads paradas em remover()
    }

    public synchronized boolean isAtiva() { return ativa; }

    public synchronized int tamanho() { return fila.size(); }

    // Retorna array ordenado por prioridade para exibição (drena uma cópia)
    public synchronized Object[] getClientesOrdenados() {
        PriorityQueue<Cliente> copia = new PriorityQueue<>(fila);
        Object[] arr = new Object[copia.size()];
        for (int i = 0; i < arr.length; i++) arr[i] = copia.poll();
        return arr;
    }
}