/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.showdomilhao.simuladorbanco;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 *
 * @author gusta
 */
public class ThreadCaixa extends Thread {

    public interface LogCallback {
        void log(String msg);
    }

    private final int numero;
    private final FilaCompartilhada fila;
    private final Random random = new Random();
    private volatile Cliente clienteAtual = null;
    private volatile boolean rodando = true;
    private final List<Cliente> historico = new ArrayList<>();
    private final LogCallback logCallback;

    public ThreadCaixa(int numero, FilaCompartilhada fila, LogCallback logCallback) {
        this.numero = numero;
        this.fila = fila;
        this.logCallback = logCallback;
        setDaemon(true);
        setName("ThreadCaixa-" + numero);
    }

    @Override
    public void run() {
        while (rodando) {
            try {
                Cliente c = fila.remover();
                if (c == null) break; // fila encerrada e vazia

                clienteAtual = c;
                c.setTempoInicio(System.currentTimeMillis());
                log("Caixa " + numero + " atendendo " + c.getNome());

                Thread.sleep(random.nextInt(3000) + 2000); // atendimento dura 2-5s

                c.setTempoFim(System.currentTimeMillis());
                log(c.getNome() + " finalizado no Caixa " + numero
                        + " | espera: " + String.format("%.1f", c.getTempoEspera() / 1000.0) + "s"
                        + " | atendimento: " + String.format("%.1f", c.getTempoAtendimento() / 1000.0) + "s");

                historico.add(c);
                clienteAtual = null;

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    private void log(String msg) {
        if (logCallback != null) logCallback.log(msg);
    }

    public void encerrar() {
        rodando = false;
        interrupt();
    }

    public int getNumero() { return numero; }
    public Cliente getClienteAtual() { return clienteAtual; }
    public int getTotalAtendidos() { return historico.size(); }

    public double getTempoMedioEspera() {
        if (historico.isEmpty()) return 0;
        long total = 0;
        for (Cliente c : historico) total += c.getTempoEspera();
        return (total / (double) historico.size()) / 1000.0;
    }

    public double getTempoMedioAtendimento() {
        if (historico.isEmpty()) return 0;
        long total = 0;
        for (Cliente c : historico) total += c.getTempoAtendimento();
        return (total / (double) historico.size()) / 1000.0;
    }
}