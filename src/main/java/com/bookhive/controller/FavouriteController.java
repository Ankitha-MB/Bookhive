package com.bookhive.controller;

import com.bookhive.model.Favourite;
import com.bookhive.repository.FavouriteRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:8015")
@RestController
@RequestMapping("/api/favourites")
public class FavouriteController {

    private final FavouriteRepository favouriteRepository;

    public FavouriteController(FavouriteRepository favouriteRepository) {
        this.favouriteRepository = favouriteRepository;
    }

    // ✅ Get all favourites
    @GetMapping
    public List<Favourite> getAllFavourites() {
        return favouriteRepository.findAll();
    }

    // ✅ Add book to favourites
    @PostMapping
    public Favourite addFavourite(@RequestBody Favourite favourite) {
        return favouriteRepository.save(favourite);
    }

    // ✅ Delete from favourites
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteFavourite(@PathVariable Long id) {
        favouriteRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("deleted", id));
    }
}
