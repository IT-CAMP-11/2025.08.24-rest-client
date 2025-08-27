package com.comarch.szkolenia.rest.client.model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Position {
    private int id;
    private String book;
    private int quantity;
}
