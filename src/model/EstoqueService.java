package service;

import java.util.ArrayList;
import java.util.List;

import model.Produto;

public class EstoqueService {

    private List<Produto> produtos;

    public EstoqueService() {
        produtos = new ArrayList<>();
    }

    public void cadastrarProduto(Produto produto) {

        if (buscarPorId(produto.getId()) != null) {
            System.out.println("Já existe um produto com esse ID.");
            return;
        }

        produtos.add(produto);
        System.out.println("Produto cadastrado com sucesso!");
    }

    public Produto buscarPorId(int id) {

        for (Produto produto : produtos) {

            if (produto.getId() == id) {
                return produto;
            }
        }

        return null;
    }

    public void listarProdutos() {

        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }

        System.out.println("\n===== PRODUTOS =====");

        for (Produto produto : produtos) {
            System.out.println(produto);
        }
    }

    public void removerProduto(int id) {

        Produto produto = buscarPorId(id);

        if (produto == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        produtos.remove(produto);

        System.out.println("Produto removido com sucesso!");
    }

    public void entradaEstoque(int id, int quantidade) {

        Produto produto = buscarPorId(id);

        if (produto == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        produto.entrada(quantidade);

        System.out.println("Entrada registrada com sucesso!");
    }

    public void saidaEstoque(int id, int quantidade) {

        Produto produto = buscarPorId(id);

        if (produto == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        if (produto.saida(quantidade)) {
            System.out.println("Saída registrada com sucesso!");
        } else {
            System.out.println("Quantidade insuficiente em estoque.");
        }
    }

    public void listarEstoqueBaixo() {

        boolean encontrou = false;

        System.out.println("\n===== ESTOQUE BAIXO =====");

        for (Produto produto : produtos) {

            if (produto.estoqueBaixo()) {
                System.out.println(produto);
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum produto com estoque baixo.");
        }
    }

    public double calcularValorTotal() {

        double total = 0;

        for (Produto produto : produtos) {
            total += produto.valorTotal();
        }

        return total;
    }
}
