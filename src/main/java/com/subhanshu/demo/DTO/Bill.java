package com.subhanshu.demo.DTO;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Getter
@Setter
public class Bill {

    private double baseCharge;
    private double dataCharge;
    private double callCharge;
    private double smsCharge;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "#0.00")
    private double total;
}
