package com.devsenior.julian;

import com.devsenior.julian.Excepciones.ClientNotFountException;
import com.devsenior.julian.Excepciones.InvalidOrderException;

public class Main {
    public static void main(String[] args) {
        
        /*
         * Desarrolla un sistema de gestión de clientes y pedidos que permita a los usuarios registrar clientes, 
         * crear pedidos y buscar pedidos. El sistema debe manejar adecuadamente las excepciones relacionadas 
         * con la gestión de clientes y pedidos utilizando excepciones personalizadas tanto verificadas (checked) 
         * como no verificadas (unchecked).
         */


         var clientService = new ClientService();
        var orderService = new OrderService(clientService);

        try {
            clientService.RegisterClient("C001", "Juan Perez");
            orderService.createOrder("C001", "Laptop", 2);
            System.out.println("Cantidad de Laptops para C001: " + orderService.searchOrder("C001", "Laptop"));
            orderService.createOrder("C002", "Monitor", 1);
        } catch (ClientNotFountException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InvalidOrderException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            clientService.SearchClient("C002");
        } catch (ClientNotFountException e) {
            System.out.println("Error: " + e.getMessage());
        }

        
    }
}