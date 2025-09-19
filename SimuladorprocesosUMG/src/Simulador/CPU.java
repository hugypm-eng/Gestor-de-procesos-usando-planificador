/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Simulador;
import Modelos.Proceso;
import java.util.List;

/**
 *
 * @author danny
 */
public class CPU {
   public void ejecutar(List<Proceso> procesos) {
        for (Proceso p : procesos) {
            System.out.println("Ejecutando " + p.getNombre() + " durante " + p.getRafagaCPU() + " unidades");
            try {
                Thread.sleep(p.getRafagaCPU() * 5000); // 5 segundos por unidad
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
  
}
