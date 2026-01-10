package com.library.librarymanagement.controller;

import com.library.librarymanagement.dto.ApiResponse;
import com.library.librarymanagement.dto.BorrowRequest;
import com.library.librarymanagement.entity.Borrowing;
import com.library.librarymanagement.service.BorrowingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/borrowings")
@CrossOrigin(origins = "*")
public class BorrowingController {

    private final BorrowingService borrowingService;

    public BorrowingController(BorrowingService borrowingService) {
        this.borrowingService = borrowingService;
    }

    @GetMapping
    public ResponseEntity<List<Borrowing>> getAllBorrowings() {
        return ResponseEntity.ok(borrowingService.getAllBorrowings());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Borrowing> getBorrowingById(@PathVariable Long id) {
        return ResponseEntity.ok(borrowingService.getBorrowingById(id));
    }

    @PostMapping("/borrow")
    public ResponseEntity<ApiResponse> borrowBook(@RequestBody BorrowRequest request) {
        Borrowing borrowing = borrowingService.borrowBook(request.getUserId(), request.getBookId());
        return new ResponseEntity<>(
                new ApiResponse(true, "Book borrowed successfully", borrowing),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}/return")
    public ResponseEntity<ApiResponse> returnBook(@PathVariable Long id) {
        Borrowing borrowing = borrowingService.returnBook(id);
        return ResponseEntity.ok(
                new ApiResponse(true, "Book returned successfully", borrowing)
        );
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Borrowing>> getUserBorrowings(@PathVariable Long userId) {
        return ResponseEntity.ok(borrowingService.getUserBorrowings(userId));
    }

    @GetMapping("/book/{bookId}")
    public ResponseEntity<List<Borrowing>> getBookBorrowings(@PathVariable Long bookId) {
        return ResponseEntity.ok(borrowingService.getBookBorrowings(bookId));
    }
}