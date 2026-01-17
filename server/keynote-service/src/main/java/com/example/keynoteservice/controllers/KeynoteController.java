package com.example.keynoteservice.controllers;

import com.example.keynoteservice.entities.Keynote;
import com.example.keynoteservice.services.KeynoteService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/keynotes")
public class KeynoteController {
    private final KeynoteService service;

    @GetMapping()
    public List<Keynote> fetchAll() {
        return service.getAllKeynotes();
    }

    @GetMapping("/{id}")
    public Keynote fetchById(@PathVariable String id) {
        return service.getKeynoteById(id);
    }

    @PostMapping()
    public Keynote save(@RequestBody Keynote keynote) {
        return service.createKeynote(keynote);
    }

    @PutMapping("/{id}")
    public Keynote update(@PathVariable String id, @RequestBody Keynote keynote) {
        return service.updateKeynote(id, keynote);
    }

    @RequestMapping("/delete")
    public String delete(String id) {
        return service.deleteKeynote(id);
    }
}
