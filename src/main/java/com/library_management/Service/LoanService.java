
package com.library_management.Service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.library_management.Repository.LoanRepository;
import com.library_management.entity.Loan;

@Service
public class LoanService {

    private final LoanRepository loanRepository;

    public LoanService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    // Get all loans
    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }

    // Get loan by ID
    public Loan getLoanById(Long id) {
        return loanRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Loan not found"));
    }

    // Issue a new book
    public Loan addLoan(Loan loan) {

        validateLoan(loan);

        if (loanRepository.existsByCopyIdAndStatus(
                loan.getCopyId(), "Active")) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "This book copy is already borrowed");
        }

        loan.setStatus("Active");

        return loanRepository.save(loan);
    }

    // Update an active loan
    public Loan updateLoan(Long id, Loan loan) {

        Loan existingLoan = getLoanById(id);

        if ("Returned".equalsIgnoreCase(existingLoan.getStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Returned loans cannot be edited");
        }

        validateLoan(loan);

        if (loanRepository.existsByCopyIdAndStatusAndIdNot(
                loan.getCopyId(), "Active", id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "This book copy is already borrowed");
        }

        existingLoan.setMemberName(loan.getMemberName());
        existingLoan.setCopyId(loan.getCopyId());
        existingLoan.setBookTitle(loan.getBookTitle());
        existingLoan.setBorrowDate(loan.getBorrowDate());
        existingLoan.setDueDate(loan.getDueDate());

        return loanRepository.save(existingLoan);
    }

    // Return a borrowed book
    public Loan returnLoan(Long id) {

        Loan loan = getLoanById(id);

        if ("Returned".equalsIgnoreCase(loan.getStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "This book has already been returned");
        }

        loan.setStatus("Returned");

        return loanRepository.save(loan);
    }

    // Delete a loan
    public void deleteLoan(Long id) {

        Loan loan = getLoanById(id);

        loanRepository.delete(loan);
    }

    // Validate loan details
    private void validateLoan(Loan loan) {

        if (loan.getMemberName() == null ||
                loan.getMemberName().isBlank() ||
                loan.getCopyId() == null ||
                loan.getCopyId().isBlank() ||
                loan.getBookTitle() == null ||
                loan.getBookTitle().isBlank() ||
                loan.getBorrowDate() == null ||
                loan.getDueDate() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Please fill in all loan fields");
        }

        if (loan.getDueDate().isBefore(loan.getBorrowDate())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Due date cannot be earlier than borrow date");
        }
    }
}
