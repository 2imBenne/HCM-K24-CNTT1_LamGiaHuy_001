package com.bookmanagement.controller;

import com.bookmanagement.model.Book;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
public class BookController {

    @GetMapping("/books")
    public String showBookList(Model model) {
        return "list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("book", new Book());
        return "form";
    }

    @GetMapping("/edit/{id}")
    public String editBook(@RequestParam("id") Model model) {
        return "form";
    }
}
