package service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ImenikTest {

    @Test
    void getName() {
        Imenik imenik = new Imenik("Dusan");
        assertEquals("Dusan", imenik.getName());
    }

    @Test
    void setName() {
        Imenik imenik = new Imenik("Dusan");
        imenik.name = "Marko";
        assertEquals("Marko", imenik.getName());
    }

    @Test
    void searchByName() {
        Imenik imenik = new Imenik("Test");
        assertDoesNotThrow(() -> imenik.searchByName("Dusan"));

    }
}