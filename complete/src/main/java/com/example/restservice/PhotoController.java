package com.example.restservice;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
public class PhotoController {

    private final List<Photo> photos = List.of(
        new Photo(17L, "IMG_0042.jpg", 2024),
        new Photo(23L, "IMG_0043.jpg", 2024)
    );

    @GetMapping("/photos")
    public List<Photo> listPhotos() {
        return photos;
    }

    @GetMapping("/photos/{id}")
    public Photo getPhoto(@PathVariable("id") long id) {
        for (Photo photo : photos) {
            if (photo.id() == id) {
                return photo;
            }
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }
}
