package com.nada.mini_notes_api.controller;

import com.nada.mini_notes_api.dto.CreateNoteRequest;
import com.nada.mini_notes_api.model.Note;
import com.nada.mini_notes_api.service.NoteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class NoteController {

    private final NoteService service;

    public NoteController(NoteService service){
        this.service = service;
    }

    @GetMapping("/health")
    public String health(){
        return "ok";
    }

    @GetMapping("/notes")
    public List<Note> getAll(){
        return service.getAll();
    }

    @GetMapping("/notes/{id}")
    public Note getById(@PathVariable Long id){
        return service.getById(id);
    }

    @PostMapping("/notes")
    @ResponseStatus(HttpStatus.CREATED)
    public Note create(@Valid @RequestBody CreateNoteRequest req){
        return service.create(req);
    }

    @DeleteMapping("/notes/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
        service.delete(id);
    }
}
