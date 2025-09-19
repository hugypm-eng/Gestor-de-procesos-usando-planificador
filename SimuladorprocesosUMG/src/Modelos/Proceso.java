/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Modelos;

/**
 *
 * @author danny
 */
public class Proceso {
    private String nombre;
    private int tiempoLlegada;
    private int rafagaCPU;
    private int tiempoRestante;

    public Proceso(String nombre, int tiempoLlegada, int rafagaCPU) {
        this.nombre = nombre;
        this.tiempoLlegada = tiempoLlegada;
        this.rafagaCPU = rafagaCPU;
        this.tiempoRestante = rafagaCPU;
    }

    public String getNombre() { return nombre; }
    public int getTiempoLlegada() { return tiempoLlegada; }
    public int getRafagaCPU() { return rafagaCPU; }
    public int getTiempoRestante() { return tiempoRestante; }

    public void setTiempoRestante(int tiempoRestante) {
        this.tiempoRestante = tiempoRestante;
    }

}
