package org.skypro.skyshop.model.search;

import com.fasterxml.jackson.annotation.JsonProperty;

public final class SearchResult {
    @JsonProperty
    private final String id;
    @JsonProperty
    private final String name;
    @JsonProperty
    private final String contentType;

    private SearchResult(String id, String name, String contentTye) {
        this.id = id;
        this.name = name;
        this.contentType = contentTye;
    }

    public static SearchResult fromSearchable(Searchable searchable) {
        return new SearchResult(searchable.getId().toString(),
                searchable.getName(), searchable.getContentType());
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getContentType() {
        return contentType;
    }
}
