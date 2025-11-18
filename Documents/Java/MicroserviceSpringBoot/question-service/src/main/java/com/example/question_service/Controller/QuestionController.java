package com.example.question_service.Controller;

import com.example.question_service.Model.Question;
import com.example.question_service.Model.QuestionWrapper;
import com.example.question_service.Model.Response;
import com.example.question_service.Service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    //For checking which instance port load balancer its hitting - OpenFeign takes care of load balancing
    @Autowired
    Environment environment;

    @GetMapping("/getAllQuestions")
    public ResponseEntity<List<Question>> getAllQuestions(){
        return questionService.getAllQuestions();
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Question>> getAllQuestionsByCategory(@PathVariable String category){
        return questionService.getQuestionByCategory(category);
    }

    @PostMapping("/addQuestion")
    public ResponseEntity<String> addQuestion(@RequestBody Question question){
        return questionService.addQuestion(question);
    }


    //generateQuiz-since all cal happens in question service, only return id of questions
    @GetMapping("/generateQuiz")
    public ResponseEntity<List<Integer>> generateQuiz(@RequestParam String category, @RequestParam Integer numQ){
        return questionService.generateQuiz(category, numQ);
    }


    //getQuestion(questionId)
    //If a quiz service is requesting questions based on id we can return using this service
    @PostMapping("/getQuestion")
    public ResponseEntity<List<QuestionWrapper>> getQuestion(@RequestBody List<Integer> questionIds){
        System.out.println(environment.getProperty("local.server.port"));
        return questionService.getQuestionBasedOnId(questionIds);
    }

    //getScore()
    //gives the score of the test based on question id and response
    @PostMapping("/getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> response){
        return questionService.getScore(response);
    }
}
