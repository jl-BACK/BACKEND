package com.josegonzalez.sistemabancario.model;

public abstract class Usuario {
    private String nombre;
    private String apellido;
    private int id;
    private String email;
    private String telefone;
    private String password;
    private String Direccion;

    public abstract void mostrarInfo();

    public Usuario(String nombre, String apellido, int id, String email, String telefone, String password, String direccion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.id = id;
        this.email = email;
        this.telefone = telefone;
        this.password = password;
        Direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getTelefone() {
        return telefone;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getDireccion() {
        return Direccion;
    }
    public void setDireccion(String direccion) {
        Direccion = direccion;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", id=" + id +
                ", email='" + email + '\'' +
                ", telefone='" + telefone + '\'' +
                ", password='" + password + '\'' +
                ", Direccion='" + Direccion + '\'' +
                '}';
    }
}
