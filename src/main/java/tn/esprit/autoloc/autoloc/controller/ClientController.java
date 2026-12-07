
package tn.esprit.autoloc.autoloc.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.autoloc.dto.ClientResponseDto;
import tn.esprit.autoloc.autoloc.service.IClientService;

@RestController
@RequestMapping("/api/clients")
@AllArgsConstructor
public class ClientController {

    private final IClientService clientService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClientResponseDto addClient(
            @Valid @RequestBody ClientRequestDto clientDto) {

        return clientService.addClient(clientDto);
    }

    @GetMapping("/{id}")
    public ClientResponseDto getClientById(
            @PathVariable Long id) {

        return clientService.getClientById(id);
    }
}