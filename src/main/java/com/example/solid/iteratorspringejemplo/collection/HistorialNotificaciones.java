package com.example.solid.iteratorspringejemplo.collection;

import com.example.solid.iteratorspringejemplo.model.Notificacion;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

// Esta clase actúa como el "Agregado"
@Component
public class HistorialNotificaciones {
    private List<Notificacion> notificaciones = new ArrayList<>();

    public HistorialNotificaciones() {
        // Datos de prueba
        notificaciones.add(new Notificacion("Bienvenido al sistema", true));
        notificaciones.add(new Notificacion("Su pedido ha sido enviado", false));
        notificaciones.add(new Notificacion("Oferta especial fin de semana", true));
        notificaciones.add(new Notificacion("Nueva solicitud de amistad", false));
    }

    public void agregar(String mensaje) {
        notificaciones.add(new Notificacion(mensaje, false));
    }

    // Fábrica del iterador
    public Iterador<Notificacion> crearIteradorNoLeidas() {
        return new IteradorNoLeidas(this.notificaciones);
    }

    // Clase interna para el Iterador Concreto (acceso directo a la lista)
    private class IteradorNoLeidas implements Iterador<Notificacion> {
        private List<Notificacion> lista;
        private int posicion = 0;

        public IteradorNoLeidas(List<Notificacion> lista) {
            this.lista = lista;
        }

        @Override
        public boolean tieneSiguiente() {
            // Avanza la posición hasta encontrar una no leída o el final
            while (posicion < lista.size()) {
                if (!lista.get(posicion).isLeida()) {
                    return true;
                }
                posicion++;
            }
            return false;
        }

        @Override
        public Notificacion siguiente() {
            if (tieneSiguiente()) {
                return lista.get(posicion++);
            }
            return null;
        }
    }
}