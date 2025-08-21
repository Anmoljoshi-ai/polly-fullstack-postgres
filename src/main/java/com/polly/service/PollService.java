package com.polly.service;

import com.polly.model.Choice;
import com.polly.model.Poll;
import com.polly.model.Vote;
import com.polly.model.Follow;
import com.polly.repository.PollRepository;
import com.polly.repository.VoteRepository;
import com.polly.repository.FollowRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PollService {
    private final PollRepository pollRepository;
    private final VoteRepository voteRepository;
    private final FollowRepository followRepository;

    public Poll create(String ownerId, com.polly.dto.CreatePollRequest req) {
        Poll p = new Poll();
        p.setOwnerId(ownerId == null ? null : Long.valueOf(ownerId));
        p.setTitle(req.title());
        p.setDescription(req.description());
        p.setMultiSelect(req.multiSelect());
        p.setAnonymous(req.anonymous());
        p.setVisibility(req.visibility());
        p.setStartsAt(req.startsAt());
        p.setEndsAt(req.endsAt());
        p.setArchived(false);
        p.setCreatedAt(Instant.now());
        List<Choice> choices = req.choices().stream().map(Choice::new).collect(Collectors.toList());
        p.setChoices(choices);
        p.setSlug(slugify(req.title()));
        return pollRepository.save(p);
    }

    public Optional<Poll> findBySlug(String slug) { return pollRepository.findBySlug(slug); }

    @Transactional
    public void vote(Long pollId, Long userId, com.polly.dto.VoteRequest req) {
        Poll poll = pollRepository.findById(pollId).orElseThrow();
        if (userId != null && voteRepository.existsByPollIdAndUserId(pollId, userId)) {
            throw new IllegalStateException("already voted");
        }
        Vote v = new Vote();
        v.setPollId(pollId);
        v.setUserId(userId);
        v.setChoiceIds(req.choiceIds());
        v.setCreatedAt(Instant.now());
        voteRepository.save(v);
    }

    public Map<String, Object> results(Long pollId) {
        List<Vote> votes = voteRepository.findAll().stream().filter(v -> Objects.equals(v.getPollId(), pollId)).collect(Collectors.toList());
        Map<String, Integer> counts = new HashMap<>();
        for (Vote v: votes) {
            for (String cid: v.getChoiceIds()) counts.put(cid, counts.getOrDefault(cid, 0) + 1);
        }
        int total = votes.size();
        return Map.of("counts", counts, "total", total);
    }

    public void follow(Long pollId, Long userId) {
        if (followRepository.existsByPollIdAndUserId(pollId, userId)) return;
        Follow f = new Follow();
        f.setPollId(pollId);
        f.setUserId(userId);
        f.setCreatedAt(Instant.now());
        followRepository.save(f);
    }

    private static String slugify(String in) {
        if (in == null) return UUID.randomUUID().toString().substring(0,8);
        return in.toLowerCase().replaceAll("[^a-z0-9\\s-]", "").trim().replaceAll("\\s+","-") + "-" + UUID.randomUUID().toString().substring(0,6);
    }
}
