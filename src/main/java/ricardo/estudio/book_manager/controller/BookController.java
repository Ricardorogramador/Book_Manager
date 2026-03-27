package ricardo.estudio.book_manager.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ricardo.estudio.book_manager.dto.ApiResponse;
import ricardo.estudio.book_manager.model.Book;
import ricardo.estudio.book_manager.service.BookService;

import java.util.Collection;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
   public Collection<Book> bookCollection(){
        return bookService.bookCollection();
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Book>> addBook(@RequestBody Book book){
        ApiResponse<Book> response = new ApiResponse<>("try", null);
        HttpStatus code = HttpStatus.NOT_IMPLEMENTED;

        try {
            bookService.addBook(book);
            response = new ApiResponse<>("Book added successfully", book);
            code = HttpStatus.OK;

        } catch (Exception ex){
            if (ex instanceof IllegalArgumentException){
                response = new ApiResponse<>(ex.getMessage(), null);
                code = HttpStatus.BAD_REQUEST;

            }
        }
        return new ResponseEntity<>(response, code);
    }

    @GetMapping("/{isbn}")
    public ResponseEntity<ApiResponse<Book>> findByIsbn(@PathVariable String isbn){
        Book book = bookService.findByIsbn(isbn);

        if (book == null){
            return new ResponseEntity<>(new ApiResponse<>("Book not found", null), HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(new ApiResponse<>("Book found", book), HttpStatus.OK);
    }

    @PutMapping("/{isbn}")
    public ResponseEntity<ApiResponse<Book>> updateBook(
            @PathVariable String isbn,
            @RequestBody Book book){

        Book updateBook = bookService.updateBook(isbn, book);
        if (updateBook == null){
            return new ResponseEntity<>(new ApiResponse<>("Book not found", null), HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(new ApiResponse<>("Book updated", updateBook), HttpStatus.OK);
    }

    @DeleteMapping("/{isbn}")
    public ResponseEntity<ApiResponse<Book>> deleteBook(@PathVariable String isbn){
        Book deleteBook = bookService.deleteBook(isbn);

        if (deleteBook == null){
            return new ResponseEntity<>(new ApiResponse<>("Book not found", null), HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(new ApiResponse<>("Book deleted", deleteBook), HttpStatus.OK);
    }
}
