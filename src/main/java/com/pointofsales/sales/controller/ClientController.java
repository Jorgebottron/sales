//package com.pointofsales.sales.controller;
//
//import com.pointofsales.sales.model.Client;
//import com.pointofsales.sales.service.ClientService;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/clients")
//public class ClientController {
//    private final ClientService clientService;
//
//    public ClientController(ClientService clientService) {
//        this.clientService = clientService;
//    }
//
//    @GetMapping
//    public List<Client> getAll() {
//        return clientService.getAllClients();
//    }
//
//    @GetMapping("/{id}")
//    public Client getById(@PathVariable Integer id) {
//        return clientService.getClientById(id);
//    }
//
//    @PostMapping
//    public Client create(@RequestBody Client client) {
//        return clientService.saveClient(client);
//    }
//
//    @DeleteMapping("/{id}")
//    public void delete(@PathVariable Integer id) {
//        clientService.deleteClient(id);
//    }
//}
//
