package com.estudoSub.app.empresta;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmprestasDto {
    private String emailEmprestador;
    private LocalDate dataEmprestação;
    private String avliadoEmail;
    private String comentarios;


}
