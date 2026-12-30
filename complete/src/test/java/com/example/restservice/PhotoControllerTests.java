package com.example.restservice;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.client.RestTestClient;

@SpringBootTest
@AutoConfigureRestTestClient
public class PhotoControllerTests {

    @Autowired
    private RestTestClient client;

    @Test
    void secondPhotoReturnsItsOwnFilename() {
        client.get().uri("/photos/23")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.filename").isEqualTo("IMG_0043.jpg");
    }
    @Test
    void listPhotosReturnsSamplePhoto() {
        client.get().uri("/photos")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$").isArray()
                .jsonPath("$[0].id").isEqualTo(17)
                .jsonPath("$[1].id").isEqualTo(23);
    }
    @Test
    void existingPhotoReturnsMetadata() {
        client.get().uri("/photos/17")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.id").isEqualTo(17)
                .jsonPath("$.filename").isEqualTo("IMG_0042.jpg")
                .jsonPath("$.year").isEqualTo(2024);
    }

    @Test
    void missingPhotoReturnsNotFound() {
        client.get().uri("/photos/18")
                .exchange()
                .expectStatus().isNotFound();
    }
}
