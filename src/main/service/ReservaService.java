package com.barberia.service;

import com.barberia.model.Reserva;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.*;

@Service
public class ReservaService {

    private final String ARCHIVO = "reservas.txt";

    public List<Reserva> listar() {
        List<Reserva> lista = new ArrayList<>();
        try {
            File file = new File(ARCHIVO);
            if (!file.exists()) return lista;

            BufferedReader br = new BufferedReader(new FileReader(file));
            String linea;

            while ((linea = br.readLine()) != null) {
                lista.add(Reserva.fromFileString(linea));
            }
            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public void guardar(Reserva r) {
        try {
            if (existe(r.getFecha(), r.getHora())) return;

            FileWriter fw = new FileWriter(ARCHIVO, true);
            fw.write(r.toFileString() + "\n");
            fw.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean existe(String fecha, String hora) {
        return listar().stream()
                .anyMatch(r -> r.getFecha().equals(fecha) && r.getHora().equals(hora));
    }
}