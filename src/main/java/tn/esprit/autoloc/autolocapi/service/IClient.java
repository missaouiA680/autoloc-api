package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.domain.Client;
import tn.esprit.autoloc.autolocapi.web.dto.ClientRequestDto;
import tn.esprit.autoloc.autolocapi.web.dto.ClientResponseDto;
import java.util.List;

public interface IClient {
    List<Client> findAll();
    Client findById(Long id);
    Client create(Client client);
    Client update(Long id, Client client);
    void deleteById(Long id);

    ClientResponseDto createFromDto(ClientRequestDto dto);
    ClientResponseDto getClientDto(Long id);
}
