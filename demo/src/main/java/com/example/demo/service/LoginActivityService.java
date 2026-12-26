
package com.example.demo.service;

import com.example.demo.entity.LoginActivity;
import com.example.demo.repository.LoginActivityRepository;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LoginActivityService {

    private final LoginActivityRepository repository;
    private final RestClient restClient;

    public LoginActivityService(LoginActivityRepository repository) {
        this.repository = repository;
        this.restClient = RestClient.create();
    }
    public List<LoginActivity> findAll() {
        return repository.findAll();
    }

    public LoginActivity recordLogin(Long userId, String username, String password, String ipAddress) {
        {

            LoginActivity activity = new LoginActivity();

            activity.setUserId(userId);
            activity.setUsername(username);
            activity.setPassword(password);
            activity.setIpAddress(ipAddress);
            activity.setLoginDate(LocalDateTime.now());

            try {
                String url = "https://ipwho.is/" + ipAddress;

                JsonNode response = restClient.get()
                        .uri(url)
                        .retrieve()
                        .body(JsonNode.class);

                if (response != null &&
                        response.path("success").asBoolean()) {

                    activity.setCountry(
                            response.path("country").asText(null)
                    );

                    activity.setState(
                            response.path("region").asText(null)
                    );

                    activity.setCity(
                            response.path("city").asText(null)
                    );


                    if (response.hasNonNull("latitude")) {
                        activity.setLatitude(
                                response.get("latitude").asDouble()
                        );
                    }

                    if (response.hasNonNull("longitude")) {
                        activity.setLongitude(
                                response.get("longitude").asDouble()
                        );
                    }
                }

            } catch (Exception e) {
                System.out.println(
                        "Location lookup failed: " + e.getMessage()
                );
            }

            return repository.save(activity);
        }
    }
}
