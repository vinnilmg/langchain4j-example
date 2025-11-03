package com.vinnilmg.langchain4j_example.controller;

import com.vinnilmg.langchain4j_example.service.AssistantService;
import dev.langchain4j.model.chat.ChatLanguageModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class LangChainExampleController {
    @Autowired
    private ChatLanguageModel chatLanguageModel;

    @Autowired
    private AssistantService assistantService;

    // Sem contexto
    @PostMapping("/chat-bot")
    public String chatBot(@RequestBody final String message) {
        return chatLanguageModel.generate(message);
    }

    // Com contexto
    @PostMapping("/assistant")
    public String assistant(@RequestBody final String message) {
        return assistantService.chat(message);
    }
}
