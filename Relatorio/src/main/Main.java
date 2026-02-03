package main;

import java.time.LocalDate;
import model.User;
import service.RelatorioService;

public class Main {
    public static void main(String[] args) {

        User u1 = new User("João", "123");
        User u2 = new User("Maria", "456");

        RelatorioService service = new RelatorioService();

        System.out.println(service.salvarRelatorio(u1, "Atendimento na produção"));
        System.out.println(service.salvarRelatorio(u1, "Outro relatório")); // false
        System.out.println(service.salvarRelatorio(u2, "Manutenção de impressora"));

        System.out.println("\nRelatórios de hoje:");
        service.listarPorData(LocalDate.now())
                .forEach(r -> System.out.println(
                        r.getAutor().getNome() + ": " + r.getTexto()
                ));
    }
}

