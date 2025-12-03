package com.ra.demo.controller;

import com.ra.demo.model.entity.Movie;
import com.ra.demo.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/movies")
public class MovieController {
    @Autowired
    private MovieService movieService;

    @GetMapping
    public String getMovies(Model model,
                            @RequestParam(name = "search", required = false) String search,
                            @RequestParam(name = "page", defaultValue = "0") int page,
                            @RequestParam(name = "size", defaultValue = "5") int size
    ) {
        Page<Movie> moviePage = movieService.findAll(PageRequest.of(page, size));
        List<Integer> pages = new ArrayList<>();
        for (int i = 1; i <= moviePage.getTotalPages(); i++) {
            pages.add(i - 1);
        }
        model.addAttribute("movies", moviePage.getContent());
        model.addAttribute("page", page);
        model.addAttribute("size", size);
        model.addAttribute("totalPage", pages);
        return "home";
    }

    @GetMapping("/delete/{id}")
    public String deleteMovie(@PathVariable Long id) {
        boolean rs = movieService.deleteById(id);

        if (rs==false) {
            return "error";
        }
        return "redirect:/movies";
    }
}
