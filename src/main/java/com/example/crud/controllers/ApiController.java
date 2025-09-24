package com.example.crud.controllers;

import com.example.crud.service.AddressSearch;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/address")
public class ApiController {
    private final AddressSearch addressSearch;

    public ApiController(AddressSearch addressSearch) {
        this.addressSearch = addressSearch;
    }

    // Get da API
    @GetMapping("/search")
    public ResponseEntity<String> searchAddress(
            @RequestParam String state,
            @RequestParam String city,
            @RequestParam String street) {

        String cep = addressSearch.searchAddress(state, city, street);
        return ResponseEntity.ok(cep);
    }

    @GetMapping("/match")
    public ResponseEntity<Boolean> matchCep(
            @RequestParam String cep,
            @RequestParam String distribution_center) {
        //Questão 5: o endpoint chamando a Service
        boolean result = addressSearch.isCepMatchingDistributionCenter(cep, distribution_center);
        return ResponseEntity.ok(result);
    }
}

//Questão 7: Criar a request via postaman
//http://localhost:8080/api/address/match?cep=08820430&distribution_center=Mogi das Cruzes
