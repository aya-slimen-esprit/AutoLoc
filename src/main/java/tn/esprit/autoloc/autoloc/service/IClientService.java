package tn.esprit.autoloc.autoloc.service;

import tn.esprit.autoloc.autoloc.domain.Client;
import tn.esprit.autoloc.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.autoloc.dto.ClientResponseDto;

import java.util.List;

public interface IClientService {

    Client ajouterClient(Client client);

    Client modifierClient(Client client);

    List<Client> afficherToutesClients();

    Client afficherClientById(Long id);

    void supprimerClient(Long id);

    // Méthodes DTO
    ClientResponseDto addClient(ClientRequestDto client);

    ClientResponseDto getClientById(Long id);
}
