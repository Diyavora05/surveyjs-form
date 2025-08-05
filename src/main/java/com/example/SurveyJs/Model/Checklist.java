//package com.example.SurveyJs.Model;
//
//import org.springframework.data.annotation.Id;
//import org.springframework.data.mongodb.core.mapping.Document;
//
//import java.util.List;
//
//@Document(collection = "checklists")
//public class Checklist {
//
//    @Id
//    private String id;
//
//    private String inspectorName;
//    private String inspectionDate;
//    private List<String> areasInspected;
//    private String safetyCompliance;
//    private String issuesFound;
//    private Boolean confirmation;
//
//    // Getters and Setters
//
//    public String getId() { return id; }
//    public void setId(String id) { this.id = id; }
//
//    public String getInspectorName() { return inspectorName; }
//    public void setInspectorName(String inspectorName) { this.inspectorName = inspectorName; }
//
//    public String getInspectionDate() { return inspectionDate; }
//    public void setInspectionDate(String inspectionDate) { this.inspectionDate = inspectionDate; }
//
//    public List<String> getAreasInspected() { return areasInspected; }
//    public void setAreasInspected(List<String> areasInspected) { this.areasInspected = areasInspected; }
//
//    public String getSafetyCompliance() { return safetyCompliance; }
//    public void setSafetyCompliance(String safetyCompliance) { this.safetyCompliance = safetyCompliance; }
//
//    public String getIssuesFound() { return issuesFound; }
//    public void setIssuesFound(String issuesFound) { this.issuesFound = issuesFound; }
//
//    public Boolean getConfirmation() { return confirmation; }
//    public void setConfirmation(Boolean confirmation) { this.confirmation = confirmation; }
//}
