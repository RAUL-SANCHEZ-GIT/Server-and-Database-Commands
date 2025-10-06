package org.example.modelviewcontroller.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A simplified data model representing a Google Scholar author.
 * It only includes the essential fields: name, affiliations, and email.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Author(

        @JsonProperty("name")
        String name,

        @JsonProperty("affiliations")
        String affiliations,

        @JsonProperty("author_id") // <-- ADD THIS LINE
        String author_id,

        @JsonProperty("email")
        String email

) {}