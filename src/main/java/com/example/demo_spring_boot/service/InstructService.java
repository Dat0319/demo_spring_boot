package com.example.demo_spring_boot.service;

import com.example.demo_spring_boot.model.Instruct;
import com.example.demo_spring_boot.repository.InstructRepository;
import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class InstructService {

  private final InstructRepository repository;

  @Value("${upload.file-dir}")
  private String uploadDir;

  public InstructService(InstructRepository repository) {
    this.repository = repository;
  }

  public Instruct createInstruct(
      String title, String description, MultipartFile file, MultipartFile video)
      throws IOException {

    String filePath = saveFile(file);
    String videoPath = saveFile(video);

    Instruct instruct = new Instruct();
    instruct.setTitle(title);
    instruct.setDescription(description);
    instruct.setFilePath(filePath);
    instruct.setVideoPath(videoPath);

    return repository.save(instruct);
  }

  public List<Instruct> getAllInstructs() {
    return repository.findAll();
  }

  public Instruct getInstructById(Long id) {
    return repository.findById(id).orElseThrow();
  }

  public void deleteInstruct(Long id) throws IOException {
    Instruct instruct = getInstructById(id);
    Files.deleteIfExists(Paths.get(instruct.getFilePath()));
    Files.deleteIfExists(Paths.get(instruct.getVideoPath()));
    repository.deleteById(id);
  }

  public List<Instruct> searchByTitle(String title) {
    return repository.findByTitleContainingIgnoreCase(title);
  }

  private String saveFile(MultipartFile file) throws IOException {
    if (file == null || file.isEmpty()) return null;

    Path path = Paths.get(uploadDir);
    if (!Files.exists(path)) Files.createDirectories(path);

    String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
    Path filePath = path.resolve(fileName);
    Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

    return filePath.toString();
  }
}
