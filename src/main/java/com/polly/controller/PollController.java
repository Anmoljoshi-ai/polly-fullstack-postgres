package com.polly.controller;

import com.polly.model.Poll;
import com.polly.service.PollService;
import com.polly.dto.CreatePollRequest;
import com.polly.dto.VoteRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/polls")
public class PollController {

    private final PollService pollService;

    public PollController(PollService pollService) { this.pollService = pollService; }

    @PostMapping
    public ResponseEntity<Poll> create(@RequestHeader(name = "X-User-Id", required = false) String userId, @RequestBody CreatePollRequest req) {
        Poll p = pollService.create(userId, req);
        return ResponseEntity.status(201).body(p);
    }

    @GetMapping("/{slug}")
    public ResponseEntity<Poll> getBySlug(@PathVariable String slug) {
        Optional<Poll> p = pollService.findBySlug(slug);
        return p.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/votes")
    public ResponseEntity<Void> vote(@PathVariable Long id, @RequestHeader(name = "X-User-Id", required = false) Long userId, @RequestBody VoteRequest req) {
        pollService.vote(id, userId, req);
        return ResponseEntity.accepted().build();
    }

    @GetMapping("/{id}/results")
    public ResponseEntity<Map<String,Object>> results(@PathVariable Long id) {
        return ResponseEntity.ok(pollService.results(id));
    }

    @PostMapping("/{id}/follow")
    public ResponseEntity<Void> follow(@PathVariable Long id, @RequestHeader(name = "X-User-Id") Long userId) {
        pollService.follow(id, userId);
        return ResponseEntity.accepted().build();
    }
}
