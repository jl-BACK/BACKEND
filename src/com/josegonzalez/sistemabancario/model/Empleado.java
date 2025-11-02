package com.josegonzalez.sistemabancario.model;

public class Empleado extends Usuario{


    public Empleado(String nombre, String apellido, int id, String email, String telefone, String password, String direccion) {
        super(nombre, apellido, id, email, telefone, password, direccion);
    }

    @Override
    public void mostrarInfo() {

    }
}
