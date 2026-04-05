package model;
import java.util.ArrayList;
import java.util.List;
public class GerenciadorTarefas {
	 private List<Tarefa> tarefas;

	    public GerenciadorTarefas() {
	        tarefas = new ArrayList<>();
	    }

	    public void adicionarTarefa(String descricao) {
	        tarefas.add(new Tarefa(descricao));
	    }

	    public void concluirTarefa(int indice) {
	        if (indice >= 0 && indice < tarefas.size()) {
	            tarefas.get(indice).concluir();
	        }
	    }

	    public void removerTarefa(int indice) {
	        if (indice >= 0 && indice < tarefas.size()) {
	            tarefas.remove(indice);
	        }
	    }

	    public List<Tarefa> listarTarefas() {
	        return tarefas;
	    }
	
}
