package com.moodboard.moodboard_backend.service;

import com.moodboard.moodboard_backend.model.Journal;
import com.moodboard.moodboard_backend.Repository.JournalRepository;
import com.moodboard.moodboard_backend.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class JournalService {

    @Autowired
    private JournalRepository journalRepository;

    @Autowired
    private UserRepository userRepository;

    // Create journal entry
    public String createJournal(Long userId, Journal journal) {
        var user = userRepository.findById(userId);
        if (user.isEmpty()) {
            return "User not found!";
        }
        journal.setUser(user.get());
        journalRepository.save(journal);
        return "Journal saved successfully!";
    }

    // Get all journals of a user
    public List<Journal> getJournals(Long userId) {
        var user = userRepository.findById(userId);
        return journalRepository
                .findByUserOrderByCreatedAtDesc(user.get());
    }

    // Get single journal by id
    public Optional<Journal> getJournalById(Long journalId) {
        return journalRepository.findById(journalId);
    }

    // Update journal
    public String updateJournal(Long journalId,
                                Journal updatedJournal) {
        var journal = journalRepository.findById(journalId);
        if (journal.isEmpty()) {
            return "Journal not found!";
        }
        journal.get().setTitle(updatedJournal.getTitle());
        journal.get().setContent(updatedJournal.getContent());
        journal.get().setMoodTag(updatedJournal.getMoodTag());
        journalRepository.save(journal.get());
        return "Journal updated successfully!";
    }

    // Delete journal
    public String deleteJournal(Long journalId) {
        var journal = journalRepository.findById(journalId);
        if (journal.isEmpty()) {
            return "Journal not found!";
        }
        journalRepository.delete(journal.get());
        return "Journal deleted successfully!";
    }

    // Search journals by keyword
    public List<Journal> searchJournals(Long userId,
                                        String keyword) {
        var user = userRepository.findById(userId);
        return journalRepository
                .findByUserAndTitleContaining(
                        user.get(), keyword);
    }
}
