/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.entities;

import java.util.Objects;

/**
 *
 * @author izabe
 */
public class Autor {
    private String nome;
    private String cidadeNatal;

    public Autor(String nome, String cidadeNatal) {
        this.nome = nome;
        this.cidadeNatal = cidadeNatal;
    }

    public Autor() {
         this.nome = "";
        this.cidadeNatal = "";
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCidadeNatal() {
        return cidadeNatal;
    }

    public void setCidadeNatal(String cidadeNatal) {
        this.cidadeNatal = cidadeNatal;
    }

    @Override
    public String toString() {
        return "Livro{" + "nome=" + nome + ", cidadeNatal=" + cidadeNatal + '}';
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 97 * hash + Objects.hashCode(this.nome);
        hash = 97 * hash + Objects.hashCode(this.cidadeNatal);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Autor other = (Autor) obj;
        if (!Objects.equals(this.nome, other.nome)) {
            return false;
        }
        return Objects.equals(this.cidadeNatal, other.cidadeNatal);
    }
    
    
}
