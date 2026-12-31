package com.example.library.controller;
import com.example.library.entity.Book;
import com.example.library.service.BookService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
@RequestMapping("/admin/books")
public class AdminController {
 private final BookService service;
 public AdminController(BookService service){this.service=service;}
 @GetMapping("/new") public String createForm(Model m){m.addAttribute("book",new Book());return "book-form";}
 @PostMapping("/save") public String save(@Valid @ModelAttribute Book book,BindingResult result){
  if(result.hasErrors())return "book-form";
  service.save(book);return "redirect:/admin/dashboard";
 }
 @GetMapping("/edit/{id}") public String edit(@PathVariable Long id,Model m){m.addAttribute("book",service.get(id));return "book-form";}
 @PostMapping("/delete/{id}") public String delete(@PathVariable Long id){service.delete(id);return "redirect:/admin/dashboard";}
}