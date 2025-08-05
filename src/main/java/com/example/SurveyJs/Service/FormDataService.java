package com.example.SurveyJs.Service;

import com.example.SurveyJs.Model.FormData;
import com.example.SurveyJs.Repository.FormDataRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FormDataService {

    private final FormDataRepository repository;

    public FormDataService(FormDataRepository repository) {
        this.repository = repository;
    }

    public FormData saveFormData(String jsonData) {
        FormData formData = new FormData(jsonData);
        return repository.save(formData);
    }

    public Optional<FormData> getLatestFormData() {
        return repository.findTopByOrderByIdDesc();
    }


    public Optional<FormData> getFormDataById(Long id) {
        return repository.findById(id);
    }


    public List<FormData> getAllFormData() {
        return repository.findAll();
    }
}






