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

public class App {
    public static void main(String[] args) {
        RestTemplate restTemplate = new RestTemplate();

        /*************************** GET - pobieranie zasobu ***************************/
        /*String uri = "http://localhost:8080/rest/api/v1/user/2";
        User user = restTemplate.getForObject(uri, User.class);

        System.out.println(user);*/

        /*********************** POST - tworzenie zasobu ********************************/

        /*String uri2 = "http://localhost:8080/rest/api/v1/user";
        User user2 = new User();
        user2.setName("Jacek");
        user2.setSurname("Placek");
        user2.setAge(38);
        user2.setLogin("jacek1");
        user2.setPassword("jacek123");

        User response = restTemplate.postForObject(uri2, user2, User.class);

        System.out.println(response);*/

        /********************** EXCHANGE - bardziej rozbudowane operacje na zasobie ****************/

        String uri3 = "http://localhost:8080/test3/{name}/{surname}";

        Map<String, String> pathVariables = new HashMap<>();
        pathVariables.put("name", "Janusz");
        pathVariables.put("surname", "Kowalski");

        UriComponents uriComponents = UriComponentsBuilder.fromHttpUrl(uri3)
                .queryParam("wiek", 30)
                .build();

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add("h1", "value1");
        httpHeaders.add("h2", "value2");

        Client client = new Client("Janusz", "Kowalski", 30);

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

        RestClient restClient = new RestClient();
        Client client2 = restClient.sendRestRequest("Janusz", "Kowalski", 30,
                "h1value", "h2value", client);
    }
}
