package com.example.SurveyJs.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "formdata")
public class FormData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Store raw JSON string
    @Column(name = "json_data", columnDefinition = "text", nullable = false)
    private String jsonData;


    public FormData() {}

    public FormData(String jsonData) {
        this.jsonData = jsonData;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getJsonData() { return jsonData; }
    public void setJsonData(String jsonData) { this.jsonData = jsonData; }
}












//package com.example.SurveyJs.Model;//package com.example.SurveyJs.Model;
//
//import org.springframework.data.annotation.Id;
//import org.springframework.data.mongodb.core.mapping.Document;
//
//import java.util.Map;
//
//@Document(collection = "formdata")
//public class FormData {
//
//    @Id
//    private String id;
//
//
//    private Map<String, Object> data;
//
//    public FormData() {}
//
//    public FormData(Map<String, Object> data) {
//        this.data = data;
//    }
//
//
//    public String getId() {
//        return id;
//    }
//
//    public void setId(String id) {
//        this.id = id;
//    }
//
//    public Map<String, Object> getData() {
//        return data;
//    }
//
//    public void setData(Map<String, Object> data) {
//        this.data = data;
//    }
//}
//
