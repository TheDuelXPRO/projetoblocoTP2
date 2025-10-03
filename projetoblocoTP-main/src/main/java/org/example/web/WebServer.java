package org.example.web;

import org.example.domain.Cliente;
import org.example.infra.InMemoryClienteRepository;
import org.example.ports.ClienteRepository;
import org.example.service.ClienteService;
import org.example.service.NoOpAuditoria;

import java.util.UUID;

import static spark.Spark.*;

public class WebServer {

    public static ClienteService service;

    public static void start(int port) {
        port(port);
        staticFiles.location("/public");
        ClienteRepository repo = new InMemoryClienteRepository();
        service = new ClienteService(repo, new NoOpAuditoria());

        get("/", (req, res) -> {
            res.redirect("/clientes");
            return "";
        });

        get("/clientes", (req, res) -> {
            var clientes = service.findAll();
            StringBuilder sb = new StringBuilder();
            sb.append(htmlHeader("Clientes"));
            sb.append("<div class='container py-4'>");
            sb.append("<div class='d-flex justify-content-between align-items-center mb-3'>");
            sb.append("<h1 class='h3 m-0'>Clientes</h1>");
            sb.append("<a class='btn btn-primary' href='/clientes/novo'>Novo</a>");
            sb.append("</div>");
            sb.append("<div class='table-responsive'><table class='table table-striped align-middle'>");
            sb.append("<thead><tr><th>Nome</th><th>E-mail</th><th style='width:200px'>Ações</th></tr></thead><tbody>");
            for (Cliente c : clientes) {
                sb.append("<tr>");
                sb.append("<td>").append(escape(c.getNome())).append("</td>");
                sb.append("<td>").append(escape(c.getEmail().toString())).append("</td>");
                sb.append("<td>");
                sb.append("<a class='btn btn-sm btn-outline-secondary me-2' href='/clientes/")
                        .append(c.getId()).append("/editar'>Editar</a>");
                sb.append("<form style='display:inline' method='post' action='/clientes/")
                        .append(c.getId()).append("/excluir' onsubmit='return confirm(\"Confirmar exclusão?\")'>");
                sb.append("<button class='btn btn-sm btn-outline-danger' type='submit'>Excluir</button>");
                sb.append("</form>");
                sb.append("</td>");
                sb.append("</tr>");
            }
            sb.append("</tbody></table></div>");
            sb.append("</div>");
            sb.append(htmlFooter());
            return sb.toString();
        });

        get("/clientes/novo", (req, res) -> {
            return renderForm("Novo Cliente", null, null, null);
        });

        post("/clientes", (req, res) -> {
            String nome = req.queryParams("nome");
            String email = req.queryParams("email");
            try {
                service.create(nome, email);
                res.redirect("/clientes");
            } catch (Exception e) {
                return renderForm("Novo Cliente", nome, email, e.getMessage());
            }
            return "";
        });

        get("/clientes/:id/editar", (req, res) -> {
            UUID id = UUID.fromString(req.params(":id"));
            Cliente c = service.findById(id);
            return renderForm("Editar Cliente", c.getNome(), c.getEmail().toString(), null, id);
        });

        post("/clientes/:id", (req, res) -> {
            UUID id = UUID.fromString(req.params(":id"));
            String nome = req.queryParams("nome");
            String email = req.queryParams("email");
            try {
                service.update(id, nome, email);
                res.redirect("/clientes");
            } catch (Exception e) {
                return renderForm("Editar Cliente", nome, email, e.getMessage(), id);
            }
            return "";
        });

        post("/clientes/:id/excluir", (req, res) -> {
            UUID id = UUID.fromString(req.params(":id"));
            service.delete(id);
            res.redirect("/clientes");
            return "";
        });
    }

    private static String renderForm(String titulo, String nome, String email, String erro) {
        return renderForm(titulo, nome, email, erro, null);
    }

    private static String renderForm(String titulo, String nome, String email, String erro, UUID id) {
        String action = (id == null) ? "/clientes" : ("/clientes/" + id.toString());
        String method = "post";
        String heading = titulo;
        String nomeVal = nome == null ? "" : escape(nome);
        String emailVal = email == null ? "" : escape(email);

        StringBuilder sb = new StringBuilder();
        sb.append(htmlHeader(titulo));
        sb.append("<div class='container py-4' id='form-container'>");
        sb.append("<h1 class='h3 mb-3'>").append(heading).append("</h1>");
        if (erro != null && !erro.isBlank()) {
            sb.append("<div class='alert alert-danger' role='alert'>").append(escape(erro)).append("</div>");
        }
        sb.append("<form method='").append(method).append("' action='").append(action).append("'>");
        sb.append("<div class='mb-3'><label class='form-label'>Nome</label>");
        sb.append("<input id='nome' name='nome' type='text' class='form-control' required value='").append(nomeVal).append("'></div>");
        sb.append("<div class='mb-3'><label class='form-label'>E-mail</label>");
        sb.append("<input id='email' name='email' type='email' class='form-control' required value='").append(emailVal).append("'></div>");
        sb.append("<div class='d-flex gap-2'>");
        sb.append("<button id='salvar' type='submit' class='btn btn-primary'>Salvar</button>");
        sb.append("<a id='voltar' class='btn btn-secondary' href='/clientes'>Voltar</a>");
        sb.append("</div>");
        sb.append("</form>");
        sb.append("</div>");
        sb.append(htmlFooter());
        return sb.toString();
    }

    private static String htmlHeader(String title) {
        return "<!doctype html><html lang='pt-br'><head>" +
                "<meta charset='utf-8'><meta name='viewport' content='width=device-width, initial-scale=1'>" +
                "<title>" + escape(title) + "</title>" +
                "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                "</head><body>";
    }

    private static String htmlFooter() {
        return "<script src='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js'></script></body></html>";
    }

    private static String escape(String s) {
        return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;")
                .replace("\"","&quot;").replace("'","&#39;");
    }
}
