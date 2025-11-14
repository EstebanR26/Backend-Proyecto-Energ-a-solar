package com.plataformaenergia.backend.controller;

import com.plataformaenergia.backend.service.OpenAiServiceWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class AIController {

    private final OpenAiServiceWrapper openAiService;

    @Autowired
    public AIController(OpenAiServiceWrapper openAiService) {
        this.openAiService = openAiService;
    }

    @GetMapping("/explain")
    public String explain(@RequestParam String text) {
        return openAiService.explainText(text);
    }
}
