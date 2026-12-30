package com.varunsambanni.issuetracker.controller;


import com.varunsambanni.issuetracker.dto.ProjectResponse;
import com.varunsambanni.issuetracker.service.ProjectService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProjectController.class)
public class ProjectControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProjectService projectService;

    @Test
    void shouldReturnProject() throws Exception{
        ProjectResponse response = new ProjectResponse(
                1L,
                "Issue Tracker",
                "Learn Spring Boot",
                Instant.parse("2026-12-30T10:00:00Z"),
                Instant.parse("2026-12-30T10:00:00Z")
        );

        when(projectService.getProjectById(1L))
                .thenReturn(response) ;

        mockMvc.perform(get("/api/projects/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(
                        jsonPath("$.name")
                                .value("Issue Tracker")
                )
                .andExpect(
                        jsonPath("$.description")
                                .value("Learn Spring Boot")
                );
    }

    @Test
    void shouldRejectBlankProjectName() throws Exception {
        mockMvc.perform(
                post("/api/projects")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "",
                                  "description": "Invalid project"
                                }
                                """)
        )
                .andExpect(status().isBadRequest())
                .andExpect(
                        jsonPath("$.errors.name")
                                .value("Project name is required")
                );
    }
}

