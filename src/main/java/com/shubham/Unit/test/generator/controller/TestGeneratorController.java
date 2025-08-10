package com.shubham.Unit.test.generator.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.shubham.Unit.test.generator.service.TestGenerationService;

@RestController
public class TestGeneratorController {

    private final TestGenerationService testGenerationService;

    public TestGeneratorController(TestGenerationService testGenerationService){
        this.testGenerationService = testGenerationService;
    }

    @PostMapping(value = "/generate-tests", consumes = MediaType.TEXT_PLAIN_VALUE)
    public String generateTests(@RequestBody String classSourceCode){
        return this.testGenerationService.generateTests(classSourceCode);
    }

}
