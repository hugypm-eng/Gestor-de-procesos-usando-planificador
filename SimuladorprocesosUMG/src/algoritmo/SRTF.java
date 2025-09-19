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
public class SRTF {
    public List<Proceso> planificar(List<Proceso> procesosOriginales) {
        List<Proceso> resultado = new ArrayList<>();
        List<Proceso> cola = new ArrayList<>();

        int tiempo = 0;
        int procesosCompletados = 0;
        int totalProcesos = procesosOriginales.size();

        while (procesosCompletados < totalProcesos) {
            // Agregar procesos que han llegado
            for (Proceso p : procesosOriginales) {
                if (p.getTiempoLlegada() == tiempo) {
                    cola.add(new Proceso(p.getNombre(), p.getTiempoLlegada(), p.getRafagaCPU()));
                }
            }

            // Seleccionar el proceso con menor tiempo restante
            Proceso actual = cola.stream()
                .filter(p -> p.getTiempoRestante() > 0)
                .min(Comparator.comparingInt(Proceso::getTiempoRestante))
                .orElse(null);

            if (actual != null) {
                actual.setTiempoRestante(actual.getTiempoRestante() - 1);
                resultado.add(new Proceso(actual.getNombre(), tiempo, 1)); // registrar ejecución

                if (actual.getTiempoRestante() == 0) {
                    procesosCompletados++;
                }
            } else {
                // CPU está ociosa
                resultado.add(new Proceso("IDLE", tiempo, 1));
            }

            tiempo++;
        }

        return resultado;
    }

}
