package pl.merito.gry.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pl.merito.gry.model.Game;
import pl.merito.gry.model.GameValidator;
import pl.merito.gry.repository.GameRepository;
import pl.merito.gry.repository.StudioRepository;

import java.io.IOException;
import java.util.Map;
import java.util.Optional;

@WebServlet(urlPatterns = {"/games", "/games/details", "/games/add", "/games/edit", "/games/delete"})
public class GameController extends HttpServlet {

    private GameRepository games;
    private StudioRepository studios;

    @Override
    public void init() {
        var ctx = getServletContext();
        var names = ctx.getAttributeNames();
        while (names.hasMoreElements()) {
            Object attr = ctx.getAttribute(names.nextElement());
            if (attr instanceof GameRepository gr) games = gr;
            if (attr instanceof StudioRepository sr) studios = sr;
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        switch (req.getServletPath()) {
            case "/games" -> list(req, resp);
            case "/games/details" -> details(req, resp);
            case "/games/add" -> showForm(req, resp, null);
            case "/games/edit" -> editForm(req, resp);
            default -> resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        switch (req.getServletPath()) {
            case "/games/add", "/games/edit" -> save(req, resp);
            case "/games/delete" -> delete(req, resp);
            default -> resp.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
        }
    }

    private void list(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String q = req.getParameter("q");
        req.setAttribute("games", (q == null || q.isBlank()) ? games.findAll() : games.search(q.trim()));
        forward("games/list", req, resp);
    }

    private void details(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Optional<Game> game = parseId(req.getParameter("id")).flatMap(games::findById);
        if (game.isEmpty()) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Nie znaleziono gry");
            return;
        }
        req.setAttribute("game", game.get());
        forward("games/details", req, resp);
    }

    private void editForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Optional<Game> game = parseId(req.getParameter("id")).flatMap(games::findById);
        if (game.isEmpty()) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Nie znaleziono gry");
            return;
        }
        showForm(req, resp, game.get());
    }

    private void showForm(HttpServletRequest req, HttpServletResponse resp, Game game)
            throws ServletException, IOException {
        req.setAttribute("game", game);
        req.setAttribute("studios", studios.findAll());
        forward("games/form", req, resp);
    }

    private void save(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Optional<Long> id = parseId(req.getParameter("id"));
        Map<String, String> errors = GameValidator.validate(
                req.getParameter("title"), req.getParameter("studioId"), req.getParameter("year"));
        if (!errors.isEmpty()) {
            req.setAttribute("errors", errors);
            showForm(req, resp, id.flatMap(games::findById).orElse(null));
            return;
        }
        Game game = id.flatMap(games::findById).orElseGet(Game::new);
        game.setTitle(req.getParameter("title").trim());
        game.setStudio(studios.findById(Long.valueOf(req.getParameter("studioId"))).orElseThrow());
        game.setYear(Integer.parseInt(req.getParameter("year")));
        game.setAvailable(req.getParameter("available") != null);
        games.save(game);
        resp.sendRedirect(req.getContextPath() + "/games");
    }

    private void delete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        parseId(req.getParameter("id")).ifPresent(games::deleteById);
        resp.sendRedirect(req.getContextPath() + "/games");
    }

    private Optional<Long> parseId(String raw) {
        try {
            return Optional.of(Long.parseLong(raw));
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    private void forward(String view, HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/" + view + ".jsp").forward(req, resp);
    }
}