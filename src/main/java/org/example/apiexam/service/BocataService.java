package org.example.apiexam.service;

import lombok.RequiredArgsConstructor;
import org.example.apiexam.dto.BocataDto;
import org.example.apiexam.dto.CreateBocataRequest;
import org.example.apiexam.error.BocataNotFoundException;
import org.example.apiexam.model.Bocata;
import org.example.apiexam.model.Bread;
import org.example.apiexam.repository.BocataRepository;
import org.example.apiexam.repository.BreadRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BocataService {

    private final BocataRepository bocataRepository;
    private final BreadRepository breadRepository;

    public List<BocataDto> listAll() {
        return bocataRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    public BocataDto getById(Long id) {
        Bocata b = bocataRepository.findById(id)
                .orElseThrow(() -> new BocataNotFoundException(id));
        return toDto(b);
    }

    public BocataDto create(CreateBocataRequest req) {
        Bread bread = breadRepository.findById(req.breadId())
                .orElseThrow(() -> new IllegalArgumentException("No existeix el bread amb id " + req.breadId()));

        Bocata bocata = new Bocata(null, req.name(), req.price(), bread);
        Bocata saved = bocataRepository.save(bocata);
        return toDto(saved);
    }

    private BocataDto toDto(Bocata b) {
        String breadName = (b.getBread() != null) ? b.getBread().getName() : null;
        return new BocataDto(b.getId(), b.getName(), b.getPrice(), breadName);
    }
}
