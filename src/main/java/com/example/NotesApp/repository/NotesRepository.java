
package com.example.NotesApp.repository;

import com.example.NotesApp.model.Notes;
import com.example.NotesApp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotesRepository extends JpaRepository<Notes, Long> {
    List<Notes> findByUser(User user);
}
