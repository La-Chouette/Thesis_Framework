package de.thd.thesis;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;


class FirstTest {

    @BeforeEach 
    void setUp() {
        // Set up code here
        System.out.println("Before each test");
    }

    @BeforeAll ()
    static void setUpAll() {
        // Set up code here
        System.out.println("Before all tests");
    }

    @Test
    void Add() {
        var x = 1;
        var y = 2;
        var z = x + y;
        assertEquals(3, z);
    }

    @Test
    void Add2() {
        var x = 1;
        var y = 2;
        var z = x + y;
        assertEquals(3, z);
    }

    
    @Test
    void Sub() {
        var x = 5;
        var y = 2;
        var z = x - y;
        assertEquals(3, z);
    }
}