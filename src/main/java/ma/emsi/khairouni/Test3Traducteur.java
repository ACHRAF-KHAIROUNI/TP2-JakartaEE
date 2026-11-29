package ma.emsi.khairouni;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.model.input.PromptTemplate;
import dev.langchain4j.model.input.Prompt;
import io.github.cdimascio.dotenv.Dotenv;

import java.util.Map;

public class Test3Traducteur {

    public static void main(String[] args) {

        Dotenv dotenv = Dotenv.load();
        String cle = dotenv.get("GEMINI_API_KEY");
        String modelename =  dotenv.get("MODELai");

        ChatModel modele = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName(modelename)
                .temperature(0.7)
                .build();



        PromptTemplate template1 = PromptTemplate.from(
                "Traduis le texte suivant en japonais : {{it}}"
        );

        Prompt prompt1 = template1.apply(
                "Je suis un etudiant."
        );

        String reponse1 = modele.chat(prompt1.text());

        System.out.println(reponse1);



        PromptTemplate template2 = PromptTemplate.from(
                "Traduis le texte suivant en {{langue}} : {{texte}}"
        );

        Prompt prompt2 = template2.apply(Map.of(
                "langue", "chinois",
                "texte", "Je le president du Club D innovation EMSI Rabat."
        ));

        String reponse2 = modele.chat(prompt2.text());

        System.out.println(reponse2);
    }
}