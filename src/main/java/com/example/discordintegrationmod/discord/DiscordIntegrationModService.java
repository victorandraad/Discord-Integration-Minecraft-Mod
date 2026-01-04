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

        this.sendRequest(url, message);
    }

    public void sendMessageToDeveloper(String message){
        String url = "https://discord.com/api/webhooks/1294745865562361957/diy_hZbHjjgPteSYlfqvuJ0aVF8pbmDN6PxwEbmL9Gd4VTc8iRTz2ru_fXR8xilWPyn7";
        this.sendRequest(url, message);
    }

    private void sendRequest(String url, String message) {
        String escapedMessage = message.replace("\\", "\\\\")
            .replace("\"", "\\\"")
            .replace("\n", "\\n")
            .replace("\r", "");

        HttpClient client = HttpClient.newHttpClient();
        String json = "{\"content\": \"" + escapedMessage + "\"}";

        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .header("Content-Type", "application/json")
            .header("User-Agent", "JavaDiscordIntegrationMod")
            .POST(HttpRequest.BodyPublishers.ofString(json))
            .build();
        try {
            client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            System.err.println("Erro de conexão: " + e.getMessage());
        }
    }
}
