package controllers;

import forms.Recipe;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping({"/home", "/home.html"})
    public String home() {
        return "home";
    }

    @GetMapping({"/recipes", "/recipes.html"})
    public String recipes(Model model) {
        model.addAttribute("recipes", java.util.List.of("Shrimp", "Crab", "Salmon", "Fish"));
        return "recipes";
    }

    @PostMapping(path = "/recipes")
    public String recipeForm(@ModelAttribute Recipe recipe, Model model ) {
        return "recipe";
    }
    @GetMapping({"/users", "/users.html"})
    public String users() {
        return "users";
    }

    @GetMapping({"/about", "/about.html"})
    public String about() {
        return "about";
    }

}