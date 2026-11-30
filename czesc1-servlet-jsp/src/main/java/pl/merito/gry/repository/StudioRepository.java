package pl.merito.gry.repository;

import pl.merito.gry.model.Studio;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class StudioRepository {

    private final Map<Long, Studio> studios = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public List<Studio> findAll() {
        return studios.values().stream()
                .sorted(Comparator.comparing(Studio::getName))
                .toList();
    }

    public Optional<Studio> findById(Long id) {
        return Optional.ofNullable(studios.get(id));
    }

    public Studio save(Studio studio) {
        if (studio.getId() == null) {
            studio.setId(nextId.getAndIncrement());
        }
        studios.put(studio.getId(), studio);
        return studio;
    }
}