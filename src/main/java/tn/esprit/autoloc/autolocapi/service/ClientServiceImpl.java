package tn.esprit.autoloc.autolocapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.domain.Client;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.IClientRepository;
import tn.esprit.autoloc.autolocapi.web.dto.ClientMapper;
import tn.esprit.autoloc.autolocapi.web.dto.ClientRequestDto;
import tn.esprit.autoloc.autolocapi.web.dto.ClientResponseDto;
import java.util.List;

@Service
public class ClientServiceImpl implements IClient {

    @Autowired
    private IClientRepository clientRepository;

    @Autowired
    private ClientMapper clientMapper;

    @Override
    public List<Client> findAll() { return clientRepository.findAll(); }

    @Override
    public Client findById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client introuvable avec l'identifiant " + id));
    }

    @Override
    public Client create(Client client) { return clientRepository.save(client); }

    @Override
    public Client update(Long id, Client client) {
        Client existing = findById(id);
        existing.setNom(client.getNom());
        existing.setPrenom(client.getPrenom());
        existing.setEmail(client.getEmail());
        existing.setTelephone(client.getTelephone());
        existing.setNumPermis(client.getNumPermis());
        existing.setDateInscription(client.getDateInscription());
        return clientRepository.save(existing);
    }

    @Override
    public void deleteById(Long id) { findById(id); clientRepository.deleteById(id); }

    @Override
    public ClientResponseDto createFromDto(ClientRequestDto dto) {
        Client client = clientMapper.toEntity(dto);
        Client saved = clientRepository.save(client);
        return clientMapper.toResponseDto(saved);
    }

    @Override
    public ClientResponseDto getClientDto(Long id) {
        return clientMapper.toResponseDto(findById(id));
    }
}
