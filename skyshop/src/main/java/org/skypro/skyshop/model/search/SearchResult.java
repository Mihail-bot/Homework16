package org.skypro.skyshop.model.search;

import java.util.UUID;

public class SearchResult {
    private final UUID id;
    private final String name;
    private final String contentType;

    public SearchResult(UUID id, String contentType, String name) {
        this.id = id;
        this.contentType = contentType;
        this.name = name;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getContentType() {
        return contentType;
    }

    public static SearchResult fromSearchable(Searchable searchable) {
        if(searchable != null){
            return new SearchResult(
                    searchable.getId(),
                    searchable.getContentType(),
                    searchable.getName()

            );
        }
        throw new IllegalArgumentException("Searchable object cannot be null");
    }

}
