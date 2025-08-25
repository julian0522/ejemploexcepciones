package com.devsenior.julian;

import java.util.HashMap;
import java.util.Map;

import com.devsenior.julian.Excepciones.ClientNotFountException;
import com.devsenior.julian.Excepciones.InvalidOrderException;

public class OrderService {
    private Map<String, Map<String, Integer>> orders = new HashMap<>();
    private ClientService clientService;

    public OrderService(ClientService clientService){
        this.clientService = clientService;
    }

    public void createOrder(String clientId, String product, int amount) throws InvalidOrderException{
        if (amount <= 0){
            throw new InvalidOrderException("La cantidad del producto debe ser positiva");
        }

        try {
            clientService.SearchClient(clientId);
        } catch (ClientNotFountException e) {
            throw new InvalidOrderException(e.getMessage());
        }

        var ordersClient = orders.get(clientId);
        if (ordersClient == null){
            ordersClient = new HashMap<>();
            orders.put(clientId, ordersClient);
        }
        ordersClient.put(product, amount);
    }

    public int searchOrder(String clientId, String product) {
        if (!orders.containsKey(clientId)) {
            throw new ClientNotFountException("El cliente con ID " + clientId + " no existe.");
        }
        return orders.get(clientId).getOrDefault(product, 0);
    }
}
