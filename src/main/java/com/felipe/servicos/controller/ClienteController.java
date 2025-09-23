package com.felipe.servicos.controller;

import com.felipe.servicos.entity.Cliente;
import com.felipe.servicos.service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cliente")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    public String createCliente(@RequestBody Cliente cliente){
        return clienteService.createCliente(cliente);
    }

    @GetMapping
    public List<Cliente> getClientes(){
        return clienteService.getClientes();
    }

    @GetMapping("/{id}")
    public Cliente getCliente(@PathVariable Long id){
        return clienteService.getCliente(id);
    }

    @PutMapping
    public List<Cliente> atualizarCliente(@RequestBody Cliente cliente){
        return clienteService.updateCliente(cliente);
    }

    @DeleteMapping("/{id}")
    public String deletarCliente(@RequestParam Long id){
        return clienteService.deleteCliente(id);
    }





}
