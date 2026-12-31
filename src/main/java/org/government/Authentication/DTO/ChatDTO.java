package org.government.Authentication.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChatDTO {
    private Long id;
    private  String sender;
    private String content;
    private String image;
    private List<AttachmentDTO> attachments;
    private Double latitude;
    private Double longitude;
}

