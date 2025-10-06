package org.example.modelviewcontroller.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Represents the top-level response from the author profiles search.
 * It's designed to handle a nested JSON structure.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record AuthorSearchResponse(
        @JsonProperty("profiles")
        Profiles profiles
) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Profiles(
            @JsonProperty("authors")
            List<Author> authors
    ) {}
}