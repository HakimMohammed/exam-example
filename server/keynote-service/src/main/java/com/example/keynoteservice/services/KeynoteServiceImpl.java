package com.example.keynoteservice.services;

import com.example.keynoteservice.entities.Keynote;
import com.example.keynoteservice.repositories.KeynoteRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class KeynoteServiceImpl implements KeynoteService {

    private final KeynoteRepository repository;

    @Override
    public List<Keynote> getAllKeynotes() {
        return repository.findAll();
    }

    @Override
    public Keynote getKeynoteById(String id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Keynote createKeynote(Keynote keynote) {
        return repository.save(keynote);
    }

    @Override
    public Keynote updateKeynote(String id, Keynote keynote) {
        Keynote existingKeynote = repository.findById(id).orElse(null);

        if (existingKeynote != null) {
            existingKeynote.setFirstName(keynote.getFirstName());
            existingKeynote.setLastName(keynote.getLastName());
            existingKeynote.setEmail(keynote.getEmail());
            existingKeynote.setFunctionality(keynote.getFunctionality());

            return repository.save(existingKeynote);
        } else {
            return null;
        }
    }

    @Override
    public String deleteKeynote(String id) {
        Keynote keynote = repository.findById(id).orElse(null);
        if (keynote != null) {
            repository.delete(keynote);
            return "Keynote with ID " + id + " has been deleted.";
        }
        return "Keynote with ID " + id + " not found.";
    }
}
