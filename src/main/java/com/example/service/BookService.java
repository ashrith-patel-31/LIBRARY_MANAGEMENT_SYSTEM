package com.example.library.service;
import com.example.library.entity.Book;
import com.example.library.repository.BookRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class BookService {
 private final BookRepository repo;
 public BookService(BookRepository repo){this.repo=repo;}
 public List<Book> all(){return repo.findAll();}
 public List<Book> search(String q){return q==null||q.isBlank()?all():repo.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(q,q);}
 public Book get(Long id){return repo.findById(id).orElseThrow(()->new IllegalArgumentException("Book not found"));}
 public Book save(Book b){return repo.save(b);}
 public void delete(Long id){repo.delete(get(id));}
}