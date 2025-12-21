package org.skypro.skyshop.search;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.product.DiscountProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.model.service.SearchService;
import org.skypro.skyshop.model.service.StorageService;

import java.util.*;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SearchServiceTest {

    @Mock
    private StorageService storageService;

    @InjectMocks
    private SearchService searchService;

    @Test
    void search_whenStorageIsEmpty_shouldReturnEmptyList() {
        // Arrange
        Map<UUID, Product> emptyStorage = new HashMap<>();
        when(storageService.getProductStorage()).thenReturn(emptyStorage);

        // Act
        List<SearchResult> result = searchService.search("test");

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(storageService, times(1)).getProductStorage();
    }

    @Test
    void search_whenProductsExistButNoMatch_shouldReturnEmptyList() {
        // Arrange
        Product product1 = createSimpleProduct("Apple", 50);
        Product product2 = createSimpleProduct("Banana", 90);
        Product product3 = createSimpleProduct("Orange", 100);

        Map<UUID, Product> storage = createStorageWithProducts(product1, product2, product3);
        when(storageService.getProductStorage()).thenReturn(storage);

        // Act
        List<SearchResult> result = searchService.search("grape"); // Поиск несуществующего продукта

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(storageService, times(1)).getProductStorage();
    }

    @Test
    void search_whenProductsExistAndHasMatch_shouldReturnMatchingResults() {
        // Arrange
        Product product1 = createSimpleProduct("Apple iPhone", 1000);
        Product product2 = createSimpleProduct("Samsung Galaxy", 800);
        Product product3 = createSimpleProduct("Google Pixel", 700);

        Map<UUID, Product> storage = createStorageWithProducts(product1, product2, product3);
        when(storageService.getProductStorage()).thenReturn(storage);

        // Act
        List<SearchResult> result = searchService.search("Apple");

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());

        SearchResult searchResult = result.get(0);
        assertEquals("Apple iPhone", searchResult.getName());
        assertEquals("PRODUCT", searchResult.getContentType());
        assertEquals(product1.getId(), searchResult.getId());

        verify(storageService, times(1)).getProductStorage();
    }

    @Test
    void search_whenMultipleProductsMatch_shouldReturnAllMatches() {
        // Arrange
        Product product1 = createSimpleProduct("Red Apple", 50);
        Product product2 = createSimpleProduct("Green Apple", 55);
        Product product3 = createSimpleProduct("Banana", 90);

        Map<UUID, Product> storage = createStorageWithProducts(product1, product2, product3);
        when(storageService.getProductStorage()).thenReturn(storage);

        // Act
        List<SearchResult> result = searchService.search("Apple");

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());

        // Проверяем, что все результаты содержат "Apple" в имени
        assertTrue(result.stream().allMatch(r -> r.getName().contains("Apple")));

        // Проверяем структуру каждого результата
        for (SearchResult searchResult : result) {
            assertNotNull(searchResult.getId());
            assertEquals("PRODUCT", searchResult.getContentType());
            assertNotNull(searchResult.getName());
        }

        // Собираем имена для проверки
        Set<String> expectedNames = Set.of("Red Apple", "Green Apple");
        Set<String> actualNames = result.stream()
                .map(SearchResult::getName)
                .collect(Collectors.toSet());

        assertEquals(expectedNames, actualNames);

        verify(storageService, times(1)).getProductStorage();
    }

    @Test
    void search_whenQueryIsCaseSensitive_shouldMatchCorrectly() {
        // Arrange
        Product product1 = createSimpleProduct("APPLE", 50);
        Product product2 = createSimpleProduct("apple", 55);
        Product product3 = createSimpleProduct("Apple", 60);

        Map<UUID, Product> storage = createStorageWithProducts(product1, product2, product3);
        when(storageService.getProductStorage()).thenReturn(storage);

        // Act
        List<SearchResult> result1 = searchService.search("APPLE");
        List<SearchResult> result2 = searchService.search("apple");
        List<SearchResult> result3 = searchService.search("Apple");

        // Assert
        assertEquals(3, result1.size());


        assertEquals(3, result2.size());


        assertEquals(3, result3.size());


        verify(storageService, times(3)).getProductStorage();
    }

    @Test
    void search_whenQueryIsEmpty_shouldReturnAllProducts() {
        // Arrange
        Product product1 = createSimpleProduct("Apple", 50);
        Product product2 = createSimpleProduct("Banana", 90);

        Map<UUID, Product> storage = createStorageWithProducts(product1, product2);
        when(storageService.getProductStorage()).thenReturn(storage);

        // Act
        List<SearchResult> result = searchService.search("");

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size()); // Пустой запрос вернет все продукты

        // Проверяем, что все продукты присутствуют в результатах
        Set<UUID> expectedIds = storage.keySet();
        Set<UUID> actualIds = result.stream()
                .map(SearchResult::getId)
                .collect(Collectors.toSet());

        assertEquals(expectedIds, actualIds);

        verify(storageService, times(1)).getProductStorage();
    }

    @Test
    void search_whenQueryIsNull_shouldReturnEmptyList() {
        // Arrange
        Product product1 = createSimpleProduct("Apple", 50);
        Map<UUID, Product> storage = createStorageWithProducts(product1);


        // Act
        List<SearchResult> result = searchService.search(null);

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty()); // null запрос должен вернуть пустой список


    }

    @Test
    void search_whenProductNameContainsQueryAsSubstring_shouldMatch() {
        // Arrange
        Product product1 = createSimpleProduct("Super Apple Deluxe", 50);
        Product product2 = createSimpleProduct("Apple Pie", 55);
        Product product3 = createSimpleProduct("Pineapple", 60); // Содержит "apple" как подстроку
        Product product4 = createSimpleProduct("Banana", 40);

        Map<UUID, Product> storage = createStorageWithProducts(product1, product2, product3, product4);
        when(storageService.getProductStorage()).thenReturn(storage);

        // Act
        List<SearchResult> result = searchService.search("apple");

        // Assert
        assertNotNull(result);
        assertEquals(3, result.size()); // Все продукты, содержащие "apple" (регистрозависимо)

        Set<String> expectedNames = Set.of("Super Apple Deluxe", "Apple Pie", "Pineapple");
        Set<String> actualNames = result.stream()
                .map(SearchResult::getName)
                .collect(Collectors.toSet());

        assertEquals(expectedNames, actualNames);

        verify(storageService, times(1)).getProductStorage();
    }

    @Test
    void search_shouldWorkWithDifferentProductSubclasses() {
        // Arrange
        Product simpleProduct = createSimpleProduct("Simple Apple", 50);
        Product discountProduct = createDiscountProduct("Discount Apple", 100, 10, 50);
        Product fixPriceProduct = createFixPriceProduct("FixPrice Apple", 150);

        Map<UUID, Product> storage = createStorageWithProducts(simpleProduct, discountProduct, fixPriceProduct);
        when(storageService.getProductStorage()).thenReturn(storage);

        // Act
        List<SearchResult> result = searchService.search("Apple");

        // Assert
        assertNotNull(result);
        assertEquals(3, result.size());

        // Проверяем, что все результаты имеют правильный contentType
        assertTrue(result.stream().allMatch(r -> "PRODUCT".equals(r.getContentType())));

        // Проверяем, что найдены все три типа продуктов
        Set<String> expectedNames = Set.of("Simple Apple", "Discount Apple", "FixPrice Apple");
        Set<String> actualNames = result.stream()
                .map(SearchResult::getName)
                .collect(Collectors.toSet());

        assertEquals(expectedNames, actualNames);

        verify(storageService, times(1)).getProductStorage();
    }

    @Test
    void search_shouldWorkWithArticlesIfNeeded() {
        // Arrange
        // Если SearchService будет искать и в статьях тоже, можно добавить тест
        // Но в текущей реализации ищет только в продуктах

        Product product = createSimpleProduct("Test Product", 50);
        Map<UUID, Product> storage = createStorageWithProducts(product);
        when(storageService.getProductStorage()).thenReturn(storage);

        // Act
        List<SearchResult> result = searchService.search("Test");

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Test Product", result.get(0).getName());

        verify(storageService, times(1)).getProductStorage();
    }

    @Test
    void search_whenPartialMatchAtBeginningOfName_shouldReturnResult() {
        // Arrange
        Product product1 = createSimpleProduct("Apple iPhone", 1000);
        Product product2 = createSimpleProduct("Apple MacBook", 2000);
        Product product3 = createSimpleProduct("Google Pixel", 700);

        Map<UUID, Product> storage = createStorageWithProducts(product1, product2, product3);
        when(storageService.getProductStorage()).thenReturn(storage);

        // Act
        List<SearchResult> result = searchService.search("Apple i");

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Apple iPhone", result.get(0).getName());

        verify(storageService, times(1)).getProductStorage();
    }

    @Test
    void search_whenPartialMatchInMiddleOfName_shouldReturnResult() {
        // Arrange
        Product product1 = createSimpleProduct("Red Delicious Apple", 50);
        Product product2 = createSimpleProduct("Green Granny Smith Apple", 55);
        Product product3 = createSimpleProduct("Yellow Banana", 40);

        Map<UUID, Product> storage = createStorageWithProducts(product1, product2, product3);
        when(storageService.getProductStorage()).thenReturn(storage);

        // Act
        List<SearchResult> result = searchService.search("Delicious");

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Red Delicious Apple", result.get(0).getName());

        verify(storageService, times(1)).getProductStorage();
    }

    // Вспомогательные методы для создания тестовых данных

    private SimpleProduct createSimpleProduct(String name, int price) {
        return new SimpleProduct(UUID.randomUUID(), name, price);
    }

    private DiscountProduct createDiscountProduct(String name, int basePrice, int discount, double price) {
        return new DiscountProduct(UUID.randomUUID(), name, basePrice, discount, price);
    }

    private FixPriceProduct createFixPriceProduct(String name, double price) {
        return new FixPriceProduct(UUID.randomUUID(), name, price);
    }

    private Map<UUID, Product> createStorageWithProducts(Product... products) {
        Map<UUID, Product> storage = new HashMap<>();
        for (Product product : products) {
            storage.put(product.getId(), product);
        }
        return storage;
    }
}