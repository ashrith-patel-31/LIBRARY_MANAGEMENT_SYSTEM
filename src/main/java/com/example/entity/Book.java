package com.example.library.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity
public class Book {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank(message="Title is required") private String title;
 @NotBlank(message="Author is required") private String author;
 @NotBlank(message="ISBN is required") @Column(unique=true) private String isbn;
 @Min(value=1,message="Quantity must be at least 1") private int quantity;
 public Long getId(){return id;} public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getAuthor(){return author;} public void setAuthor(String v){author=v;}
 public String getIsbn(){return isbn;} public void setIsbn(String v){isbn=v;}
 public int getQuantity(){return quantity;} public void setQuantity(int v){quantity=v;}
}