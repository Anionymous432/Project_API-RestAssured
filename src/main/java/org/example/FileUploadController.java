package org.example;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

@RestController
public class FileUploadController {


    private static final String UPLOAD_DIR = "C:\\Upload";

    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("No file uploaded");
        }
        try {
            Path path = Path.of(UPLOAD_DIR, file.getOriginalFilename());
            Files.createDirectories(path.getParent());
            Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
            return ResponseEntity.ok("File uploaded: " + path);
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Error saving file: " + e.getMessage());
        }
    }

    @PostMapping("/uploadMultiple")
    public ResponseEntity<String> uploadMultipleFiles(@RequestParam("files") MultipartFile[] files) {
        if (files.length == 0) {
            return ResponseEntity.badRequest().body("No files uploaded");
        }
        StringBuilder uploaded = new StringBuilder("Uploaded files:\n");
        for (MultipartFile file : files) {
            try {
                Path path = Path.of(UPLOAD_DIR, file.getOriginalFilename());
                Files.createDirectories(path.getParent());
                Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
                uploaded.append(path).append("\n");
            } catch (IOException e) {
                uploaded.append("Error saving ").append(file.getOriginalFilename()).append(": ").append(e.getMessage()).append("\n");
            }
        }
        return ResponseEntity.ok(uploaded.toString());
    }

    @GetMapping("/download/{filename}")
    public ResponseEntity<byte[]> downloadFile(@PathVariable String filename) {
        try {
            Path path = Path.of(UPLOAD_DIR, filename);
            if (!Files.exists(path)) {
                return ResponseEntity.notFound().build();
            }

            byte[] fileBytes = Files.readAllBytes(path);

            return ResponseEntity.ok()
                    .header("Content-Disposition", "attachment; filename=\"" + filename + "\"")
                    .body(fileBytes);

        } catch (IOException e) {
            return ResponseEntity.internalServerError()
                    .body(("Error reading file: " + e.getMessage()).getBytes());
        }
    }
    @GetMapping("/")
    public String redirectToIndex() {
        return "redirect:/index.html";
    }
}