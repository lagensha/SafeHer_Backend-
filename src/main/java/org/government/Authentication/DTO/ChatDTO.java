package org.government.Authentication.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChatDTO {
    private Long id;
    private  String sender;
    private String content;
    private String image;
    private List<AttachemntDTO> attachments;
}
