package com.example.SurveyJs.Repository;

import com.example.SurveyJs.Model.FormData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FormDataRepository extends JpaRepository<FormData, Long> {
    Optional<FormData> findTopByOrderByIdDesc();
}








//package com.example.SurveyJs.Repository;
//
//
//import com.example.SurveyJs.Model.FormData;
//import org.springframework.data.mongodb.repository.MongoRepository;
//import org.springframework.stereotype.Repository;
//
//@Repository
//public interface FormDataRepository extends MongoRepository<FormData, String> {
//}
