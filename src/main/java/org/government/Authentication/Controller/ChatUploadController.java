package org.government.Authentication.Controller;

import org.government.Authentication.DTO.AttachmentDTO;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "http://localhost:4200")
public class ChatUploadController {

    private static final Map<String, String> ALLOWED = Map.of(
            "image/jpeg", ".jpg", "image/png", ".png", "image/gif", ".gif",
            "image/webp", ".webp", "video/mp4", ".mp4", "video/webm", ".webm",
            "video/quicktime", ".mov");

    @PostMapping("/upload")
    public List<AttachmentDTO> upload(@RequestParam("files") List<MultipartFile> files) throws IOException {
        if (files.size() > 10 || files.stream().anyMatch(f ->
                f.getContentType() == null || !ALLOWED.containsKey(f.getContentType()))) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid files");
        }

        Path dir = Path.of("uploads");
        Files.createDirectories(dir);

        List<AttachmentDTO> result = new ArrayList<>();
        for (MultipartFile file : files) {
            String name = UUID.randomUUID() + ALLOWED.get(file.getContentType());
            try (InputStream in = file.getInputStream()) {
                Files.copy(in, dir.resolve(name));
            }
            String url = ServletUriComponentsBuilder.fromCurrentContextPath()
                    .path("/uploads/").path(name).toUriString();
            result.add(new AttachmentDTO(url, file.getContentType().startsWith("video/") ? "video" : "image"));
        }
        return result;
    }
}