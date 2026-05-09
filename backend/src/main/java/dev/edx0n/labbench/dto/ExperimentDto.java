package dev.edx0n.labbench.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
public record ExperimentDto(@NotBlank String title, @NotBlank String hypothesis, @Positive int durationDays) {}