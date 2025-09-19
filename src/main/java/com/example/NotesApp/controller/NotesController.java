package com.example.NotesApp.controller;

import com.example.NotesApp.model.Notes;
import com.example.NotesApp.model.User;
import com.example.NotesApp.service.NotesService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/notes")
public class NotesController {

    private final NotesService notesService;

    public NotesController(NotesService notesService) {
        this.notesService = notesService;
    }

    // Show Notes + also handle edit
    @GetMapping
    public String listNotes(@RequestParam(value = "editId", required = false) Long editId,
                            Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        model.addAttribute("notesList", notesService.getNotesByUser(user));

        // If editId is provided, load that note into form
        if (editId != null) {
            Notes note = notesService.getNoteById(editId);
            if (note != null && note.getUser().getId() == user.getId()) {
                model.addAttribute("note", note); // pre-fill form
                model.addAttribute("isEdit", true);
            }
        } else {
            model.addAttribute("note", new Notes()); // empty form
            model.addAttribute("isEdit", false);
        }

        return "notes"; // Thymeleaf page
    }

    // Handle Save (Add new OR Update existing)
    @PostMapping("/save")
    public String saveOrUpdateNotes(@ModelAttribute Notes notes, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        notes.setUser(user);
        notesService.saveNotes(notes); // works for both add & update
        return "redirect:/notes";
    }
    

    // Delete
    @GetMapping("/delete/{id}")
    public String deleteNotes(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        notesService.deleteNotes(id);
        return "redirect:/notes";
    }
}
