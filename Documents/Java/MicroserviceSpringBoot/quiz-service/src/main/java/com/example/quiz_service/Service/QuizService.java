package com.example.quiz_service.Service;

import com.example.quiz_service.Feign.QuizInterface;
import com.example.quiz_service.Model.*;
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
    QuizDAO quizDAO;

    @Autowired
    QuizInterface quizInterface;

    public ResponseEntity<String> createQuiz(String title, Integer numQ, String category) {
        //we need to call the generateQuiz url from question-service instead of below call
        //can use OpenFeign to find question service available methods
        //List<Question> questions = questionDAO.findRandomByCategory(category,numQ);
        List<Integer> questionIds = quizInterface.generateQuiz(category, numQ).getBody();

        Quiz q = new Quiz();
        q.setTitle(title);
        q.setQuestions(questionIds);
        quizDAO.save(q);

        return new ResponseEntity<>("Success", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
        Optional<Quiz> quiz = quizDAO.findById(id);

        List<Integer> questionIds = quiz.get().getQuestions();

        List<QuestionWrapper> questionWrappers = quizInterface.getQuestion(questionIds).getBody();

        return new ResponseEntity<>(questionWrappers, HttpStatus.OK);
    }

    public ResponseEntity<Integer> getResult(Integer quizId, List<Response> response) {
        Integer score = quizInterface.getScore(response).getBody();

        return new ResponseEntity<>(score, HttpStatus.OK);
    }
}
