package com.devsuperior.worker.entities;

import jakarta.persistence.*;

import java.util.Objects;

@Entity //: diz que essa classe vira uma tabela no banco.
@Table(name = "tb_department") //: define o nome da tabela.
public class Department {

    @Id //: marca o id como chave primária.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; //chave primária, gerada pelo banco.
    private String name; //: o banco gera o número sozinho (1, 2, 3...).

    public Department() {
    }


    public Department(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Department that = (Department) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

}
