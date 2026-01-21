/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.sistemausuarios;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.mycompany.sistemausuarios.UsuarioService;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
/**
 *
 * @author David
 */
@ExtendWith(MockitoExtension.class)
public class UsuarioServiceTest {
    
    @Mock
    private UsuarioRepository repository;
    
    @InjectMocks
    private UsuarioService service;
    
    @Test
    public void deveCadastrarUsuarioSucesso() {
        when(repository.existePorEmail(anyString())).thenReturn(false);
        when(repository.existePorCpf(anyString())).thenReturn(false);
        
        Usuario usuario = new Usuario(
            "David Esdras", 
            "david@email.com", 
            "12345678901", 
            "Rua dos Doidos, 123", 
            "12345678"
        );

        service.cadastrar(usuario);
        
        verify(repository, times(1)).salvar(usuario);
    }
    
    @Test
    public void naoDeveCadastrarNomeVazio() {
        Usuario usuario = new Usuario(
            "", 
            "david@email.com", 
            "12345678901", 
            "Rua dos Doidos, 123", 
            "12345678"
        );
        
        assertThrows(IllegalArgumentException.class, () -> service.cadastrar(usuario));
        
        verify(repository, never()).salvar(any());
    }
    
    @Test
    public void naoDeveCadastrarEmailDuplicado() {
        when(repository.existePorEmail("david@email.com")).thenReturn(true);
        
        Usuario usuario = new Usuario(
            "David Esdras", 
            "david@email.com", 
            "12345678901", 
            "Rua dos Doidos, 123", 
            "12345678"
        );
        
        assertThrows(IllegalArgumentException.class, () -> service.cadastrar(usuario));
        
        verify(repository, never()).salvar(any());
    }
    
    @Test
    public void naoDeveCadastrarCpfDuplicado() {
        when(repository.existePorEmail(anyString())).thenReturn(false);
        when(repository.existePorCpf("12345678901")).thenReturn(true);
        
        Usuario usuario = new Usuario(
            "David Esdras", 
            "david@email.com", 
            "12345678901", 
            "Rua dos Doidos, 123", 
            "12345678"
        );
        
        assertThrows(IllegalArgumentException.class, () -> service.cadastrar(usuario));
        
        verify(repository, never()).salvar(any());
    }
    
    @Test
    public void naoDeveCadastrarCpfInvalido() {
        Usuario usuario = new Usuario(
            "David Esdras", 
            "david@email.com", 
            "1234567890", 
            "Rua dos Doidos, 123", 
            "12345678"
        );
        
        assertThrows(IllegalArgumentException.class, () -> service.cadastrar(usuario));
        
        verify(repository, never()).salvar(any());
    }
    
    @Test
    public void naoDeveCadastrarSenhaFraca() {
        Usuario usuario = new Usuario(
            "David Esdras", 
            "david@email.com", 
            "12345678901", 
            "Rua dos Doidos, 123", 
            "1234"
        );
        
        assertThrows(IllegalArgumentException.class, () -> service.cadastrar(usuario));
        
        verify(repository, never()).salvar(any());
    }
    
    @Test
    public void naoDeveCadastrarEnderecoVazio() {
        Usuario usuario = new Usuario(
            "David Esdras", 
            "david@email.com", 
            "12345678901", 
            "", 
            "12345678"
        );
        
        assertThrows(IllegalArgumentException.class, () -> service.cadastrar(usuario));
        
        verify(repository, never()).salvar(any());
    }
    
    @Test
    public void deveDeletarUsuarioesso() {
        when(repository.existePorCpf("12345678901")).thenReturn(true);
        service.deletar("12345678901");
        verify(repository, times(1)).deletarPorCpf("12345678901");
    }
    
    @Test
    public void naoDeveDeletarUsuarioInexistente() {
        when(repository.existePorCpf("00000000000")).thenReturn(false);
        assertThrows(IllegalArgumentException.class, () -> service.deletar("00000000000"));
        verify(repository, never()).deletarPorCpf(any());
    }
}
