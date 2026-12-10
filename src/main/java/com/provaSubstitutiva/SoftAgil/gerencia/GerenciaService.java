package com.provaSubstitutiva.SoftAgil.gerencia;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class GerenciaService {
    @Autowired
    private GerenciaRepository gerenciaRepository;

    @Autowired
    private GerenciaRepository emprestaRepository;

    public List<Gerencia> listarTodas() {
        return emprestaRepository.findAll();
    }

    public boolean deletar(Integer id) {
        if (gerenciaRepository.existsById(id)) {
            gerenciaRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Gerencia criar(GerenciasDto dto) {
        return emprestaRepository.save(Gerencia.fromDto(dto));
    }


    public Gerencia buscarPorId(Integer id) {
        return emprestaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException());
    }
}
