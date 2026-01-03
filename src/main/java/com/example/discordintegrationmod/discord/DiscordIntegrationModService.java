package com.example.discordintegrationmod.discord;

import com.example.discordintegrationmod.Config;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class DiscordIntegrationModService{
    public void sendMessage(String message){
        String url = Config.WEBHOOK_URL.get();

        if (url.isEmpty()) {
            System.out.println("Webhook não configurado. Use /discord setWebhook <url>");
            return;
        }

        HttpClient client = HttpClient.newHttpClient();
        String json = "{\"content\": \"" + message + "\"}";

        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(json))
            .build();
        try{
            client.send(request, HttpResponse.BodyHandlers.ofString());
        }catch (Exception e){
            //
        }
    }
}
