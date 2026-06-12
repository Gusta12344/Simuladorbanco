/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.showdomilhao.simuladorbanco;

/**
 *
 * @author gusta
 */
public class Cliente implements Comparable<Cliente> {

    private static int contador = 0;

    private final int id;
    private final boolean idoso;
    private final long tempoChegada;
    private long tempoInicio;
    private long tempoFim;

    public Cliente(boolean idoso) {
        this.id = ++contador;
        this.idoso = idoso;
        this.tempoChegada = System.currentTimeMillis();
    }

    public static void resetContador() {
        contador = 0;
    }

    // Idosos têm prioridade — menor valor = maior prioridade na PriorityQueue
    @Override
    public int compareTo(Cliente outro) {
        if (this.idoso && !outro.idoso) return -1;
        if (!this.idoso && outro.idoso) return 1;
        return Integer.compare(this.id, outro.id); // FIFO entre mesma categoria
    }

    public int getId() { return id; }
    public boolean isIdoso() { return idoso; }
    public long getTempoChegada() { return tempoChegada; }
    public long getTempoInicio() { return tempoInicio; }
    public long getTempoFim() { return tempoFim; }
    public void setTempoInicio(long t) { this.tempoInicio = t; }
    public void setTempoFim(long t) { this.tempoFim = t; }
    public long getTempoEspera() { return tempoInicio - tempoChegada; }
    public long getTempoAtendimento() { return tempoFim - tempoInicio; }

    public String getNome() {
        return (idoso ? "[IDOSO] " : "") + "Cliente " + id;
    }

    @Override
    public String toString() { return getNome(); }
}