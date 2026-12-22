package com.varunsambanni.issuetracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TagResponse(Long id, String name) {
}
