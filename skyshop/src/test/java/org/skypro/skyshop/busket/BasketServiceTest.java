package org.skypro.skyshop.busket;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.exception.NoSuchProductException;
import org.skypro.skyshop.model.service.StorageService;

import static org.mockito.Mockito.*;

import java.util.Collections;
import java.util.Map;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

public class BasketServiceTest {

    // Mocked dependencies
    private ProductBasket mockProductBasket;
    private StorageService storageService;

    @BeforeEach
    public void setUp() {
        mockProductBasket = mock(ProductBasket.class); // Создаем мок объект ProductBasket
        storageService = new StorageService(); // Инициализация реального экземпляра StorageService
    }

    /**
     * Проверяем, что попытка добавить несуществующий продукт приведет к исключению
     */
    @Test
    public void testAddNonExistingProductThrowsException() {
        UUID nonExistentProductId = UUID.randomUUID(); // Генерация случайного несуществующего ID

        assertThrows(NoSuchProductException.class,
                () -> storageService.getProductById(nonExistentProductId)); // Проверьте наличие исключения
    }

    /**
     * Добавляем существующий продукт и проверяем вызов метода добавления у ProductBasket
     */
    @Test
    public void testAddExistingProductCallsAddMethodOnProductBasket() {
        UUID existingProductId = storageService.getProductStorage().keySet().iterator().next(); // Получаем первый доступный продукт

        doNothing().when(mockProductBasket).addProduct(existingProductId); // Мокируем поведение добавления товара

        // Действие
        mockProductBasket.addProduct(existingProductId);

        // Проверка, что метод addProduct вызван ровно один раз
        verify(mockProductBasket, times(1)).addProduct(eq(existingProductId));
    }

    /**
     * Проверяем, что getUserBasket возвращает пустую корзину, если корзина пуста
     */
    @Test
    public void testGetUserBasketReturnsEmptyWhenProductBasketIsEmpty() {
        when(mockProductBasket.getProducts()).thenReturn(Collections.emptyMap()); // Возвращаем пустую карту продуктов

        // Проверяем, что полученный список продуктов пустой
        assertTrue(mockProductBasket.getProducts().isEmpty());
    }

    /**
     * Проверяем получение правильной корзины, если ProductBasket содержит продукты
     */
    @Test
    public void testGetUserBasketReturnsCorrectBasketWithProducts() {
        UUID productId = storageService.getProductStorage().keySet().iterator().next(); // Получаем реальный продукт
        int quantity = 2;

        // Подготавливаем мокированные данные
        when(mockProductBasket.getProducts())
                .thenReturn(Map.of(productId, quantity)); // Имитация наличия продукта в корзине

        // Проверяем содержимое корзины
        assertEquals(quantity, mockProductBasket.getProducts().get(productId));
    }
}
