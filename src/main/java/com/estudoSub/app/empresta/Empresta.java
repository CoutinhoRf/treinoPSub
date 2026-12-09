package com.estudoSub.app.empresta;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;


@Entity
@Getter
@Setter
public class Empresta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String emailEmprestador;
    private String avliadoEmail;
    private String comentarios;
    private LocalDate dataEmprestação;

    public static Empresta fromDto(EmprestasDto dto) {
        Empresta jogo = new Empresta();
        jogo.setEmailEmprestador(dto.getEmailEmprestador());
        jogo.setAvliadoEmail(dto.getAvliadoEmail());
        jogo.setComentarios(dto.getComentarios());
        jogo.setDataEmprestação(dto.getDataEmprestação());
        return jogo;
    }
}
