package com.example.demo.service;

import com.example.demo.entity.Gallery;
import com.example.demo.repository.GalleryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GalleryService {

    @Autowired
    private GalleryRepository galleryRepository;

    // Add photo
    public Gallery addPhoto(Gallery gallery) {
        return galleryRepository.save(gallery);
    }

    // Get all photos
    public List<Gallery> getAllPhotos() {
        return galleryRepository.findAll();
    }

    // Get photo by ID
    public Gallery getPhotoById(Long id) {
        Optional<Gallery> optional = galleryRepository.findById(id);
        return optional.orElse(null); // controller handles null
    }

    // Update photo metadata (name/type only, not data)
    public Gallery updatePhoto(Long id, Gallery gallery) {
        Optional<Gallery> optional = galleryRepository.findById(id);
        if (optional.isPresent()) {
            Gallery existing = optional.get();
            existing.setName(gallery.getName());
            existing.setType(gallery.getType());
            // We don’t update data here; separate endpoint needed for actual file change
            return galleryRepository.save(existing);
        }
        return null; // controller will return 404
    }

    // Delete photo
    public boolean deletePhoto(Long id) {
        Optional<Gallery> optional = galleryRepository.findById(id);
        if (optional.isPresent()) {
            galleryRepository.deleteById(id);
            return true;
        }
        return false;
    }
}