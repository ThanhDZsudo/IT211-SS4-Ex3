package com.example.it211_ss4_ex3.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {

    // Mock data dữ liệu phim
    private List<Movie> movies = new ArrayList<>(List.of(
            new Movie("M001", "Inception", "Sci-Fi", 8.8),
            new Movie("M002", "Parasite", "Drama", 8.6),
            new Movie("M003", "Interstellar", "Sci-Fi", 8.6)
    ));

    static class Movie {
        private String movieId; private String title; private String genre; private double rating;
        public Movie() {}
        public Movie(String movieId, String title, String genre, double rating) {
            this.movieId = movieId; this.title = title; this.genre = genre; this.rating = rating;
        }
        public String getMovieId() { return movieId; }
        public String getTitle() { return title; }
        public String getGenre() { return genre; }
        public double getRating() { return rating; }
    }

    // TÌNH HUỐNG B - Lọc theo thể loại (Dùng @RequestParam)
    // URL: GET /api/v1/movies?genre=Sci-Fi (hoặc GET /api/v1/movies để lấy tất cả)
    @GetMapping
    public ResponseEntity<List<Movie>> getMovies(@RequestParam(required = false) String genre) {
        if (genre != null && !genre.isEmpty()) {
            List<Movie> filteredMovies = movies.stream()
                    .filter(m -> m.getGenre().equalsIgnoreCase(genre))
                    .collect(Collectors.toList());
            return new ResponseEntity<>(filteredMovies, HttpStatus.OK);
        }
        // Nếu không truyền param genre, trả về toàn bộ danh sách
        return new ResponseEntity<>(movies, HttpStatus.OK);
    }

    // TÌNH HUỐNG A - Xem chi tiết 1 bộ phim theo ID (Dùng @PathVariable)
    // URL: GET /api/v1/movies/M001
    @GetMapping("/{id}")
    public ResponseEntity<Movie> getMovieById(@PathVariable("id") String movieId) {
        return movies.stream()
                .filter(m -> m.getMovieId().equals(movieId))
                .findFirst()
                .map(m -> new ResponseEntity<>(m, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND)); // Trả về 404 nếu không tìm thấy
    }
}