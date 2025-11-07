package com.manish.QuizeApp.repository;

import com.manish.QuizeApp.model.QuizEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Quizrepo extends JpaRepository<QuizEntity,Integer> {

}
