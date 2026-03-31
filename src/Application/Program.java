package Application;

import model.entities.ItemHospitalar;
import model.services.EstoqueService;

public class Program {
    public static void main(String[] args) {

        // Iniciamos o serviço de estoque
        EstoqueService servicoDeEstoque = new EstoqueService();

        // Simulando o cadastro de itens no sistema (ID, Nome, Qtd Atual, Qtd Mínima de Segurança)
        System.out.println("Carregando banco de dados de suprimentos...");

        ItemHospitalar dipirona = new ItemHospitalar(101, "Dipirona 500mg (Caixa)", 50, 20);
        ItemHospitalar luvas = new ItemHospitalar(102, "Luvas Cirúrgicas (Caixa)", 15, 30); // Crítico!
        ItemHospitalar soro = new ItemHospitalar(103, "Soro Fisiológico 500ml", 8, 50); // Crítico!
        ItemHospitalar esparadrapo = new ItemHospitalar(104, "Esparadrapo Rolo", 100, 10);

        servicoDeEstoque.cadastrarItem(dipirona);
        servicoDeEstoque.cadastrarItem(luvas);
        servicoDeEstoque.cadastrarItem(soro);
        servicoDeEstoque.cadastrarItem(esparadrapo);

        // O gestor do hospital abre o sistema e solicita o relatório:
        servicoDeEstoque.gerarRelatorioItensCriticos();
    }
}