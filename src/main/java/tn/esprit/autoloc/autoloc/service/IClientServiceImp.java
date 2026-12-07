
package tn.esprit.autoloc.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import tn.esprit.autoloc.autoloc.domain.Client;
import tn.esprit.autoloc.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.autoloc.dto.ClientResponseDto;
import tn.esprit.autoloc.autoloc.mapper.ClientMapper;
import tn.esprit.autoloc.autoloc.repository.ClientRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class IClientServiceImp implements IClientService {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    // Anciennes méthodes

    @Override
    public Client ajouterClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public Client modifierClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public List<Client> afficherToutesClients() {
        return clientRepository.findAll();
    }

    @Override
    public Client afficherClientById(Long id) {
        return clientRepository.findById(id).orElse(null);
    }

    @Override
    public void supprimerClient(Long id) {
        clientRepository.deleteById(id);
    }

    // Nouvelles méthodes DTO

    @Override
    public ClientResponseDto addClient(ClientRequestDto clientDto) {

        Client client = clientMapper.toEntity(clientDto);

        client.setDateInscription(LocalDate.now());

        Client savedClient = clientRepository.save(client);

        return clientMapper.toDto(savedClient);
    }

    @Override
    public ClientResponseDto getClientById(Long id) {

        Client client = clientRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Client introuvable"));

        return clientMapper.toDto(client);
    }
}