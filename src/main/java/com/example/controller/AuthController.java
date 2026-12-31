package com.example.library.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import com.example.library.service.BookService;
@Controller
public class AuthController {
 private final BookService books;
 public AuthController(BookService books){this.books=books;}
 @GetMapping("/login") public String login(){return "login";}
 @GetMapping("/dashboard") public String dashboard(Authentication auth){
  return auth.getAuthorities().stream().anyMatch(a->a.getAuthority().equals("ROLE_ADMIN"))?"redirect:/admin/dashboard":"redirect:/student/dashboard";
 }
 @GetMapping("/admin/dashboard") public String admin(Model model){model.addAttribute("books",books.all());return "admin-dashboard";}
 @GetMapping("/student/dashboard") public String student(@RequestParam(required=false) String q,Model model){model.addAttribute("books",books.search(q));model.addAttribute("q",q==null?"":q);return "student-dashboard";}
 @GetMapping("/access-denied") public String denied(){return "access-denied";}
}