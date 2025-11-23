/**
 * @author: Bek
 * Date: 23/11/2025
 * Time: 15:07
 * Project Name: spring-boot-url-shortener
 */

package com.pm.urlshortener;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {


    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("title", "Url Shortener");
        return "index";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("title", "About page");
        return "about";
    }


}
