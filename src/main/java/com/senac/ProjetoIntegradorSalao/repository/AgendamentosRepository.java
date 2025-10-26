package com.senac.ProjetoIntegradorSalao.repository;

import com.senac.ProjetoIntegradorSalao.model.Agendamentos;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AgendamentosRepository extends JpaRepository<Agendamentos, Integer> {
    
    List<Agendamentos> findByClienteId(Integer id);
}
