package dto;

import lombok.*;

@ToString
@AllArgsConstructor
@Builder
@NoArgsConstructor
@Setter
@Getter

public class CarsDto {
    CarDto[] cars;
}
