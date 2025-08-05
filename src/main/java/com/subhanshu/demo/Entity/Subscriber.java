package com.subhanshu.demo.Entity;


import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name ="subscriber")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Subscriber {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    private String name;
    @Email(message = "please provide a valid email")
    private String email;

    @ManyToOne
    @Valid
    private Plan plan;
}
