package com.nicks.dev.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data // create getter setter
@AllArgsConstructor // create an all argument constructor 
public class StudentDTO {

    private Long id;
    private String name;
    private String email;

}
