package com.comarch.szkolenia.rest.client.model;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Order {
    private int id;
    private String city;
    private String street;
    private String no;
    private String postCode;
    private String phoneNumber;
    private String positions;
    private LocalDateTime date;
    private double price;
}

