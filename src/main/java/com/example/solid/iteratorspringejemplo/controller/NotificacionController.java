package com.example.solid.iteratorspringejemplo.controller;

import com.example.solid.iteratorspringejemplo.collection.HistorialNotificaciones;
import com.example.solid.iteratorspringejemplo.collection.Iterador;
import com.example.solid.iteratorspringejemplo.model.Notificacion;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/notificaciones")
public class NotificacionController {

    private final HistorialNotificaciones historial;

    public NotificacionController(HistorialNotificaciones historial) {
        this.historial = historial;
    }

    @GetMapping("/pendientes")
    public ResponseEntity<List<String>> obtenerPendientes() {
        List<String> pendientes = new ArrayList<>();

        // Obtenemos el iterador específico
        Iterador<Notificacion> iterador = historial.crearIteradorNoLeidas();

        // Recorremos la colección usando el iterador
        // El cliente NO sabe que hay mensajes leídos mezclados, el iterador los filtra.
        while (iterador.tieneSiguiente()) {
            Notificacion n = iterador.siguiente();
            pendientes.add(n.getMensaje());
        }

        return ResponseEntity.ok(pendientes);
    }
}