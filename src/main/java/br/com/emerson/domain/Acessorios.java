package br.com.emerson.domain;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "TB_ACESSORIOS")
public class Acessorios {

    @Id
    @GeneratedValue(strategy= GenerationType.SEQUENCE, generator="acessorios_seq")
    @SequenceGenerator(name="acessorios_seq", sequenceName="sq_acessorios", initialValue = 1, allocationSize = 1)
    private Long id;

    @Column(name = "NOME", length = 50, nullable = false)
    private String nome;



    @ManyToMany
    @JoinTable(
            name = "TB_CARRO_ACESSORIO",
            joinColumns = { @JoinColumn(name = "id_acessorio_fk") },
            inverseJoinColumns = { @JoinColumn(name = "id_carro_fk") }
    )
    private List<Carro> carros;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Carro> getCarros() {
        return carros;
    }

    public void setCarros(List<Carro> carros) {
        this.carros = carros;
    }
}
