package ricardo.estudio.book_manager.service;

import org.springframework.stereotype.Service;
import ricardo.estudio.book_manager.model.Book;

import java.util.Collection;
import java.util.HashMap;

@Service
public class BookService {

    private final HashMap<String, Book> books = new HashMap<>();

    public Book addBook(Book book){

        if (book == null){
            throw new IllegalArgumentException("Book cannot be null");
        }

        if (book.getIsbn() == null || book.getIsbn().isBlank()){
            throw new IllegalArgumentException("ISBN cannot be null");
        }

        if (book.getTitle() == null || book.getTitle().isBlank()){
            throw new IllegalArgumentException("Title cannot be null");
        }

        if (book.getAuthor() == null || book.getAuthor().isBlank()){
            throw new IllegalArgumentException("Author cannot be null");
        }

        if (book.getPages() <=0) {
            throw new IllegalArgumentException("Pages cannot be zero or a negative number");
        }

        books.put(book.getIsbn(), book);
        return book;
    }

    public Book findByIsbn(String isbn){
        if (isbn == null){
            throw new IllegalArgumentException("ISBN is required!");
        }
        return books.get(isbn);
    }

    public Book updateBook(String isbn, Book updateBook){
        if ((isbn == null)){
            throw new IllegalArgumentException("ISBN is required");
        }

        if (!books.containsKey(isbn)){
            return null;
        }

        if (updateBook == null){
            throw new IllegalArgumentException("Book cannot be null");
        }

        if (updateBook.getTitle() == null || updateBook.getTitle().isBlank()){
            throw new IllegalArgumentException("Title cannot be null");
        }

        if (updateBook.getAuthor() == null || updateBook.getAuthor().isBlank()){
            throw new IllegalArgumentException("Author cannot be null");
        }

        if (updateBook.getPages() <= 0){
            throw new IllegalArgumentException("Pages cannot be zero or a negative number");
        }
        books.put(isbn, updateBook);
        return updateBook;
    }

    public Book deleteBook(String isbn){
        if (isbn == null){
            throw new IllegalArgumentException("ISBN is required");
        }

        return books.remove(isbn);
    }

    public Collection<Book> bookCollection(){
        return books.values();
    }
}
