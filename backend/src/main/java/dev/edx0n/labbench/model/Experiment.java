package dev.edx0n.labbench.model;
import java.util.List;
public record Experiment(String id, String title, String hypothesis, int durationDays, List<String> observations, String verdict) {}