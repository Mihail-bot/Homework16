package org.skypro.skyshop.model.service;

import org.skypro.skyshop.model.search.SearchResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SearchService {

    // Приватное финальное поле для хранилища
    private final StorageService storageService;

    @Autowired
    public SearchService(StorageService storageService) {
        this.storageService = storageService;
    }
    public List<SearchResult> search(String query) {
        return storageService.getProductStorage().values().stream()
                .filter(item -> item.getName().contains(query))
                .map(SearchResult::fromSearchable)
                .collect(Collectors.toList());

    }
}
