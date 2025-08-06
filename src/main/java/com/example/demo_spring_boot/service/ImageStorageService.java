package com.example.demo_spring_boot.service;

import com.example.demo_spring_boot.model.ImageFile;
import com.example.demo_spring_boot.repository.ImageFileRepository;
import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ImageStorageService {

  private final ImageFileRepository repository;

  @Value("${upload.file-dir}")
  private String uploadDir;

  public ImageStorageService(ImageFileRepository repository) {
    this.repository = repository;
  }

  public ImageFile saveImage(MultipartFile file) throws IOException {
    Path path = Paths.get(uploadDir);
    if (!Files.exists(path)) Files.createDirectories(path);

    String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
    Path filePath = path.resolve(fileName);
    Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

    ImageFile imageFile = new ImageFile();
    imageFile.setFileName(fileName);
    imageFile.setFilePath(filePath.toString());
    imageFile.setContentType(file.getContentType());

    return repository.save(imageFile);
  }

  public byte[] loadImage(Long id) throws IOException {
    ImageFile file = repository.findById(id).orElseThrow();
    return Files.readAllBytes(Paths.get(file.getFilePath()));
  }

  public void deleteImage(Long id) throws IOException {
    ImageFile file = repository.findById(id).orElseThrow();
    Files.deleteIfExists(Paths.get(file.getFilePath()));
    repository.deleteById(id);
  }

  public List<ImageFile> getAllImages() {
    return repository.findAll();
  }
}
