package org.example;


import io.github.sashirestela.openai.SimpleOpenAI;
import io.github.sashirestela.openai.domain.response.ResponseRequest;

import java.util.List;

public class ChatGPTHelper {
    SimpleOpenAI service;

    public ChatGPTHelper() {
        service = SimpleOpenAI.builder()
                .apiKey("wklej_swój_api_key")
                .build();
    }

    public String getBreakfastIdea(List<String> products) {
       String allProducts = String.join(", ", products);
       String question = "Mam w lodówce"  + allProducts + ". Co mogę zjeść na śniadanie? Daj mi trzy pomysły";

       return askChatGPT(question);

    }

    public String getLaunchIdea(List<String> products) {
        String allProducts = String.join(", ", products);
        String question = "Mam w lodówce"  + allProducts + ". Co mogę zjeść na obiad? Daj mi trzy pomysły";

        return askChatGPT(question);

    }

    public String getHealthyProductsRecommendation(List<String> products) {
        String allProducts = String.join(", ", products);
        String question = "Mam w lodówce " + allProducts + ". Jakie inne zdrowe produkty mogę kupić?";

        return askChatGPT(question);
    }

    private String askChatGPT(String question) {
        var responseRequest = ResponseRequest.builder()
                .input(question)
                .model("gpt-3.5-turbo")
                .build();

        var response = service.responses().create(responseRequest).join();
        return response.outputText();
    }
}
