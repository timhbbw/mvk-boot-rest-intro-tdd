package ch.bbw.m320.restintro;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
        if(movies.size() <= id || id < 0)
        {
            throw new MovieNotFound();
        }else
        {
            return movies.get(id);
        }
    }

    @PostMapping("/movies")
    public MovieDto createMovie(@RequestBody MovieDto movie){
        var newMovie = new MovieDto(movies.size(), movie.title(), movie.year());
        movies.add(newMovie);
        return newMovie;
    }

    @PatchMapping("/fuu")
    public ResponseEntity<String> customFuu(){
        HttpHeaders responseheaders = new HttpHeaders();
        responseheaders.set("X-Men", "Wolverine");
        return new ResponseEntity<>("bar", responseheaders, 212);
    }

    @DeleteMapping("/movies/{id}")
    public ResponseEntity<Void> deleteMovieById(@PathVariable int id) {
        if(movies.size() <= id || id < 0) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        movies.removeIf(movie -> movie.id().equals(id));
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
