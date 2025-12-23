package org.skypro.skyshop.model.service;

import org.skypro.skyshop.model.search.SearchResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;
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

    // Регистронезависимый поиск
    public List<SearchResult> search(String query) {
        if (query == null) {
            return Collections.emptyList();
        }
        String lowerQuery = query.toLowerCase();  // Приводим запрос к нижнему регистру



        return storageService.getProductStorage().values().stream()
                .filter(item -> item.getName().toLowerCase().contains(lowerQuery))   // Сравниваем в нижнем регистре
                .map(SearchResult::fromSearchable)
                .collect(Collectors.toList());
    }
}
