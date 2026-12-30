package com.example.restservice;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import java.util.list;

@RestController
public class PhotoController {

    private final Photo samplePhoto = new Photo(17L, "IMG_0042.jpg", 2024);

    @GetMapping("/photos")
    public List<Photo> listPhotos() {
        return List.of(samplePhoto);
    }
    @GetMapping("/photos/{id}")
    public Photo getPhoto(@PathVariable("id") long id) {
        if (id == samplePhoto.id()) {
            return samplePhoto;
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }
}
