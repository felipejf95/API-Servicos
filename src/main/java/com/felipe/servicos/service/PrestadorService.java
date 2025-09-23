package com.felipe.servicos.service;

import com.felipe.servicos.entity.Prestador;
import com.felipe.servicos.repository.PrestadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PrestadorService {

    private final PrestadorRepository prestadorRepository;

    public PrestadorService(PrestadorRepository prestadorRepository) {
        this.prestadorRepository = prestadorRepository;
    }

    public List<Prestador> getPrestadores(){
        return prestadorRepository.findAll();
    }

    public Prestador getPrestador(Long id){
        return prestadorRepository.findById(id).orElse(null);
    }

    public String createPrestador(Prestador prestador){
        prestadorRepository.save(prestador);
        return "Prestador Cadastrado com sucesso!";
    }

    public String updatePrestador(Prestador prestador){
        prestadorRepository.save(prestador);
        return  "Prestador Atualizado com sucesso!";
    }

    public String deletePrestador(Long id){
        prestadorRepository.deleteById(id);
        return "Prestador Deletado com sucesso!";
    }

}
