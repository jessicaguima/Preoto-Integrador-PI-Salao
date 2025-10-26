package com.senac.ProjetoIntegradorSalao.service;

import com.senac.ProjetoIntegradorSalao.model.Cliente;
import com.senac.ProjetoIntegradorSalao.repository.ClienteRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {
    
    @Autowired
    ClienteRepository clienteRepository;
    
    public Cliente criar(Cliente clie){
        clie.setId(null);
        clienteRepository.save(clie);
        return clie;
    }
    
    public List<Cliente> listarTodos(){
        return clienteRepository.findAll();
    }
    
    public Cliente buscarPorId(Integer id){
        return clienteRepository.findById(id).orElseThrow();
    }
    
    public void excluir(Integer id){
        Cliente clienteEncontrado = buscarPorId(id);
        clienteRepository.deleteById(clienteEncontrado.getId());
    }
    
    public Cliente atualizar(Integer id, Cliente clienteEnviado){
        Cliente clienteEncontrado = buscarPorId(id);
        clienteEncontrado.setNome(clienteEnviado.getNome());
        clienteEncontrado.setIdade(clienteEnviado.getIdade());
        clienteEncontrado.setTelefone(clienteEnviado.getTelefone());        
        clienteRepository.save(clienteEncontrado);
        return clienteEncontrado;
    }
}
