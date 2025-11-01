package org.skypro.skyshop.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.model.search.Searchable;
import org.skypro.skyshop.model.service.SearchService;
import org.skypro.skyshop.model.service.StorageService;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class SearchServiceTest {
    private StorageService storageService;
    private SearchService searchService;

    @BeforeEach
    void setUp() {
        storageService = mock(StorageService.class);
        searchService = new SearchService(storageService);
    }

    @Test
    void testSearchWhenStorageEmpty() {
        when(storageService.searchable()).thenReturn(new ArrayList<>());

        List<SearchResult> results = searchService.search("pen");

        assertTrue(results.isEmpty(), "Результат должен быть пустым, если объектов нет.");
        verify(storageService).searchable();
    }

    @Test
    void testSearchWhenNoMatches() {
        Searchable item1 = mock(Searchable.class);
        Searchable item2 = mock(Searchable.class);

        when(item1.searchTerm()).thenReturn("pen");
        when(item2.searchTerm()).thenReturn("lamp");

        List<Searchable> data = new ArrayList<>(List.of(item1, item2));

        StorageService storageService = mock(StorageService.class);
        when(storageService.searchable()).thenReturn((ArrayList<Searchable>) data);

        SearchService searchService1 = new SearchService(storageService);

        List<SearchResult> results = searchService.search("apple");

        assertTrue(results.isEmpty(), "Результат должен быть пустым, если совпадений нет.");
    }

    @Test
    void testSearchWhenOneMatch() {
        Searchable item1 = mock(Searchable.class);
        Searchable item2 = mock(Searchable.class);

        when(item1.searchTerm()).thenReturn("pen");
        when(item2.searchTerm()).thenReturn("apple");
        when(item1.getName()).thenReturn("pen");
        when(item2.getName()).thenReturn("apple");
        when(item1.getId()).thenReturn(UUID.randomUUID());
        when(item2.getId()).thenReturn(UUID.randomUUID());

        List<Searchable> data = new ArrayList<>(List.of(item1, item2));

        StorageService storageService = mock(StorageService.class);
        when(storageService.searchable()).thenReturn((ArrayList<Searchable>) data);

        SearchService searchService = new SearchService(storageService);

        List<SearchResult> results = searchService.search("apple");

        assertEquals(1, results.size(), "Один объект долженбыть найден");

        assertEquals(
                "apple",
                results.get(0).getName(), "Название первого результата должно совпадать поисковому запросу."
        );
    }
}
