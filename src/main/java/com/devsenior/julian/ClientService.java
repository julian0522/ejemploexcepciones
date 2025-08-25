package com.devsenior.julian;

import java.util.HashMap;
import java.util.Map;

import com.devsenior.julian.Excepciones.ClientNotFountException;

public class ClientService {
    private Map<String, String> clientes = new HashMap<>();

    public boolean RegisterClient(String id, String nombre){

        if ((id == null || id.isBlank()) || (nombre == null || nombre.isBlank())){
            System.out.println("Los parametros para registrar al cliente son requeridos");
            return false;
        }

        clientes.put(id, nombre);
        return true;
    }

    public String SearchClient(String id){
        if (!clientes.containsKey(id)){
            throw new ClientNotFountException("el cliente con ID: " + id + " no existe.");
        }
        return clientes.get(id);
    }
}
