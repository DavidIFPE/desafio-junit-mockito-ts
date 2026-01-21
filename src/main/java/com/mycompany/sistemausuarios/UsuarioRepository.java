/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemausuarios;
import com.mycompany.sistemausuarios.*;

/**
 *
 * @author David
 */
public interface UsuarioRepository {
    
    void salvar(Usuario usuario);
    void deletarPorCpf(String cpf);
    boolean existePorEmail(String email);
    boolean existePorCpf(String cpf);
    
}
