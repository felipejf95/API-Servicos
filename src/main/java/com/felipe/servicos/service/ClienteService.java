package com.felipe.servicos.service;

import com.felipe.servicos.entity.Cliente;
import com.felipe.servicos.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> getClientes(){
        return clienteRepository.findAll();
    }

    public String createCliente(Cliente cliente){
        clienteRepository.save(cliente);
        return "Cliente criado com sucesso";
    }

    public Cliente getCliente(Long id){
        return clienteRepository.findById(id).orElse(null);
    }

    public String deleteCliente(Long id){
        clienteRepository.deleteById(id);
        return "Cliente removido com sucesso";
    }

    public List<Cliente> updateCliente(Cliente cliente){
        clienteRepository.save(cliente);
        return getClientes();
    }



}
