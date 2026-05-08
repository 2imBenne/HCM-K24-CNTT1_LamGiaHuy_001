package com.bookmanagement.service;

import com.bookmanagement.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {
    private final AtomicLong id = new AtomicLong(1);
    private final List<Book> books = new ArrayList<>();

    public BookService() {
        mockSave("Java","ABC",5,"");
        mockSave("Python","XYZ",10,"");
        mockSave("PhP","JKL",3,"");
        mockSave("C#","ASD",11,"");
    }

    private void mockSave(String title, String author, Integer quantity, String coverImage) {
        Book book = new Book();
        id.getAndIncrement();
        book.setTitle(title);
        book.setAuthor(author);
        book.setQuantity(quantity);

        books.add(book);
    }

    public List<Book> getAll() {
        return books;
    }

    public Book findById(Long id) {
        for (Book b : books) {
            if (b.getId().equals(id)) {
                return b;
            }
        }
        return null;
    }

    public List<Book> save(Book book){
        if (book.getId() == null) {
            book = new Book();
        }else {
            book.setTitle(book.getTitle());
            book.setAuthor(book.getAuthor());
            book.setQuantity(book.getQuantity());
        }

        return null;
    }
    public void delete(Long id) {
        books.removeIf(book -> book.getId().equals(id));
    }
}
