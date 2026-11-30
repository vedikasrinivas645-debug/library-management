

package com.library_management.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.library_management.entity.BookCopy;
import com.library_management.Service.BookCopyService;

@RestController
@RequestMapping("/api/book-copies")
@CrossOrigin(origins = "http://localhost:4200")
public class BookCopyController {

    private final BookCopyService service;

    public BookCopyController(BookCopyService service) {
        this.service = service;
    }

    // GET ALL BOOK COPIES
    @GetMapping
    public List<BookCopy> getAllCopies() {
        return service.getAllCopies();
    }

    // GET BOOK COPY BY ID
    @GetMapping("/{id}")
    public BookCopy getCopyById(@PathVariable Long id) {
        return service.getCopyById(id);
    }

    // ADD NEW BOOK COPY
    @PostMapping
    public ResponseEntity<BookCopy> addCopy(
            @RequestBody BookCopy copy) {

        BookCopy savedCopy = service.addCopy(copy);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedCopy);
    }

    // UPDATE BOOK COPY
    @PutMapping("/{id}")
    public BookCopy updateCopy(
            @PathVariable Long id,
            @RequestBody BookCopy copy) {

        return service.updateCopy(id, copy);
    }

    // DELETE BOOK COPY
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCopy(@PathVariable Long id) {

        service.deleteCopy(id);

        return ResponseEntity.ok("Book copy deleted successfully");
    }
}
