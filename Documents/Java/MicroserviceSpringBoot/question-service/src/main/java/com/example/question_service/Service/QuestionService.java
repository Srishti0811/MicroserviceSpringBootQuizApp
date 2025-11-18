package com.example.question_service.Service;

import com.example.question_service.Model.Question;
import com.example.question_service.Model.QuestionDAO;
import com.example.question_service.Model.QuestionWrapper;
import com.example.question_service.Model.Response;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionDAO questionDAO;

    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            return new ResponseEntity(questionDAO.findAll(), HttpStatus.OK);
        } catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getQuestionByCategory(String category) {
        try {
            return new ResponseEntity(questionDAO.findByCategory(category), HttpStatus.OK);
        } catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    @Transactional
    public ResponseEntity<String> addQuestion(Question question){
        try {
            questionDAO.save(question);
        } catch (Exception e){
            e.printStackTrace();
        }

        return new ResponseEntity<>("success", HttpStatus.CREATED);
    }

    public ResponseEntity<List<Integer>> generateQuiz(String category, Integer numQ) {
        return new ResponseEntity<>(questionDAO.findRandomByCategory(category, numQ), HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionBasedOnId(List<Integer> questionIds) {
        List<QuestionWrapper> questionWrappers = new ArrayList<>();

        for(Integer id: questionIds){
            Question question = questionDAO.findById(id).get();
            QuestionWrapper questionWrapper = new QuestionWrapper(question.getId(), question.getQuestionTitle(), question.getOption1(), question.getOption2(), question.getOption3(), question.getOption4());
            questionWrappers.add(questionWrapper);
        }

        return new ResponseEntity<>(questionWrappers, HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<Response> response) {
        int result = 0;
        for(Response res : response){
            Question q = questionDAO.findById(res.getId()).get();
            if(q.getRightAnswer().equals(res.getResponse())){
                result++;
            }
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
