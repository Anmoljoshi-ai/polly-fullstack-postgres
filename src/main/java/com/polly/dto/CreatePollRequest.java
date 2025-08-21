package com.polly.dto;

import java.time.Instant;
import java.util.List;

public record CreatePollRequest(String title, String description, List<String> choices, boolean multiSelect, boolean anonymous, String visibility, Instant startsAt, Instant endsAt) {}
