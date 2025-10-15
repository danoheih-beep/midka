package com.example.demo.eshop.controller;

import com.example.demo.eshop.service.CountryService;
import jakarta.persistence.Entity;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/countries")
@RequiredArgsConstructor
public class CountryController {
    private final CountryService countryService;

    @GetMapping
    public ResponseEntity<List<Country>> getAll() {
        return ResponseEntity.ok(countryService.getAllCountries());
    }

    @PostMapping
        public ResponseEntity<Void> addCountry(@RequestBody Country country) {
            countryService.addCountry(country);
            return ResponseEntity.ok().build();
        }

        @PutMapping("/{id}")
        public ResponseEntity<Void> updateCountry(@PathVariable Long id, @RequestBody Country country) {
            countryService.updateCountry(id, country);
            return ResponseEntity.ok().build();
        }
    }

}