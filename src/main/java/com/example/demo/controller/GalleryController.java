package com.example.demo.controller;

import com.example.demo.entity.Gallery;
import com.example.demo.service.GalleryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/gallery")
@CrossOrigin(origins = "*")
public class GalleryController {

    @Autowired
    private GalleryService galleryService;

    // Upload actual image/file (Admin)
    @PostMapping("/upload")
    public ResponseEntity<String> uploadPhoto(@RequestParam("file") MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            return ResponseEntity.badRequest().body("File is empty or missing");
        }

        Gallery gallery = new Gallery();
        gallery.setName(file.getOriginalFilename());
        gallery.setType(file.getContentType());
        gallery.setData(file.getBytes());

        galleryService.addPhoto(gallery);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("File uploaded successfully → " + file.getOriginalFilename());
    }

    // Update image/file for an existing gallery entry (Admin)
    @PutMapping("/updateFile/{id}")
    public ResponseEntity<String> updateFile(@PathVariable Long id,
                                             @RequestParam("file") MultipartFile file) throws IOException {
        Gallery gallery = galleryService.getPhotoById(id);
        if (gallery == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Photo not found for update");
        }
        if (file == null || file.isEmpty()) {
            return ResponseEntity.badRequest().body("File is empty or missing");
        }

        gallery.setName(file.getOriginalFilename());
        gallery.setType(file.getContentType());
        gallery.setData(file.getBytes());

        galleryService.addPhoto(gallery); // Save updated file
        return ResponseEntity.ok("File updated successfully → " + file.getOriginalFilename());
    }

    // View all photos
    @GetMapping("/all")
    public ResponseEntity<List<Gallery>> getPhotos() {
        List<Gallery> photos = galleryService.getAllPhotos();
        if (photos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(photos);
    }

    // Get single image by ID (flexible type)
    @GetMapping("/image/{id}")
    public ResponseEntity<byte[]> getImage(@PathVariable Long id) {
        Gallery gallery = galleryService.getPhotoById(id);
        if (gallery == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Photo not found");
        }
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(gallery.getType()))
                .body(gallery.getData());
    }

    // Update photo metadata (Admin)
    @PutMapping("/update/{id}")
    public ResponseEntity<Gallery> updatePhoto(@PathVariable Long id, @RequestBody Gallery gallery) {
        Gallery updatedGallery = galleryService.updatePhoto(id, gallery);
        if (updatedGallery == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Photo not found for update");
        }
        return ResponseEntity.ok(updatedGallery);
    }

    // Delete photo (Admin)
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deletePhoto(@PathVariable Long id) {
        boolean deleted = galleryService.deletePhoto(id);
        if (!deleted) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Photo not found for deletion");
        }
        return ResponseEntity.ok("Photo deleted successfully");
    }
}