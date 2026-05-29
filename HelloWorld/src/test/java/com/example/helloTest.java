package com.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class helloTest {

    @Test
    @DisplayName("测试 getMessage 返回正确的消息内容")
    void testGetMessage() {
        String result = hello.getMessage();
        assertEquals("Hello, World!123", result);
    }

    @Test
    @DisplayName("测试 getMessage 返回非空值")
    void testGetMessageNotNull() {
        String result = hello.getMessage();
        assertNotNull(result);
    }

    @Test
    @DisplayName("测试 getMessage 返回非空字符串")
    void testGetMessageNotEmpty() {
        String result = hello.getMessage();
        assertFalse(result.isEmpty());
    }
}