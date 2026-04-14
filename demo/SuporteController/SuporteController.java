/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.example.demo.SuporteController;

import com.example.demo.Suporte.Suporte;
import com.example.demo.SuporteService.SuporteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * @author aluno
 */

@RestController
@RequestMapping("/chamados")
public class SuporteController {

    @Autowired
    private SuporteService service;

    @PostMapping("/cadastrar")
    public Suporte cadastrar(@RequestBody Suporte suporte) {
        return service.cadastrar(suporte);
    }

    @GetMapping("/listar")
    public List<Suporte> listar() {
        return service.listar();
    }

    @GetMapping("/buscar/{id}")
    public Suporte buscar(@PathVariable int id) {
        return service.buscar(id).orElse(null);
    }

    @PutMapping("/atualizar/{id}")
    public Suporte atualizar(@PathVariable int id, @RequestBody Suporte suporte) {
        return service.atualizar(id, suporte);
    }

    @DeleteMapping("/remover/{id}")
    public String remover(@PathVariable int id) {
        return service.remover(id) ? "Removido" : "Não encontrado";
    }

    @PatchMapping("/cancelar/{id}")
    public Suporte cancelar(@PathVariable int id) {
        return service.cancelar(id);
    }

    @GetMapping("/abertos")
    public List<Suporte> abertos() {
        return service.abertos();
    }

    @GetMapping("/solicitante/{solicitante}")
    public List<Suporte> porSolicitante(@PathVariable String solicitante) {
        return service.porSolicitante(solicitante);
    }

    @GetMapping("/equipamento/{equipamento}")
    public List<Suporte> porEquipamento(@PathVariable String equipamento) {
        return service.porEquipamento(equipamento);
    }

    @GetMapping("/prioridade")
    public List<Suporte> porPrioridade() {
        return service.porPrioridade();
    }
}