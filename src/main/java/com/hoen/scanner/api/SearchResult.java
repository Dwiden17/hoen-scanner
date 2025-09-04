package com.hoen.scanner.api;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SearchResult {
    private String city;
    private String kind;  // "hotel" or "car"
    private String title;

    public SearchResult() { }

    public SearchResult(String city, String kind, String title) {
        this.city = city;
        this.kind = kind;
        this.title = title;
    }

    @JsonProperty
    public String getCity() { return city; }

    @JsonProperty
    public String getKind() { return kind; }

    @JsonProperty
    public String getTitle() { return title; }
}
