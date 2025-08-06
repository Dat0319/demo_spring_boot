package com.example.demo_spring_boot.controller;

import com.example.demo_spring_boot.model.Instruct;
import com.example.demo_spring_boot.service.InstructService;
import java.io.IOException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/instructs")
public class InstructController {

  @Autowired private InstructService service;

  //  @Autowired private final InstructService service;

  public InstructController(InstructService instructService) {
    this.service = instructService;
  }

  @PostMapping
  public Instruct create(
      @RequestParam String title,
      @RequestParam String description,
      @RequestParam(required = false) MultipartFile file,
      @RequestParam(required = false) MultipartFile video)
      throws IOException {
    return service.createInstruct(title, description, file, video);
  }

  @GetMapping
  public List<Instruct> list() {
    return service.getAllInstructs();
  }

  @GetMapping("/{id}")
  public Instruct get(@PathVariable Long id) {
    return service.getInstructById(id);
  }

  @DeleteMapping("/{id}")
  public void delete(@PathVariable Long id) throws IOException {
    service.deleteInstruct(id);
  }

  @GetMapping("/search")
  public List<Instruct> search(@RequestParam String title) {
    return service.searchByTitle(title);
  }
}
