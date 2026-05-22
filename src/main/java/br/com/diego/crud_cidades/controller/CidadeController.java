package br.com.diego.crud_cidades.controller;

import br.com.diego.crud_cidades.model.Cidade;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Diego Rochel
 */

@Controller
public class CidadeController {

    private List<Cidade> cidades =  new ArrayList<>();

    public CidadeController() {
        cidades.add(new Cidade(1, "Sorocaba", "SP"));
        cidades.add(new Cidade(2, "Natal", "RN"));

    }

    @GetMapping("/")
    public String listar(Model model) {

        model.addAttribute("listaCidades", cidades);

        return "crud";

    }

    @PostMapping("/cadastrar")
    public String cadastrar(
            @RequestParam String nome,
            @RequestParam String estado

        ) {

        cidades.add(new Cidade(cidades.size()+1, nome, estado));

        return "redirect:/";
        }

    @PostMapping("/excluir")
    public String excluir(@RequestParam Integer id) {
        cidades.removeIf(cidade -> cidade.getId().equals(id));

        return "redirect:/";
    }

    @GetMapping("/editar/{id}")
    public String abrirEdicao(
            @PathVariable Integer id,
            Model model

    ) {
        Cidade cidadeEncontrada = null;
        for (Cidade cidade : cidades) {
            if (cidade.getId().equals(id)) {
                cidadeEncontrada = cidade;
                break;
            }

        }


        model.addAttribute("cidade", cidadeEncontrada);
        return "editar";

    }

    @PostMapping("/atualizar")
    public String atualizar(
            @RequestParam Integer id,
            @RequestParam String nome,
            @RequestParam String estado
    ){
        for (Cidade cidade : cidades){
            if (cidade.getId().equals(id)){
                cidade.setNome(nome);
                cidade.setEstado(estado);

                break;
            }

        }

        return "redirect:/";
    }



}



