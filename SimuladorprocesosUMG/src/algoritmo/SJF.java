/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package algoritmo;
import Modelos.Proceso;
import java.util.*;

/**
 *
 * @author danny
 */
public class SJF {
   public List<Proceso> planificar(List<Proceso> procesos) {
        procesos.sort(Comparator.comparingInt(Proceso::getRafagaCPU));
        return procesos;
    }
 
}
