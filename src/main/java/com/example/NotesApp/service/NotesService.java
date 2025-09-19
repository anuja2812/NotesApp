package com.example.NotesApp.service;

import com.example.NotesApp.model.Notes;
import com.example.NotesApp.model.User;
import com.example.NotesApp.repository.NotesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotesService {

    private final NotesRepository notesRepository;

    public NotesService(NotesRepository notesRepository) {
        this.notesRepository = notesRepository;
    }

    public List<Notes> getNotesByUser(User user) {
        return notesRepository.findByUser(user);
    }

    public Notes getNoteById(Long id) {
        return notesRepository.findById(id).orElse(null);
    }

    public void saveNotes(Notes note) {
        notesRepository.save(note); // save() works for both insert & update
    }

    public void deleteNotes(Long id) {
        notesRepository.deleteById(id);
    }
}
