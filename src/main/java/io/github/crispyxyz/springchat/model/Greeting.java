package io.github.crispyxyz.springchat.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

@Getter
@Data
@AllArgsConstructor
public class Greeting {
    private String content;
}