package br.com.domus.app.service.usuario;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.domus.app.model.usuario.Usuario;
import br.com.domus.app.repository.usuario.UsuarioRepository;
import br.com.domus.app.service.excecoes.RegraNegocio;
import jakarta.transaction.Transactional;

@Service
public class UsuarioService {
    
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuario){
        this.usuarioRepository = usuario;
    }

    public Usuario criar(Usuario usuario){
        if(usuarioRepository.existsByEmail(usuario.getEmail())){
            throw new RegraNegocio("Email já está em uso");
        }

        return usuarioRepository.save(usuario);
    }

    public List<Usuario> listar(){
        return usuarioRepository.findAll();
    }

    public Usuario listarPorId(Long id){
        return usuarioRepository.findById(id).orElseThrow(() -> new RegraNegocio("Usuário não encontrado.")
        );
    }

    @Transactional
    public Usuario atualizar(Long id, Usuario novo){
        Usuario usuario = usuarioRepository.findById(id).orElseThrow( () -> new RegraNegocio("Usuário não encontrado."));

        if(novo.getEmail().equals(usuario.getEmail()) || usuarioRepository.existsByEmail(novo.getEmail())){
            throw new RegraNegocio("Email já está em uso");
        }

        if(novo.getSenha().isEmpty() || novo.getNome().isEmpty() || novo.getEmail().isEmpty()) {
            throw new RegraNegocio("Existem campos vazios");
        }

        usuario.setEmail(novo.getEmail());
        usuario.setNome(novo.getNome());
        usuario.setSenha(novo.getSenha());
        return usuario;
    }

    public void deletar(Long id){
        Usuario usuario = usuarioRepository.findById(id).orElseThrow( () -> new RegraNegocio("Usuário não encontrado"));

        usuarioRepository.delete(usuario);
    }


}
