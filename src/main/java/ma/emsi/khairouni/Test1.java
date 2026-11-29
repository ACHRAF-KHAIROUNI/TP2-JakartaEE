package ma.emsi.khairouni;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import io.github.cdimascio.dotenv.Dotenv;

public class Test1 {

    public static void main(String[] args) {

        Dotenv dotenv = Dotenv.load();
        String cle = dotenv.get("GEMINI_API_KEY");
        String modelename =  dotenv.get("MODELai");

        ChatModel modele = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName(modelename)
                .temperature(0.7)
                .build();


        String reponse1 = modele.chat("Quelle est la planète la plus proche du Soleil ?");

        System.out.println(reponse1);



        String reponse2 = modele.chat("Quelle heure est-il actuellement ?");

        System.out.println(reponse2);



        String reponse3 = modele.chat("Bonjour, je m'appelle ACHRAF KHAIROUNI");
        System.out.println(reponse3);

        String reponse4 = modele.chat("Quel est mon nom ?");
        System.out.println(reponse4);


    }
}