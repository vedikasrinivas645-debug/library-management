
package com.library_management.Service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.library_management.entity.BookCopy;
import com.library_management.Repository.BookCopyRepository;

@Service
public class BookCopyService {

    private final BookCopyRepository repository;

    public BookCopyService(BookCopyRepository repository) {
        this.repository = repository;
    }

    // GET ALL BOOK COPIES
    public List<BookCopy> getAllCopies() {
        return repository.findAll();
    }

    // GET BOOK COPY BY ID
    public BookCopy getCopyById(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Book copy not found"));
    }

    // ADD NEW BOOK COPY
    public BookCopy addCopy(BookCopy copy) {

        validateCopy(copy);

        if (repository.existsByCopyIdIgnoreCase(copy.getCopyId().trim())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Copy ID already exists");
        }

        copy.setId(null);
        copy.setCopyId(copy.getCopyId().trim());
        copy.setBookTitle(copy.getBookTitle().trim());
        copy.setShelfLocation(copy.getShelfLocation().trim());

        return repository.save(copy);
    }

    // UPDATE BOOK COPY
    public BookCopy updateCopy(Long id, BookCopy updatedCopy) {

        BookCopy existingCopy = getCopyById(id);

        validateCopy(updatedCopy);

        if (repository.existsByCopyIdIgnoreCaseAndIdNot(
                updatedCopy.getCopyId().trim(), id)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Copy ID already exists");
        }

        existingCopy.setCopyId(updatedCopy.getCopyId().trim());
        existingCopy.setBookTitle(updatedCopy.getBookTitle().trim());
        existingCopy.setStatus(updatedCopy.getStatus());
        existingCopy.setShelfLocation(updatedCopy.getShelfLocation().trim());

        return repository.save(existingCopy);
    }

    // DELETE BOOK COPY
    public void deleteCopy(Long id) {
        BookCopy copy = getCopyById(id);
        repository.delete(copy);
    }

    // VALIDATION
    private void validateCopy(BookCopy copy) {

        if (copy.getCopyId() == null || copy.getCopyId().isBlank()
            || copy.getBookTitle() == null || copy.getBookTitle().isBlank()
            || copy.getShelfLocation() == null || copy.getShelfLocation().isBlank()
            || copy.getStatus() == null) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "All fields are required");
        }

        if (!List.of("Available", "Borrowed", "Reserved")
                .contains(copy.getStatus())) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Invalid book copy status");
        }
    }
}

