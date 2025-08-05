package com.example.SurveyJs.Controller;

import com.example.SurveyJs.Model.FormData;
import com.example.SurveyJs.Service.FormDataService;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/formdata")
@CrossOrigin(origins = "http://localhost:3000")
public class FormDataController {

    private final FormDataService formDataService;
    private final ObjectMapper mapper = new ObjectMapper();

    public FormDataController(FormDataService formDataService) {
        this.formDataService = formDataService;
    }

    // Accept JSON object, convert to string, save as raw JSON string
    @PostMapping
    public ResponseEntity<?> saveFormData(@RequestBody Map<String, Object> jsonData) {
        try {
            String jsonString = mapper.writeValueAsString(jsonData);
            FormData saved = formDataService.saveFormData(jsonString);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error saving form data: " + e.getMessage());
        }
    }

    // Return JSON string parsed as JSON object
//    @GetMapping("/latest")
//    public ResponseEntity<?> getLatestFormData() {
//        Optional<FormData> latest = formDataService.getLatestFormData();
//        if (latest.isPresent()) {
//            try {
//                Map<String, Object> jsonMap = mapper.readValue(latest.get().getJsonData(), Map.class);
//                return ResponseEntity.ok(jsonMap);
//            } catch (Exception e) {
//                return ResponseEntity.internalServerError().body("Error parsing JSON");
//            }
//        }
//        return ResponseEntity.noContent().build();
//    }

    @GetMapping("/latest")
    public ResponseEntity<?> getLatestFormData() {
        Optional<FormData> latest = formDataService.getLatestFormData();

        if (latest.isPresent()) {
            try {
                ObjectMapper mapper = new ObjectMapper();
                Map<String, Object> parsedJson = mapper.readValue(latest.get().getJsonData(), Map.class);

                return ResponseEntity.ok(Map.of(
                        "id", latest.get().getId(),
                        "data", parsedJson
                ));
            } catch (Exception e) {
                return ResponseEntity.internalServerError().body("Error parsing JSON: " + e.getMessage());
            }
        }

        return ResponseEntity.noContent().build();
    }

    // Get form data by ID (GET /formdata/{id})
    @GetMapping("/{id}")
    public ResponseEntity<?> getFormDataById(@PathVariable Long id) {
        Optional<FormData> formData = formDataService.getFormDataById(id);
        if (formData.isPresent()) {
            try {
                Map<String, Object> jsonMap = mapper.readValue(formData.get().getJsonData(), Map.class);
                return ResponseEntity.ok(jsonMap);
            } catch (Exception e) {
                return ResponseEntity.internalServerError().body("Error parsing JSON");
            }
        }
        return ResponseEntity.notFound().build();
    }


    @GetMapping("/all")
    public ResponseEntity<?> getAllFormData() {
        try {
            List<FormData> allFormData = formDataService.getAllFormData();

            List<Map<String, ?>> parsedList = allFormData.stream()
                    .map(fd -> {
                        try {
                            return mapper.readValue(
                                    fd.getJsonData(),
                                    new TypeReference<Map<String, ?>>() {}
                            );
                        } catch (Exception e) {
                            return Map.of("error", "Failed to parse ID " + fd.getId());
                        }
                    })
                    .collect(Collectors.toList());

            return ResponseEntity.ok(parsedList);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Failed to retrieve data");
        }
    }
}


//package com.example.SurveyJs.Controller;
//
//import com.example.SurveyJs.Model.FormData;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.domain.Sort;
//import org.springframework.data.mongodb.core.MongoTemplate;
//import org.springframework.data.mongodb.core.query.Criteria;
//import org.springframework.data.mongodb.core.query.Query;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.Map;
//
//@CrossOrigin(origins = {"http://localhost:3001" ,"http://localhost:3000"}, methods = { RequestMethod.GET, RequestMethod.POST, RequestMethod.OPTIONS })
//@RestController
//@RequestMapping("/formdata")
//public class FormDataController {
//
//    private final MongoTemplate mongoTemplate;
//
//    @Autowired
//    public FormDataController(MongoTemplate mongoTemplate) {
//        this.mongoTemplate = mongoTemplate;
//    }
//
//    @PostMapping
//    public String saveFormData(@RequestBody Map<String, Object> formData) {
//        FormData fd = new FormData(formData);
//        mongoTemplate.save(fd, "formdata");
//        return "Data saved successfully";
//    }
//
//    @GetMapping("/latest")
//    public FormData getLatestFormData() {
//        Query query = new Query();
//        query.with(Sort.by(Sort.Direction.DESC, "_id"));
//        query.limit(1);
//        return mongoTemplate.findOne(query, FormData.class, "formdata");
//    }
//    // All data
//    @GetMapping
//    public List<FormData> getAllFormData() {
//        return mongoTemplate.findAll(FormData.class, "formdata");
//    }
//
//    @GetMapping("/{id}")
//    public FormData getFormDataById(@PathVariable String id) {
//
//        Query query = new Query();
//        query.addCriteria(Criteria.where("_id").is(id));
//        FormData formData = mongoTemplate.findOne(query, FormData.class, "formdata");
//
//        if (formData == null) {
//            throw new RuntimeException("Form data not found for ID: " + id);
//        }
//        return formData;
//    }
//}
