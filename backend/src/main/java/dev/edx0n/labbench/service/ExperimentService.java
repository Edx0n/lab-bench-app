package dev.edx0n.labbench.service;
import dev.edx0n.labbench.model.Experiment;
import dev.edx0n.labbench.store.ExperimentStore;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ExperimentService {
  private final ExperimentStore store;
  public ExperimentService(ExperimentStore store) { this.store = store; }
  public Collection<Experiment> getAll() { return store.findAll(); }
  public Optional<Experiment> get(String id) { return store.findById(id); }
  public Experiment create(String title, String hypothesis, int duration) {
    Experiment e = new Experiment(UUID.randomUUID().toString(), title, hypothesis, duration, new ArrayList<>(), "Active");
    store.save(e);
    return e;
  }
  public void delete(String id) { store.delete(id); }
}