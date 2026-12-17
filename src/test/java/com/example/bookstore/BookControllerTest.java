package com.example.bookstore;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getBookById() throws Exception {
        mockMvc.perform(get("/api/books").param("id", "3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Effective Java"));
    }

    @Test
    void getBookByNameIgnoresCase() throws Exception {
        mockMvc.perform(get("/api/books").param("name", "clean code"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].author.name").value("Robert C. Martin"));
    }

    @Test
    void unknownBookReturns404() throws Exception {
        mockMvc.perform(get("/api/books").param("id", "999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void topAuthorsOrderedBySales() throws Exception {
        // Martin: 2000, Bloch: 1500, Fowler: 1200
        mockMvc.perform(get("/api/authors/top").param("k", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Robert C. Martin"))
                .andExpect(jsonPath("$[0].totalSold").doesNotExist())
                .andExpect(jsonPath("$[1].name").value("Joshua Bloch"));
    }
}
