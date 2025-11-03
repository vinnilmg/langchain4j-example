package com.vinnilmg.langchain4j_example.service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface AssistantService {
    @SystemMessage("You are a helpful assistant.")
    String chat(String userMessage);
}
