package com.comarch.szkolenia.rest.client;

import com.comarch.szkolenia.rest.client.model.Client;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RestClient {
    private final RestTemplate restTemplate = new RestTemplate();

    public Client sendRestRequest(String name, String surname, int age,
                                  String header1, String header2, Client client) {

        String uri3 = "http://localhost:8080/test3/{name}/{surname}";

        Map<String, String> pathVariables = new HashMap<>();
        pathVariables.put("name", name);
        pathVariables.put("surname", surname);

        UriComponents uriComponents = UriComponentsBuilder.fromHttpUrl(uri3)
                .queryParam("wiek", age)
                .build();

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add("h1", header1);
        httpHeaders.add("h2", header2);

        HttpEntity<Client> request = new HttpEntity<>(client, httpHeaders);

        ResponseEntity<Client> response = restTemplate.exchange(
                uriComponents.toUriString(),
                HttpMethod.POST,
                request,
                Client.class,
                pathVariables);

        System.out.println(response.getStatusCode().value());
        System.out.println(response.getBody());

        HttpHeaders headers = response.getHeaders();
        for (Map.Entry<String, List<String>> header : headers.entrySet()) {
            System.out.println(header.getKey() + " : " + header.getValue());
        }


        return response.getBody();
    }
}
