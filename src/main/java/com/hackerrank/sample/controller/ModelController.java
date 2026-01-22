package com.hackerrank.sample.controller;

import com.hackerrank.sample.model.Model;
import com.hackerrank.sample.service.ModelService;

import io.swagger.v3.oas.annotations.Hidden;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@Hidden
public class ModelController {
    @Autowired
    private ModelService modelService;

    @ResponseBody
    public String home() {
        return "Default Java 21 Project Home Page";
    }

    @PostMapping(value = "/model", consumes = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    public void createNewModel(@RequestBody @Valid Model model) {
        /* write your code here */
    }

    @DeleteMapping("/erase")
    @ResponseStatus(HttpStatus.OK)
    public void deleteAllModels() {
        /* write your code here */
    }

    @DeleteMapping("/model/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void deleteModelById(@RequestParam Long id) {
        /* write your code here */
    }

    @GetMapping("/model")
    @ResponseStatus(HttpStatus.OK)
    public List<Model> getAllModels() {
        /* write your code here */
        return List.of();
    }

    @GetMapping("/model/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Model getModelById(Long id) {
        /* write your code here */
        return null;
    }
}
