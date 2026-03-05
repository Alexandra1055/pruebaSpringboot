package org.example.apiexam.service;

import lombok.RequiredArgsConstructor;
import org.example.apiexam.dto.BreadDto;
import org.example.apiexam.model.Bread;
import org.example.apiexam.repository.BreadRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BreadService {

    private final BreadRepository breadRepository;

    public List<BreadDto> listAll() {
        return breadRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    public BreadDto getById(Long id) {
        Bread bread = breadRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No existeix el bread amb id " + id));
        return toDto(bread);
    }

    private BreadDto toDto(Bread b) {
        return new BreadDto(b.getId(), b.getName(), b.isGlutenFree());
    }
}
