package com.moodboard.moodboard_backend.controller;

import com.moodboard.moodboard_backend.model.Journal;
import com.moodboard.moodboard_backend.service.JournalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/journal")
@CrossOrigin(origins = "*")
public class JournalController {

    @Autowired
    private JournalService journalService;

    // CREATE JOURNAL API
    @PostMapping("/create/{userId}")
    public String createJournal(@PathVariable Long userId,
                                @RequestBody Journal journal) {
        return journalService.createJournal(userId, journal);
    }

    // GET ALL JOURNALS API
    @GetMapping("/all/{userId}")
    public List<Journal> getJournals(@PathVariable Long userId) {
        return journalService.getJournals(userId);
    }

    // GET SINGLE JOURNAL API
    @GetMapping("/{journalId}")
    public Optional<Journal> getJournalById(
            @PathVariable Long journalId) {
        return journalService.getJournalById(journalId);
    }

    // UPDATE JOURNAL API
    @PutMapping("/update/{journalId}")
    public String updateJournal(@PathVariable Long journalId,
                                @RequestBody Journal journal) {
        return journalService.updateJournal(journalId, journal);
    }

    // DELETE JOURNAL API
    @DeleteMapping("/delete/{journalId}")
    public String deleteJournal(@PathVariable Long journalId) {
        return journalService.deleteJournal(journalId);
    }

    // SEARCH JOURNALS API
    @GetMapping("/search/{userId}")
    public List<Journal> searchJournals(
            @PathVariable Long userId,
            @RequestParam String keyword) {
        return journalService.searchJournals(userId, keyword);
    }
}
