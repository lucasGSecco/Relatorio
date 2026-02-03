package service;

import model.Relatorio;
import model.User;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RelatorioService {

    private List<Relatorio> relatorios = new ArrayList<>();

    // Salva um relatório (1 por usuário por dia)
    public boolean salvarRelatorio(User autor, String texto) {

        LocalDate hoje = LocalDate.now();

        // Verifica se o usuário já escreveu hoje
        for (Relatorio r : relatorios) {
            if (r.getAutor().getId() == autor.getId()
                    && r.getData().equals(hoje)) {
                return false; // já existe relatório hoje
            }
        }

        Relatorio relatorio = new Relatorio(autor, hoje, texto);
        relatorios.add(relatorio);
        return true;
    }

    // Lista relatórios por data
    public List<Relatorio> listarPorData(LocalDate data) {

        List<Relatorio> resultado = new ArrayList<>();

        for (Relatorio r : relatorios) {
            if (r.getData().equals(data)) {
                resultado.add(r);
            }
        }

        return resultado;
    }
}
