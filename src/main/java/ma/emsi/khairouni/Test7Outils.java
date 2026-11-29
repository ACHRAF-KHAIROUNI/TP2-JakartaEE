package ma.emsi.khairouni;

import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.service.AiServices;
import io.github.cdimascio.dotenv.Dotenv;
import ma.emsi.khairouni.outil.meteo.MeteoTool;


import java.util.Scanner;

public class Test7Outils {

    public static void main(String[] args) {

        Dotenv dotenv = Dotenv.load();
        String llmKey = dotenv.get("GEMINI_API_KEY");
        String modelename =  dotenv.get("MODELai");

        if (llmKey == null) {
            System.out.println("La variable d'environnement GEMINI_KEY n'est pas définie.");
            return;
        }

        // Création du modèle
        ChatModel model = GoogleGenAiChatModel.builder()
                .apiKey(llmKey)
                .modelName(modelename)
                .temperature(0.3)
                .logRequests(true)
                .logResponses(true)
                .build();

        // Création de l'assistant avec l'outil météo
        AssistantMeteo assistant =
                AiServices.builder(AssistantMeteo.class)
                        .chatModel(model)
                        .chatMemory(MessageWindowChatMemory.withMaxMessages(20))
                        .tools(new MeteoTool())
                        .build();

        conversationAvec(assistant);
    }

    private static void conversationAvec(AssistantMeteo assistant) {

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("==================================================");
                System.out.println("Posez votre question : ");

                String question = scanner.nextLine();

                if (question.isBlank()) {
                    continue;
                }

                System.out.println("==================================================");

                if ("fin".equalsIgnoreCase(question)) {
                    break;
                }

                String reponse = assistant.chat(question);

                System.out.println("Assistant : " + reponse);
                System.out.println("==================================================");
            }
        }
    }
}
