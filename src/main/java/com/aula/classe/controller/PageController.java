package com.aula.classe.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.aula.classe.model.Produto;

@Controller
public class PageController {

    @GetMapping("/produto")
    public String produto(Model model) {
        Produto produto = new Produto("Teclado", 120.0, 5);

        model.addAttribute("produto", produto);
        return "produto";

    }

    @GetMapping("/cadastro")
    public String cadastro() {
        return "cadastro";
    }

    @PostMapping("/produto")
    public String produto(@RequestParam String nome,
            @RequestParam double preco,
            @RequestParam int quantidade,
            Model model) {
        Produto produto = new Produto(nome, preco, quantidade);
        model.addAttribute("produto", produto);
        return "produto";
    }

    @GetMapping("/lista_de_produtos")
    public String listaDeProdutos(Model model) {
        List<Produto> produtos = new ArrayList<>();

        produtos.add(new Produto("Teclado", 120.0, 5));
        produtos.add(new Produto("Mouse", 80.0, 10));
        produtos.add(new Produto("Monitor", 900.0, 2));

        model.addAttribute("produtos", produtos);

        return "lista_de_produtos";
    }

}
