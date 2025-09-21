package org.lessons.java.best_of_the_year;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @GetMapping("/")
    public String index (Model model) {
        model.addAttribute("author", "Gebedia Springfield");
        return "index";
    }

}
