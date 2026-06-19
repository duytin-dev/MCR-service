package com.iTech.accountservice.dto;

import lombok.*;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
@NoArgsConstructor
public class MessageDTO {
    @NonNull
    private String from;
    @NonNull
    private String to;
    private String toName;
    private String subject;
    private String content;
}
