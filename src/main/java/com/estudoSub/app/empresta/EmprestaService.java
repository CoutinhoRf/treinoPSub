package com.estudoSub.app.empresta;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class EmprestaService {

    @Autowired
    private EmprestaRepository emprestaRepository;

    public List<Empresta> listarTodas() {
        return emprestaRepository.findAll();
    }

    public Empresta criar(EmprestasDto dto) {
        return emprestaRepository.save(Empresta.fromDto(dto));
    }


    public Empresta buscarPorId(Integer id) {
        return emprestaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException());
    }
}
