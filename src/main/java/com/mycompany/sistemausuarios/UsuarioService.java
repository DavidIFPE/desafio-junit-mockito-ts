package com.mycompany.sistemausuarios;
/**
 *
 * @author David
 */
public class UsuarioService {
    
    private UsuarioRepository repository;
    
    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }
    
    public void cadastrar(Usuario usuario) {  

        if (usuario.getNome() == null || usuario.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }
        
        if (usuario.getEmail() == null || usuario.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Email não pode ser vazio");
        }
        
        if (usuario.getCpf() == null || usuario.getCpf().trim().isEmpty()) {
            throw new IllegalArgumentException("CPF não pode ser vazio");
        }
        
        if (usuario.getEndereco() == null || usuario.getEndereco().trim().isEmpty()) {
            throw new IllegalArgumentException("Endereço não pode ser vazio");
        }
        
        if (usuario.getSenha() == null || usuario.getSenha().trim().isEmpty()) {
            throw new IllegalArgumentException("Senha não pode ser vazia");
        }
        
        if (usuario.getCpf().length() != 11) {
            throw new IllegalArgumentException("CPF deve ter 11 dígitos");
        }
        
        if (usuario.getSenha().length() < 8) {
            throw new IllegalArgumentException("Senha deve ter no mínimo 8 caracteres");
        }
        
        if (repository.existePorEmail(usuario.getEmail())) {
            throw new IllegalArgumentException("Email já cadastrado");
        }
        
        if (repository.existePorCpf(usuario.getCpf())) {
            throw new IllegalArgumentException("CPF já cadastrado");
        }
        
        repository.salvar(usuario);
    }
    
    public void deletar(String cpf) {  

        if (!repository.existePorCpf(cpf)) {
            throw new IllegalArgumentException("Usuário não encontrado");
        }
        

        repository.deletarPorCpf(cpf);
    }
}