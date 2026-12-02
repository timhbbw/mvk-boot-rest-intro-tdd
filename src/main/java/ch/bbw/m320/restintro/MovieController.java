package ch.bbw.m320.restintro;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RequestMapping("/api")
@RestController
public class MovieController {

    private final List<MovieDto> movies = new ArrayList<>(List.of(
            new MovieDto(0, "Avengers", 2012)
    ));

    @GetMapping(value = "ping", produces = "text/plain")
    public String ping(){
        return "pong";
    }

    @GetMapping("/movies")
    public List<MovieDto> getAllMovies() { return movies;}

    @GetMapping("/movies/{id}")
    public MovieDto getMovieById(@PathVariable int id) {
        return movies.get(id);
    }

    @PostMapping("/movies")
    public MovieDto createMovie(@RequestBody MovieDto movie){
        var newMovie = new MovieDto(movies.size(), movie.title(), movie.year());
        movies.add(newMovie);
        return newMovie;
    }


}
