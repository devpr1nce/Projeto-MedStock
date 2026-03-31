package model.services;

import java.util.ArrayList;
import java.util.List;
import model.entities.ItemHospitalar;

public class EstoqueService {

    // A lista que funciona como o nosso "Banco de Dados" temporário na memória
    private List<ItemHospitalar> itensCadastrados;

    public EstoqueService() {
        this.itensCadastrados = new ArrayList<>();
    }

    // Método para cadastrar um novo item no sistema
    public void cadastrarItem(ItemHospitalar item) {
        itensCadastrados.add(item);
    }

    // O coração do relatório: Filtra e exibe apenas os itens críticos
    public void gerarRelatorioItensCriticos() {
        System.out.println("\n===================================================");
        System.out.println("  RELATÓRIO DE COMPRAS: ITENS EM ESTOQUE CRÍTICO  ");
        System.out.println("===================================================");

        boolean encontrouCritico = false;

        // Percorre toda a lista de itens cadastrados
        for (ItemHospitalar item : itensCadastrados) {

            // Usa o método que criamos na entidade para testar a regra
            if (item.isCritico()) {
                System.out.println("-> ALERTA: " + item.getNome() );
                System.out.println("   Estoque Atual: " + item.getQuantidadeEmEstoque() + " | Estoque Mínimo: " + item.getEstoqueMinimo());
                System.out.println("   Status: Necessita de reposição imediata!\n");
                encontrouCritico = true;
            }
        }

        if (!encontrouCritico) {
            System.out.println("Nenhum item em estado crítico no momento. Estoque estabilizado.");
        }
        System.out.println("===================================================\n");
    }
}