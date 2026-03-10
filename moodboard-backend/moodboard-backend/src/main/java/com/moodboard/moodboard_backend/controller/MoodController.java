package com.moodboard.moodboard_backend.controller;

import com.moodboard.moodboard_backend.model.Mood;
import com.moodboard.moodboard_backend.service.MoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/mood")
@CrossOrigin(origins = "*")
public class MoodController {

    @Autowired
    private MoodService moodService;

    // MOOD CHECKIN API
    @PostMapping("/checkin/{userId}")
    public String checkIn(@PathVariable Long userId,
                          @RequestBody Mood mood) {
        return moodService.checkIn(userId, mood);
    }

    // GET MOOD HISTORY API
    @GetMapping("/history/{userId}")
    public List<Mood> getMoodHistory(@PathVariable Long userId) {
        return moodService.getMoodHistory(userId);
    }

    // GET COMMUNITY MOODS API
    @GetMapping("/community")
    public List<Mood> getCommunityMoods() {
        return moodService.getCommunityMoods();
    }
}
