package ex03;

import static spark.Spark.*;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {
        port(4567);
        ProdutoService service = new ProdutoService();
        String pagina;
        try (var arquivo = Main.class.getResourceAsStream("/public/index.html")) {
            if (arquivo == null) {
                throw new IllegalStateException("Formulario nao encontrado.");
            }
            pagina = new String(arquivo.readAllBytes(), StandardCharsets.UTF_8);
        } catch (java.io.IOException e) {
            throw new IllegalStateException(e);
        }

        get("/", (req, res) -> {
            res.type("text/html; charset=UTF-8");
            StringBuilder linhas = new StringBuilder();
            for (Produto p : service.listar()) {
                linhas.append("<tr><td>").append(p.getId())
                      .append("</td><td>").append(escapar(p.getNome()))
                      .append("</td><td>").append(p.getPreco()).append("</td></tr>");
            }
            return pagina.replace("<!-- PRODUTOS -->", linhas.toString());
        });

        post("/inserir", (req, res) -> {
            service.inserir(req.queryParams("nome"), numero(req.queryParams("preco")));
            res.redirect("/", 303);
            return "";
        });

        post("/atualizar", (req, res) -> {
            boolean ok = service.atualizar(inteiro(req.queryParams("id")),
                    req.queryParams("nome"), numero(req.queryParams("preco")));
            if (!ok) {
                res.status(404);
                return "Produto nao encontrado. Volte ao formulario.";
            }
            res.redirect("/", 303);
            return "";
        });

        post("/excluir", (req, res) -> {
            if (!service.excluir(inteiro(req.queryParams("id")))) {
                res.status(404);
                return "Produto nao encontrado. Volte ao formulario.";
            }
            res.redirect("/", 303);
            return "";
        });

        exception(IllegalArgumentException.class, (e, req, res) -> {
            res.status(400);
            res.type("text/plain; charset=UTF-8");
            res.body("Dados invalidos. Volte ao formulario.");
        });

        exception(SQLException.class, (e, req, res) -> {
            res.status(500);
            res.type("text/plain; charset=UTF-8");
            res.body("Erro no banco de dados. Verifique a configuracao.");
            e.printStackTrace();
        });
    }

    private static int inteiro(String valor) {
        if (valor == null) throw new IllegalArgumentException();
        return Integer.parseInt(valor);
    }

    private static double numero(String valor) {
        if (valor == null) throw new IllegalArgumentException();
        return Double.parseDouble(valor);
    }

    private static String escapar(String valor) {
        return valor.replace("&", "&amp;").replace("<", "&lt;")
                    .replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;");
    }
}
