package com.example.demo.eshop.controller;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Entity
@RequestMapping("/people")
public class PeopleController {

    private final PeopleService peopleService;

    @GetMapping
    public ResponseEntity<List<People>> getAll() {
        return ResponseEntity.ok(peopleService.getAllPeople());
    }

    @PostMapping
    public ResponseEntity<Void> addCountry(@RequestBody People people) {
        peopleService.addPeople(people);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateCountry(@PathVariable Long id, @RequestBody People people) {
        peopleService.updatePeople(id, people);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        return peopleService.deletePeople(id) ?
                ResponseEntity.ok().build() :
                ResponseEntity.notFound().build();
    }
}