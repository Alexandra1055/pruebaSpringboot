package org.example.apiexam.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.apiexam.dto.BocataDto;
import org.example.apiexam.dto.CreateBocataRequest;
import org.example.apiexam.service.BocataService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bocata")
@RequiredArgsConstructor
public class BocataController {

    private final BocataService bocataService;

    // Públic (sense JWT)
    @GetMapping
    public List<BocataDto> listAll() {
        return bocataService.listAll();
    }

    // Públic (sense JWT)
    @GetMapping("/{id}")
    public BocataDto getById(@PathVariable Long id) {
        return bocataService.getById(id);
    }

    // Només PROPIETARI
    @PreAuthorize("hasRole('PROPIETARI')")
    @PostMapping
    public ResponseEntity<BocataDto> create(@Valid @RequestBody CreateBocataRequest request) {
        BocataDto created = bocataService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
}
