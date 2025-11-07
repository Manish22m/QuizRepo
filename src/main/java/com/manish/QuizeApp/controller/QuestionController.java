package com.manish.QuizeApp.controller;


import com.manish.QuizeApp.model.QuestionEntity;
import com.manish.QuizeApp.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/questions")
public class QuestionController {

    @Autowired
     private QuestionService questionService;

    @GetMapping("allquestions")
    public List<QuestionEntity> getAll(){
        return questionService.getAllQuestions();
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<QuestionEntity>> getwithCategory(@PathVariable String category){
        return questionService.getwithCategory(category);
    }

    @PostMapping("/add")
    public ResponseEntity<String> addQuestion(@RequestBody QuestionEntity questionEntity){
        return questionService.addQuestion(questionEntity);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<List<QuestionEntity>> deleteById(@PathVariable int id){
        return questionService.deleteByid(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<List<QuestionEntity>> update(@PathVariable int id, @RequestBody QuestionEntity questionEntity){
        return questionService.updateByid(id,questionEntity);
    }

}
