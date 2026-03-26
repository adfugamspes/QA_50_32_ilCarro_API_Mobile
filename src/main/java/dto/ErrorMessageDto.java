package dto;

import lombok.*;

@ToString
@AllArgsConstructor
@Builder
@NoArgsConstructor
@Setter
@Getter

public class ErrorMessageDto {
    private String timestamp;
    private int status;
    private String error;
    private Object message;
    private String path;
}
