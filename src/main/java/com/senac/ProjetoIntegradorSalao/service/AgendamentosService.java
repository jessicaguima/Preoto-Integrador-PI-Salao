package com.senac.ProjetoIntegradorSalao.service;

import com.senac.ProjetoIntegradorSalao.model.Agendamentos;
import com.senac.ProjetoIntegradorSalao.repository.AgendamentosRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AgendamentosService {
    
    @Autowired
    AgendamentosRepository agendamentosRepository;
    
    public Agendamentos criar(Agendamentos agen){
        agen.setId(null);
        agendamentosRepository.save(agen);
        return agen;
    }
    
    public List<Agendamentos> listar(Integer id){
        return agendamentosRepository.findByClienteId(id);
    }
    
    public Agendamentos buscarPorId(Integer id){
        return agendamentosRepository.findById(id).orElseThrow();
    }
    
    public Agendamentos atualizar(Integer id, Agendamentos agenEnviado){
        Agendamentos agenEncontrado = buscarPorId(id);
        agenEncontrado.setTipo(agenEnviado.getTipo());
        agenEncontrado.setData(agenEnviado.getData());
        agenEncontrado.setHora(agenEnviado.getHora());
        agendamentosRepository.save(agenEncontrado);
        return agenEncontrado;
    }    
    
    public void excluirAgendamento(Integer idAgendamentos){
        Agendamentos agenEncontrado = agendamentosRepository.findById(idAgendamentos).orElseThrow();
        agendamentosRepository.deleteById(agenEncontrado.getId());
    }
    
    public void excluirTodosAgendamentosPorCliente(Integer idCliente){
        for(Agendamentos reg : listar(idCliente)){
            excluirAgendamento(reg.getId());
        }
    }
                
}
