package org.example.modelviewcontroller.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents a single article from the Google Scholar API response.
 * This version includes a nested record for handling citation data.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Article(
        String title,
        String link,
        String authors,
        String publication,
        String year,

        @JsonProperty("cited_by")
        CitedBy citedBy
) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record CitedBy(Integer value) {
    }
}

