package com.example.demo_spring_boot.controller;

import com.example.demo_spring_boot.model.ImageFile;
import com.example.demo_spring_boot.service.ImageStorageService;
import java.io.IOException;
import java.util.List;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/images")
public class ImageController {

    private final ImageStorageService storageService;

    public ImageController(ImageStorageService storageService) {
        this.storageService = storageService;
    }

    @PostMapping("/upload")
    public ImageFile uploadImage(@RequestParam("file") MultipartFile file) throws IOException {
        return storageService.saveImage(file);
    }

    @GetMapping("/{id}")
    public ResponseEntity<byte[]> getImage(@PathVariable Long id) throws IOException {
        byte[] imageData = storageService.loadImage(id);
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(imageData);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteImage(@PathVariable Long id) throws IOException {
        storageService.deleteImage(id);
        return ResponseEntity.ok("Deleted successfully");
    }

    @GetMapping
    public List<ImageFile> listImages() {
        return storageService.getAllImages();
    }
}

