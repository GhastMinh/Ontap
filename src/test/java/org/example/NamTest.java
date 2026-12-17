package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NamTest {
    private Nam n;
    @BeforeEach
    void setUp(){
        n = new Nam();
    }
    @Test
    public void Nam1(){
        assertTrue(n.Year(2024));
    }
    @Test
    public void Nam2(){
        assertTrue(n.Year(4024));
    }
    @Test
    public void Nam3(){
        assertFalse(n.Year(1023));
    }
    @Test
    public void Nam4(){
        assertFalse(n.Year(2023));
    }
    @Test
    public void Nam5(){
        assertThrows(IllegalArgumentException.class,()->n.Year(10000));
    }
}