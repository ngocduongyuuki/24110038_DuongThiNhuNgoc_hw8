package vn.iotstar.controllers;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

import vn.iotstar.Exception.StorageFileNotFoundException;
import vn.iotstar.service.IStorageService;

@Controller
public class FileController {

    @Autowired
    private IStorageService storageService;

    @GetMapping({
            "/admin/categories/images/{filename:.+}",
            "/admin/products/images/{filename:.+}",
            "/images/{filename:.+}"
    })
    @ResponseBody
    public ResponseEntity<Resource> serveFile(@PathVariable String filename) {
        Resource file = storageService.loadAsResource(filename);
        Path filePath = storageService.load(filename);

        MediaType mediaType = MediaType.APPLICATION_OCTET_STREAM;
        try {
            String probedType = Files.probeContentType(filePath);
            if (probedType != null) {
                mediaType = MediaType.parseMediaType(probedType);
            }
        } catch (IOException ignored) {
        }

        return ResponseEntity.ok()
                .contentType(mediaType)
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + file.getFilename() + "\"")
                .body(file);
    }

    @ExceptionHandler(StorageFileNotFoundException.class)
    public ResponseEntity<?> handleStorageFileNotFound(StorageFileNotFoundException exc) {
        return ResponseEntity.notFound().build();
    }
}
