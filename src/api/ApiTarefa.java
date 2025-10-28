package api;

import static spark.Spark.after;
import static spark.Spark.delete;
import static spark.Spark.get;
import static spark.Spark.port;
import static spark.Spark.post;
import static spark.Spark.put;

import com.google.gson.Gson;

import dao.TarefaDAO;
import model.Tarefa;
import spark.Filter;
import spark.Request;
import spark.Response;
import spark.Route;

public class ApiTarefa {

    // instâncias do DAO e GSON
    private static final TarefaDAO dao = new TarefaDAO();
    private static final Gson gson = new Gson();

    // constante para garantir que as respostas sejam JSON
    private static final String APPLICATION_JSON = "application/json";

    public static void main(String[] args) {
        // configura a porta do serviço
        port(8080);

        // filtro para definir o tipo de conteúdo como JSON
        after(new Filter() {
            @Override
            public void handle(Request request, Response response) {
                response.type(APPLICATION_JSON);
            }
        });

        // ------------------------------------
        // GET /tarefas - Buscar todas as tarefas
        // ------------------------------------
        get("/tarefas", new Route() {
            @Override
            public Object handle(Request request, Response response) {
                return gson.toJson(dao.buscarTodos());
            }
        });

        // ------------------------------------
        // GET /tarefas/:id - Buscar tarefa por ID
        // ------------------------------------
        get("/tarefas/:id", new Route() {
            @Override
            public Object handle(Request request, Response response) {
                try {
                    Long id = Long.parseLong(request.params(":id"));
                    Tarefa tarefa = dao.buscarPorId(id);
                    if (tarefa != null) {
                        return gson.toJson(tarefa);
                    } else {
                        response.status(404);
                        return "{\"mensagem\": \"Tarefa com ID " + id + " não encontrada.\"}";
                    }
                } catch (NumberFormatException e) {
                    response.status(400);
                    return "{\"mensagem\": \"ID de tarefa inválido.\"}";
                }
            }
        });

        // ------------------------------------
        // POST /tarefas - Criar nova tarefa
        // ------------------------------------
        post("/tarefas", new Route() {
            @Override
            public Object handle(Request request, Response response) {
                try {
                    Tarefa novaTarefa = gson.fromJson(request.body(), Tarefa.class);
                    dao.inserir(novaTarefa);

                    response.status(201);
                    return "{\"mensagem\": \"Tarefa criada com sucesso.\"}";
                } catch (Exception e) {
                    e.printStackTrace();
                    response.status(500);
                    return "{\"mensagem\": \"Erro ao criar tarefa.\"}";
                }
            }
        });

        // ------------------------------------
        // PUT /tarefas/:id - Atualizar tarefa existente
        // ------------------------------------
        put("/tarefas/:id", new Route() {
            @Override
            public Object handle(Request request, Response response) {
                try {
                    Long id = Long.parseLong(request.params(":id"));

                    if (dao.buscarPorId(id) == null) {
                        response.status(404);
                        return "{\"mensagem\": \"Tarefa não encontrada.\"}";
                    }

                    Tarefa tarefaAtualizada = gson.fromJson(request.body(), Tarefa.class);
                    tarefaAtualizada.setId(id);
                    dao.atualizar(tarefaAtualizada);

                    response.status(200);
                    return "{\"mensagem\": \"Tarefa atualizada com sucesso.\"}";
                } catch (Exception e) {
                    e.printStackTrace();
                    response.status(500);
                    return "{\"mensagem\": \"Erro ao atualizar tarefa.\"}";
                }
            }
        });

        // ------------------------------------
        // DELETE /tarefas/:id - Excluir tarefa
        // ------------------------------------
        delete("/tarefas/:id", new Route() {
            @Override
            public Object handle(Request request, Response response) {
                try {
                    Long id = Long.parseLong(request.params(":id"));

                    if (dao.buscarPorId(id) == null) {
                        response.status(404);
                        return "{\"mensagem\": \"Tarefa não encontrada.\"}";
                    }

                    dao.deletar(id);
                    response.status(200);
                    return "{\"mensagem\": \"Tarefa deletada com sucesso.\"}";
                } catch (Exception e) {
                    e.printStackTrace();
                    response.status(500);
                    return "{\"mensagem\": \"Erro ao deletar tarefa.\"}";
                }
            }
        });
    }
}