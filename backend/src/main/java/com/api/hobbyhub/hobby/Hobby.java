package com.api.hobbyhub.hobby;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.*;

//Cria a entidade Hobby e mapeia para a tabela "hobbies" no banco de dados
@Entity
@Table(name = "hobbies")
public class Hobby {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false, length = 20)
    private Frequency frequency;

    @Column(length = 500)
    private String descricao;

    // Construtor protegido para uso do JPA
    protected Hobby() {
    }

    public Hobby(String name, Frequency frequency, String descricao) {
        this.name = name;
        this.frequency = frequency;
        this.descricao = descricao;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public Frequency getFrequency() { return frequency; }
    public String getDescricao() { return descricao; }
}
