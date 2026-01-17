package com.example.keynoteservice.services;

import com.example.keynoteservice.entities.Keynote;

import java.util.List;

public interface KeynoteService {

    List<Keynote> getAllKeynotes();
    Keynote getKeynoteById(String id);
    Keynote createKeynote(Keynote keynote);
    Keynote updateKeynote(String id, Keynote keynote);
    String deleteKeynote(String id);
}
