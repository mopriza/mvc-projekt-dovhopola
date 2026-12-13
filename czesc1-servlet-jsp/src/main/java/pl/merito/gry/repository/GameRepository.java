package pl.merito.gry.repository;

import pl.merito.gry.model.Game;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class GameRepository {

    private final Map<Long, Game> games = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public List<Game> findAll() {
        return games.values().stream()
                .sorted(Comparator.comparing(Game::getId))
                .toList();
    }

    public Optional<Game> findById(Long id) {
        return Optional.ofNullable(games.get(id));
    }

    public Game save(Game game) {
        if (game.getId() == null) {
            game.setId(nextId.getAndIncrement());
        }
        games.put(game.getId(), game);
        return game;
    }

    public void deleteById(Long id) {
        games.remove(id);
    }

    public List<Game> search(String query) {
        String q = query.toLowerCase();
        return findAll().stream()
                .filter(g -> g.getTitle().toLowerCase().contains(q)
                        || g.getStudio().getName().toLowerCase().contains(q))
                .toList();
    }
}