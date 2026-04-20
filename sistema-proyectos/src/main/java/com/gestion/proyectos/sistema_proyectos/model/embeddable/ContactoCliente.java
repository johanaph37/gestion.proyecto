package com.gestion.proyectos.sistema_proyectos.model.embeddable;

import jakarta.persistence.Embeddable;

@Embeddable
public class ContactoCliente {

    private String nombreRepresentante;
    private String emailContacto;
    private String telefono;

    public ContactoCliente() {
    }

    public String getNombreRepresentante() {
        return nombreRepresentante;
    }

    public void setNombreRepresentante(String nombreRepresentante) {
        this.nombreRepresentante = nombreRepresentante;
    }

    public String getEmailContacto() {
        return emailContacto;
    }

    public void setEmailContacto(String emailContacto) {
        this.emailContacto = emailContacto;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
