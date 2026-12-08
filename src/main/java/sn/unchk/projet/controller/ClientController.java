package sn.unchk.projet.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import sn.unchk.projet.DTO.CreateClientDTO;
import sn.unchk.projet.entity.Client;
import sn.unchk.projet.services.ClientService;

import java.util.List;

@RestController
@RequestMapping("/api/v1.0/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Client createClient(@RequestBody @Valid CreateClientDTO dto) {
        return clientService.addClient(dto);
    }

    @GetMapping("/{id}")
    public Client findById(@PathVariable long id) {
        return clientService.getClient(id);
    }

    @GetMapping
    public List<Client> findAll() {
        return clientService.listClients();
    }

    @PutMapping("/{id}")
    public Client updateClient(@PathVariable long id, @RequestBody @Valid CreateClientDTO dto) {
        return clientService.updateClient(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteClient(@PathVariable long id) {
        clientService.deleteClient(id);
    }
}
