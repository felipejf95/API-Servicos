package com.felipe.servicos.controller;

import com.felipe.servicos.entity.Prestador;
import com.felipe.servicos.service.PrestadorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prestadores")
public class PrestadorController {

    private final PrestadorService prestadorService;

    public PrestadorController(PrestadorService prestadorService) {
        this.prestadorService = prestadorService;
    }

    @PostMapping
    public String createPrestador(@RequestBody Prestador prestador){
        return prestadorService.createPrestador(prestador);
    }

    @GetMapping
    public List<Prestador> listarPrestadores(){
        return prestadorService.getPrestadores();
    }

    @GetMapping("/{id}")
    public Prestador buscarPrestador(@PathVariable Long id){
        return prestadorService.getPrestador(id);
    }

    @PutMapping
    public String atualizarPrestador(@RequestBody Prestador prestador){
        return prestadorService.updatePrestador(prestador);
    }

    @DeleteMapping("/{id}")
    public String deletarPrestador(@PathVariable Long id){
        return prestadorService.deletePrestador(id);
    }

}
