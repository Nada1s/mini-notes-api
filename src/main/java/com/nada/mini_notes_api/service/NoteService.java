package com.nada.mini_notes_api.service;

import com.nada.mini_notes_api.dto.CreateNoteRequest;
import com.nada.mini_notes_api.exception.NotFoundException;
import com.nada.mini_notes_api.model.Note;
import com.nada.mini_notes_api.repo.NoteRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class NoteService {

    private final NoteRepository repo;
    private final AtomicLong idCounter = new AtomicLong(1);

    public NoteService(NoteRepository repo) {
        this.repo = repo;
    }

    public List<Note> getAll() {
        return repo.findAll();
    }

    public Note getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Note not found: " + id));
    }

    public Note create(CreateNoteRequest req) {
        Note note = new Note(
                idCounter.getAndIncrement(),
                req.getTitle().trim(),
                req.getContent(),
                Instant.now()
        );
        return repo.save(note);
    }

    public void delete(Long id) {
        boolean deleted = repo.deleteById(id);
        if (!deleted) {
            throw new NotFoundException("Note not found: " + id);
        }
    }
}
