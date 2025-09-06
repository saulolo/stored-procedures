package org.educatiom.models;

public class Persona {
    private int id;
    private String usuario;
    private String contrasena;

    public Persona(int id, String usuario, String contrasena) {
        this.id = id;
        this.usuario = usuario;
        this.contrasena = contrasena;
    }

    public int getId() { return id; }
    public String getUsuario() { return usuario; }
    public String getContrasena() { return contrasena; }

    @Override
    public String toString() {
        return String.format("%-4d | %-7s | %s", id, usuario, contrasena);
    }
}