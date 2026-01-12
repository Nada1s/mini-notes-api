package com.nada.mini_notes_api.repo;

import com.nada.mini_notes_api.model.Note;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class NoteRepository {
    private final Map<Long, Note> store = new ConcurrentHashMap<>();

    public List<Note> findAll() {
        return store.values().stream()
                .sorted(Comparator.comparing(Note::getCreatedAt).reversed())
                .toList();
    }

    public Optional<Note> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Note save(Note note) {
        store.put(note.getId(), note);
        return note;
    }

    public boolean deleteById(Long id) {
        return store.remove(id) != null;
    }
}
