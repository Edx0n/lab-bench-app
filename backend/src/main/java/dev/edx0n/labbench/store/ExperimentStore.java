package dev.edx0n.labbench.store;
import dev.edx0n.labbench.model.Experiment;
import org.springframework.stereotype.Component;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class ExperimentStore {
  private final Map<String, Experiment> store = new ConcurrentHashMap<>();
  public ExperimentStore() {
    store.put("1", new Experiment("1", "Coffee Focus", "Caffeine improves coding speed", 7, new ArrayList<>(), "Pending"));
  }
  public Collection<Experiment> findAll() { return store.values(); }
  public Optional<Experiment> findById(String id) { return Optional.ofNullable(store.get(id)); }
  public void save(Experiment e) { store.put(e.id(), e); }
  public void delete(String id) { store.remove(id); }
}