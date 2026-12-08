package com.lucas.rpg_api.entities;

import jakarta.persistence.*;

@Entity
public class Personagem {

    protected Personagem() {
    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String nome;


    private int nivel;


    private int xp;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;



    public Personagem( String nome, int nivel, int xp, Usuario usuario) {
        this.nome = nome;
        this.nivel = nivel;
        this.xp = xp;
        this.usuario = usuario;
    }
    public Usuario getUsuario() {
        return usuario;
    }
    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getXp() {
        return xp;
    }

    public void setXp(int xp) {
        this.xp = xp;
    }
}
