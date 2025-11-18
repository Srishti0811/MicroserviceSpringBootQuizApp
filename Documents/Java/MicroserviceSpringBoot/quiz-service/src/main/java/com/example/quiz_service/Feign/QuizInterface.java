package com.example.quiz_service.Feign;

import com.example.quiz_service.Model.QuestionWrapper;
import com.example.quiz_service.Model.Response;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient("QUESTION-SERVICE")
public interface QuizInterface {

    @GetMapping("/question/generateQuiz")
    public ResponseEntity<List<Integer>> generateQuiz(@RequestParam String category, @RequestParam Integer numQ);


    //getQuestion(questionId)
    //If a quiz service is requesting questions based on id we can return using this service
    @PostMapping("/question/getQuestion")
    public ResponseEntity<List<QuestionWrapper>> getQuestion(@RequestBody List<Integer> questionIds);

    //getScore()
    //gives the score of the test based on question id and response
    @PostMapping("/question/getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> response);
}
