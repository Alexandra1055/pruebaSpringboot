package org.example.apiexam.controller;

import lombok.RequiredArgsConstructor;
import org.example.apiexam.dto.BreadDto;
import org.example.apiexam.service.BreadService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bread")
@RequiredArgsConstructor
public class BreadController {

    private final BreadService breadService;

    // CUINER o PROPIETARI
    @PreAuthorize("hasAnyRole('CUINER','PROPIETARI')")
    @GetMapping
    public List<BreadDto> listAll() {
        return breadService.listAll();
    }

    // CUINER o PROPIETARI
    @PreAuthorize("hasAnyRole('CUINER','PROPIETARI')")
    @GetMapping("/{id}")
    public BreadDto getById(@PathVariable Long id) {
        return breadService.getById(id);
    }
}
