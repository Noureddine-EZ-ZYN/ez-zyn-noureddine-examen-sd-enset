
package net.noureddine.chatbotservice.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder) {

        return builder
                .defaultSystem("""
                    Tu es un assistant bancaire intelligent.
                    Tu aides les utilisateurs à consulter leurs bénéficiaires
                    et leurs virements.

                    Réponds toujours en français de manière claire,
                    professionnelle et concise.

                    N'invente jamais des informations bancaires.
                    Utilise les outils disponibles pour consulter les données.
                    """)
                .build();
    }
}
