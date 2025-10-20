//package com.pointofsales.sales.service;
//
//import com.pointofsales.sales.model.Client;
//import com.pointofsales.sales.repository.ClientRepository;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class ClientService {
//    private final ClientRepository clientRepository;
//
//    public ClientService(ClientRepository clientRepository) {
//        this.clientRepository = clientRepository;
//    }
//
//    public List<Client> getAllClients() {
//        return clientRepository.findAll();
//    }
//
//    public Client getClientById(Integer id) {
//        return clientRepository.findById(id).orElse(null);
//    }
//
//    public Client saveClient(Client client) {
//        return clientRepository.save(client);
//    }
//
//    public void deleteClient(Integer id) {
//        clientRepository.deleteById(id);
//    }
//}
//
