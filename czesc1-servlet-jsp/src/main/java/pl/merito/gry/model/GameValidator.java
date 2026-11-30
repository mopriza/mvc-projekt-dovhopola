package pl.merito.gry.model;

import java.time.Year;
import java.util.HashMap;
import java.util.Map;

public final class GameValidator {

    private GameValidator() { }

    public static Map<String, String> validate(String title, String studioId, String year) {
        Map<String, String> errors = new HashMap<>();
        if (title == null || title.isBlank()) {
            errors.put("title", "Tytuł gry jest wymagany.");
        }
        if (studioId == null || studioId.isBlank()) {
            errors.put("studioId", "Wybierz studio / producenta.");
        }
        try {
            int y = Integer.parseInt(year);
            int now = Year.now().getValue();
            if (y < 1958 || y > now) {
                errors.put("year", "Nieprawidłowy rok wydania (1958-" + now + ").");
            }
        } catch (NumberFormatException e) {
            errors.put("year", "Rok wydania musi być liczbą.");
        }
        return errors;
    }
}