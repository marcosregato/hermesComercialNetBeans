package com.br.hermescomercialnetbeans.utils;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CacheManagerTest {

    private CacheManager cacheManager;

    @BeforeEach
    void setUp() {
        cacheManager = CacheManager.getInstance();
        cacheManager.clear();
    }

    @AfterEach
    void tearDown() {
        cacheManager.clear();
    }

    @Test
    @DisplayName("Deve armazenar e recuperar valor do cache")
    void testPutAndGet() {
        cacheManager.put("key1", "value1");

        Object result = cacheManager.get("key1");

        assertNotNull(result);
        assertEquals("value1", result);
        assertTrue(cacheManager.containsKey("key1"));
        assertEquals(1, cacheManager.size());
    }

    @Test
    @DisplayName("Deve retornar null quando o item expirou")
    void testGetExpiredItem() throws InterruptedException {
        cacheManager.put("key2", "value2", 50);
        Thread.sleep(100);

        Object result = cacheManager.get("key2");

        assertNull(result);
        assertFalse(cacheManager.containsKey("key2"));
        assertEquals(0, cacheManager.size());
    }

    @Test
    @DisplayName("Deve remover um item do cache")
    void testRemove() {
        cacheManager.put("key3", "value3");

        cacheManager.remove("key3");

        assertNull(cacheManager.get("key3"));
        assertFalse(cacheManager.containsKey("key3"));
        assertEquals(0, cacheManager.size());
    }

    @Test
    @DisplayName("Deve limpar todo o cache")
    void testClear() {
        cacheManager.put("key4", "value4");
        cacheManager.put("key5", "value5");

        cacheManager.clear();

        assertEquals(0, cacheManager.size());
        assertNull(cacheManager.get("key4"));
        assertNull(cacheManager.get("key5"));
    }

    @Test
    @DisplayName("Deve não conter chave inexistente")
    void testContainsMissingKey() {
        assertFalse(cacheManager.containsKey("missing"));
    }
}
