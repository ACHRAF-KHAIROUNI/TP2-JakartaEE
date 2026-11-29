package ma.emsi.khairouni;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.output.TokenUsage;
import io.github.cdimascio.dotenv.Dotenv;

public class Test2Couts {

    public static void main(String[] args) {

        Dotenv dotenv = Dotenv.load();
        String cle = dotenv.get("GEMINI_API_KEY");
        String modelename =  dotenv.get("MODELai");

        ChatModel modele = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName(modelename)
                .temperature(0.7)
                .build();

        UserMessage message = UserMessage.from(
                "Quelle est la planète la plus proche du Soleil ?"
        );

        ChatResponse reponse = modele.chat(message);

        String texteReponse = reponse.aiMessage().text();
        System.out.println(texteReponse);

        TokenUsage usage = reponse.tokenUsage();

        int totalTokens = usage.totalTokenCount();
        int inputTokens = usage.inputTokenCount();
        int outputTokens = usage.outputTokenCount();

        System.out.println("Input tokens : " + inputTokens);
        System.out.println("Output tokens : " + outputTokens);
        System.out.println("Total tokens : " + totalTokens);

        double prixInput = 0.30;
        double prixOutput = 2.50;

        double cout = (inputTokens * prixInput
                + outputTokens * prixOutput) / 1_000_000;

        System.out.printf("Coût de la requête : %.8f $%n", cout);

        double nombreRequetes = 1.0 / cout;

        System.out.println("Nombre de requêtes pour 1 dollar : "
                + (long) Math.ceil(nombreRequetes));
    }
}
