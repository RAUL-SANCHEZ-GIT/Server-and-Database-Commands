package org.example.modelviewcontroller.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ArticleSearchResponse(
        @JsonProperty("articles")
        List<Article> articles
) {}