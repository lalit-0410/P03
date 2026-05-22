package com.GenAI.P03.Controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/")
public class StudentController{
    private final ChatClient chatClient;

    public StudentController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @Value("classpath:/templates/studentPromptTemplate.st")
    Resource studentPromptTemplate;


    @GetMapping("/query")
    public String query(@RequestParam String query){
        return chatClient.prompt()
                .system("You are a assistent for java only "+"answer dynamically based on java query only")
                .user(query)
                .call()
                .content();
    }

    @GetMapping("/doubt")
    public String doubt(@RequestParam String studentName, @RequestParam String doubt){

        return chatClient.prompt()
                .user(u->u.text(studentPromptTemplate).
                        param("studentName",studentName)
                        .param("doubt",doubt))
                .call().content();
    }
}
