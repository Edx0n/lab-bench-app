package dev.edx0n.labbench.controller;
import dev.edx0n.labbench.dto.ExperimentDto;
import dev.edx0n.labbench.model.Experiment;
import dev.edx0n.labbench.service.ExperimentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.Collection;

@RestController
@RequestMapping("/api/experiments")
public class ExperimentController {
  private final ExperimentService service;
  public ExperimentController(ExperimentService service) { this.service = service; }
  @GetMapping
  public Collection<Experiment> list() { return service.getAll(); }
  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Experiment create(@Valid @RequestBody ExperimentDto dto) {
    return service.create(dto.title(), dto.hypothesis(), dto.durationDays());
  }
  @GetMapping("/{id}")
  public Experiment get(@PathVariable String id) {
    return service.get(id).orElseThrow();
  }
  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable String id) { service.delete(id); }
}