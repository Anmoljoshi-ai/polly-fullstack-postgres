package com.polly.model;

import jakarta.persistence.Embeddable;
import java.util.UUID;

@Embeddable
public class Choice {
    private String id = UUID.randomUUID().toString();
    private String text;

    public Choice() {}
    public Choice(String text) { this.text = text; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
}
