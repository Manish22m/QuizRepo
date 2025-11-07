package com.manish.QuizeApp.service;


import com.manish.QuizeApp.model.QuestionEntity;
import com.manish.QuizeApp.model.QuestionWrapper;
import com.manish.QuizeApp.model.QuizEntity;
import com.manish.QuizeApp.model.Response;
import com.manish.QuizeApp.repository.QuestionRepo;
import com.manish.QuizeApp.repository.Quizrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    private Quizrepo quizrepo;
    @Autowired
    private QuestionRepo questionRepo;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
        List<QuestionEntity> questions=questionRepo.findRandomQuestionByCategory(category, numQ);
        QuizEntity quiz=new QuizEntity();
        quiz.setTitle(title);
        quiz.setQuestionEntities(questions);
        quizrepo.save(quiz);

        return new ResponseEntity<>(HttpStatus.CREATED);
    }


    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(int id) {
        Optional<QuizEntity> quiz= quizrepo.findById(id);
        List<QuestionEntity> quefromDB=quiz.get().getQuestionEntities();
        List<QuestionWrapper> queforUser=new ArrayList<>();
        for(QuestionEntity q: quefromDB){
            QuestionWrapper qw=new QuestionWrapper(q.getId(), q.getQuestion_title(), q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4());
            queforUser.add(qw);
        }
        return new ResponseEntity<>(queforUser, HttpStatus.OK);
    }

    public ResponseEntity<Integer> submit(int id, List<Response> responses) {
        QuizEntity quiz= quizrepo.findById(id).get();
        List<QuestionEntity> questions= quiz.getQuestionEntities();
        int i=0;
        int right=0;
        for(Response response: responses){
            if(response.getResponse().equals(questions.get(i).getRight_answer()))
                right++;

            i++;
        }
        return new ResponseEntity<>(right, HttpStatus.OK);
    }
}
