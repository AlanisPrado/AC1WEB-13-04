/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.example.demo.SuporteService;

import com.example.demo.Suporte.Suporte;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * @author aluno
 */

@Service
public class SuporteService {

    private List<Suporte> lista = new ArrayList<>();
    private int idCounter = 1;

    public Suporte cadastrar(Suporte suporte) {
        suporte.setId(idCounter++);
        suporte.setStatus("ABERTO");
        lista.add(suporte);
        return suporte;
    }

    public List<Suporte> listar() {
        return lista;
    }

    public Optional<Suporte> buscar(int id) {
        return lista.stream().filter(s -> s.getId() == id).findFirst();
    }

    public Suporte atualizar(int id, Suporte novo) {
        Optional<Suporte> suporte = buscar(id);

        if (suporte.isPresent()) {
            Suporte s = suporte.get();
            s.setSolicitante(novo.getSolicitante());
            s.setEquipamento(novo.getEquipamento());
            s.setDescricao(novo.getDescricao());
            s.setDataAbertura(novo.getDataAbertura());
            s.setPrioridade(novo.getPrioridade());
            s.setStatus(novo.getStatus());
            return s;
        }
        return null;
    }

    public boolean remover(int id) {
        return lista.removeIf(s -> s.getId() == id);
    }

    public Suporte cancelar(int id) {
        Optional<Suporte> suporte = buscar(id);
        if (suporte.isPresent()) {
            Suporte s = suporte.get();
            s.setStatus("FECHADO");
            return s;
        }
        return null;
    }

    public List<Suporte> abertos() {
        return lista.stream()
                .filter(s -> s.getStatus().equals("ABERTO"))
                .collect(Collectors.toList());
    }

    public List<Suporte> porSolicitante(String solicitante) {
        return lista.stream()
                .filter(s -> s.getSolicitante().equalsIgnoreCase(solicitante))
                .collect(Collectors.toList());
    }

    public List<Suporte> porEquipamento(String equipamento) {
        return lista.stream()
                .filter(s -> s.getEquipamento().equalsIgnoreCase(equipamento))
                .collect(Collectors.toList());
    }

    public List<Suporte> porPrioridade() {
        return lista.stream()
                .filter(s -> s.getStatus().equals("ABERTO"))
                .sorted((a, b) -> b.getPrioridade() - a.getPrioridade())
                .collect(Collectors.toList());
    }
}