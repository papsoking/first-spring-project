package sn.unchk.projet.services;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import sn.unchk.projet.DTO.CreateClientDTO;
import sn.unchk.projet.entity.Client;
import sn.unchk.projet.repository.ClientRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;

    public Client addClient(CreateClientDTO clientDTO) {
        if (clientRepository.existsByEmail(clientDTO.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email déjà utilisé");
        }
        Client client = new Client();
        client.setEmail(clientDTO.email());
        client.setFirstName(clientDTO.firstName());
        client.setLastName(clientDTO.lastName());
        return clientRepository.save(client);
    }

    public List<Client> listClients() {
        return clientRepository.findAll();
    }

    public Client getClient(long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Client introuvable"));
    }

    public Client updateClient(long id, CreateClientDTO clientDTO) {
        Client client = getClient(id);
        if (!client.getEmail().equals(clientDTO.email()) && clientRepository.existsByEmail(clientDTO.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email déjà utilisé");
        }
        client.setEmail(clientDTO.email());
        client.setFirstName(clientDTO.firstName());
        client.setLastName(clientDTO.lastName());
        return clientRepository.save(client);
    }

    public void deleteClient(long id) {
        Client client = getClient(id);
        clientRepository.delete(client);
    }
}
