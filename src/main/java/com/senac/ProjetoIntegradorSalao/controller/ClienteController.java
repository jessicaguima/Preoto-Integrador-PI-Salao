package com.senac.ProjetoIntegradorSalao.controller;

import com.senac.ProjetoIntegradorSalao.model.Agendamentos;
import com.senac.ProjetoIntegradorSalao.model.Cliente;
import com.senac.ProjetoIntegradorSalao.service.AgendamentosService;
import com.senac.ProjetoIntegradorSalao.service.ClienteService;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ClienteController {
    
    @Autowired
    ClienteService clienteService;
    
    @Autowired
    AgendamentosService agendamentosService;
    
    @GetMapping("/")
    public String home(Model model){
        model.addAttribute("css", "style-selecao");
        return "selecao";
    }
    @GetMapping("/selecao")
    public String selecao(Model model){
        model.addAttribute("css", "style-selecao");
        return "selecao";
    }
        
    /* Cliente */
    @GetMapping("/cadastroCliente")
    public String cadastro(Model model){        
        model.addAttribute("cliente", new Cliente());
        model.addAttribute("css", "style-cliente");
        return "cadastroCliente";
    }
    
    @PostMapping("/cadastroCliente")
    public String cadastrarCliente(@Valid @ModelAttribute Cliente cliente, BindingResult result, Model model){            
        if (result.hasErrors()) {
        model.addAttribute("css", "style-cliente");
        return "cadastroCliente";
        }
        clienteService.criar(cliente);
        return "redirect:listaCliente";
    }
    
    @GetMapping("listaCliente")
    public String listagem(Model model){
        model.addAttribute("listaClientes", clienteService.listarTodos());
        model.addAttribute("css", "style-lista");
        return "listaCliente";
    }
    
    @GetMapping("/atualizarCliente/{id}")
    public String atualizarCliente(@PathVariable(value = "id") Integer id, Model model) {
        Cliente cli = clienteService.buscarPorId(id);
        model.addAttribute("cliente", cli);
        model.addAttribute("css", "style-attC");
        return "atualizarCliente";
    }
    
    @PostMapping("/atualizarCliente")
    public String atualizarClientePost(@ModelAttribute Cliente cliente) {
        clienteService.atualizar(cliente.getId(), cliente);
        return "redirect:/listaCliente";        
    }
    
    @GetMapping("/excluir")
    public String excluir(Model model, @RequestParam String codigo){
        // receber o id do livro
        Integer idCliente = Integer.parseInt(codigo);
        agendamentosService.excluirTodosAgendamentosPorCliente(idCliente);
        clienteService.excluir(idCliente);
        return "redirect:/listaCliente";
    }
    
    /* Agendamentos */    
    @GetMapping("/agendamentos")
    public String agendamento(Model model, @RequestParam String codigo){        
        Integer idCliente = Integer.parseInt(codigo);
        Cliente registroEncontrado = clienteService.buscarPorId(idCliente);
        List<Agendamentos> AgendamentoEncontrado = new ArrayList<>();
        AgendamentoEncontrado = agendamentosService.listar(idCliente);        
        model.addAttribute("cliente", registroEncontrado);
        model.addAttribute("agendamentos", new Agendamentos());
        model.addAttribute("agendamento", AgendamentoEncontrado);
        model.addAttribute("css", "style-agendamento-detalhe");
        return "agendamentos";
    }
    
    @GetMapping("/novoAgendamento")
    public String novoAgendamento(@RequestParam String codigo, Model model) {        
        Integer idCliente = Integer.parseInt(codigo);
        Cliente cliente = clienteService.buscarPorId(idCliente);        
        model.addAttribute("cliente", cliente);
        model.addAttribute("agendamentos", new Agendamentos());
        model.addAttribute("css", "style-agendamento");
        return "novoAgendamento";
    }
    
    @PostMapping("/cadastroAgendamento")
    public String cadastroAgendamento(
            @Valid @ModelAttribute Agendamentos agendamentos,
            BindingResult result,
            @ModelAttribute Cliente cliente,
            Model model) {

        agendamentos.setCliente(cliente);

        if (result.hasErrors()) {
            model.addAttribute("cliente", cliente);
            model.addAttribute("css", "style-agendamento");
            return "novoAgendamento";
        }

        agendamentosService.criar(agendamentos);
        return "redirect:/listaCliente";
    }

    
    @GetMapping("/atualizarAgendamento/{id}")
    public String atualizarAgendamento(@PathVariable(value = "id") Integer id, Model model) {
        Agendamentos agen = agendamentosService.buscarPorId(id);
        model.addAttribute("agendamentos", agen);
        model.addAttribute("css", "style-attA");
        return "atualizarAgendamento";
    }
    
    @PostMapping("/atualizarAgendamento")
    public String atualizarAgendamentoPost(@ModelAttribute Agendamentos agendamentos) {
        agendamentosService.atualizar(agendamentos.getId(), agendamentos);
        return "redirect:/agendamentos?codigo=" + agendamentos.getCliente().getId();
    }
    
}
