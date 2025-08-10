package com.shubham.Unit.test.generator.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;

//Main logic
@Service
public class TestGenerationService {

    private final ChatClient chatClient;

    public TestGenerationService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public String generateTests(String classSourceCode){
        // We will add the logic here in the next step

        String promptText = """
            You are an expert Java developer who specializes in writing unit tests.
            Please write a complete JUnit 5 test class for the provided Java class.

            Instructions:
            1.  Use JUnit 5 and Mockito.
            2.  Create tests for the happy path and for edge cases, such as null inputs or invalid arguments that might throw exceptions.
            3.  The generated test class should be fully runnable. Include all necessary imports.
            4.  Do not include any explanations, just provide the raw Java code for the test class.

            Here is the Java class to test:
            ---
            {classSourceCode}
            ---
            """;

        PromptTemplate promptTemplate = new PromptTemplate(promptText);
        // The "classSourceCode" key here matches the placeholder in the promptText
        var prompt = promptTemplate.create(java.util.Map.of("classSourceCode", classSourceCode));


        return this .chatClient.prompt(prompt)
                .call()
                .content(); // .content() extracts the String response from the AI
    }
}
