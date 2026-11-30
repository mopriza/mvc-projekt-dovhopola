package pl.merito.gry.listener;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import pl.merito.gry.model.Game;
import pl.merito.gry.model.Studio;
import pl.merito.gry.repository.GameRepository;
import pl.merito.gry.repository.StudioRepository;

@WebListener
public class AppInitializer implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent event) {
        StudioRepository studios = new StudioRepository();
        GameRepository games = new GameRepository();

        Studio cdpr = studios.save(new Studio("CD Projekt Red"));
        Studio rockstar = studios.save(new Studio("Rockstar Games"));
        Studio valve = studios.save(new Studio("Valve"));

        games.save(new Game("Wiedźmin 3: Dziki Gon", cdpr, 2015));
        games.save(new Game("Cyberpunk 2077", cdpr, 2020));
        games.save(new Game("Red Dead Redemption 2", rockstar, 2018));
        games.save(new Game("Half-Life 2", valve, 2004));

        ServletContext ctx = event.getServletContext();
        ctx.setAttribute("studioRepository", studios);
        ctx.setAttribute("gameRepository", games);
    }
}