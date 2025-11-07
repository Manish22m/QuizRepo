package com.manish.QuizeApp.service;

import com.manish.QuizeApp.model.QuestionEntity;
import com.manish.QuizeApp.repository.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuestionService {

    @Autowired
    QuestionRepo questionRepo;
    public List<QuestionEntity> getAllQuestions() {
        return questionRepo.findAll();
    }

    public ResponseEntity<List<QuestionEntity>> getwithCategory(String category) {
        try{
            return new ResponseEntity<>(questionRepo.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public ResponseEntity<String> addQuestion(QuestionEntity questionEntity) {
        questionRepo.save(questionEntity);
        return ResponseEntity.status(HttpStatus.CREATED).body("Created");
    }

    public ResponseEntity<List<QuestionEntity>> deleteByid(int id) {
        try{
            questionRepo.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public ResponseEntity<List<QuestionEntity>> updateByid(int id,QuestionEntity questionEntity) {
        try{
            Optional<QuestionEntity> question=questionRepo.findById(id);
            if(question.isPresent()){
                QuestionEntity question1=question.get();
                question1.setCategory(questionEntity.getCategory());
                questionRepo.save(question1);
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
