package com.polly.dto;

import java.util.List;

public record VoteRequest(List<String> choiceIds) {}
