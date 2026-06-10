package entites;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Scanner;

public class SistemaInterno {

        private ArrayList<Produto> catalogo = new ArrayList<>();
        private ArrayList<ItemCarrinho> carrinho = new ArrayList<>();

        private DecimalFormat df = new DecimalFormat("#.##");
        Scanner sc = new Scanner(System.in);

        public SistemaInterno() {

                catalogo.add(new Produto("Arroz 5kg", 24.90, 10));
                catalogo.add(new Produto("Feijão Carioca 1kg", 8.49, 15));
                catalogo.add(new Produto("Macarrão Espaguete 500g", 4.59, 20));
                catalogo.add(new Produto("Açúcar Refinado 1kg", 3.99, 25));
                catalogo.add(new Produto("Café Torrado 500g", 12.90, 30));
                catalogo.add(new Produto("Leite Integral 1L", 5.49, 15));
                catalogo.add(new Produto("Óleo de Soja 900ml", 6.29, 12));
                catalogo.add(new Produto("Farinha de Trigo 1kg", 5.19, 20));
                catalogo.add(new Produto("Sal Refinado 1kg", 2.49, 30));
                catalogo.add(new Produto("Molho de Tomate 340g", 3.79, 20));
                catalogo.add(new Produto("Biscoito Recheado 130g", 2.99, 25));
                catalogo.add(new Produto("Papel Higiênico (4 unid)", 8.90, 14));
                catalogo.add(new Produto("Sabonete 90g", 2.29, 28));
                catalogo.add(new Produto("Detergente Líquido 500ml", 2.99, 36));
                catalogo.add(new Produto("Sabão em Pó 1kg", 9.90, 22));
                catalogo.add(new Produto("Refrigerante 2L", 8.49, 16));
                catalogo.add(new Produto("Água Mineral 1,5L", 2.49, 40));
                catalogo.add(new Produto("Margarina 500g", 7.29, 26));
                catalogo.add(new Produto("Queijo Mussarela 500g", 22.90, 30));
                catalogo.add(new Produto("Presunto 500g", 18.90, 20));
        }

        public void catalogo() {

                int opcao;

                do {

                        System.out.println("\n===== MERCADO =====");
                        System.out.println("[1] - Visualizar catálogo");
                        System.out.println("[2] - Adicionar itens");
                        System.out.println("[3] - Exibir carrinho");
                        System.out.println("[4] - Remover item");
                        System.out.println("[5] - Finalizar compra");
                        System.out.println("[0] - Sair");

                        System.out.print("\nEscolha uma opção: ");
                        opcao = sc.nextInt();

                        switch (opcao) {

                        case 1:
                                exibirCatalogo();
                                break;

                        case 2:
                                adicionarItens();
                                break;

                        case 3:
                                exibirCarrinho();
                                break;

                        case 4:
                                removerItem();
                                break;

                        case 5:
                                finalizarCompra();
                                break;

                        case 0:
                                System.out.println("Finalizando...");
                                break;

                        default:
                                System.out.println("Opção inválida!");
                        }

                } while (opcao != 0);
        }

        public void exibirCatalogo() {

                System.out.println("\n===== CATÁLOGO =====");

                for (int i = 0; i < catalogo.size(); i++) {

                        Produto p = catalogo.get(i);

                        System.out.println((i + 1) + " - " + p.getNome() + " | R$ " + df.format(p.getPreco()) + " | Estoque: "
                                        + p.getEstoque());
                }
        }

        public void adicionarItens() {

                exibirCatalogo();

                System.out.print("\nDigite o número do produto: ");
                int escolha = sc.nextInt();

                if (escolha < 1 || escolha > catalogo.size()) {

                        System.out.println("Produto inválido!");
                        return;
                }

                Produto produto = catalogo.get(escolha - 1);

                System.out.print("Digite a quantidade: ");
                int quantidade = sc.nextInt();

                if (quantidade <= 0) {

                        System.out.println("Quantidade inválida!");
                        return;
                }

                if (quantidade > produto.getEstoque()) {

                        System.out.println("Estoque insuficiente!");
                        return;
                }

                carrinho.add(new ItemCarrinho(produto.getNome(), produto.getPreco(), quantidade));

                produto.setEstoque(produto.getEstoque() - quantidade);

                System.out.println("Produto adicionado com sucesso!");
        }

        public void exibirCarrinho() {

                if (carrinho.isEmpty()) {

                        System.out.println("Carrinho vazio!");
                        return;
                }

                double total = 0;

                System.out.println("\n===== CARRINHO =====");

                for (int i = 0; i < carrinho.size(); i++) {

                        ItemCarrinho item = carrinho.get(i);

                        double subtotal = item.getPreco() * item.getQuantidade();

                        total += subtotal;

                        System.out.println((i + 1) + " - " + item.getNome() + " | Quantidade: " + item.getQuantidade()
                                        + " | Subtotal: R$ " + df.format(subtotal));
                }

                System.out.println("\nTOTAL: R$ " + df.format(total));
        }

        public void removerItem() {

            if (carrinho.isEmpty()) {

                System.out.println("Carrinho vazio!");
                return;
            }

            exibirCarrinho();

            System.out.print("\nDigite o item para remover: ");
            int remover = sc.nextInt();

            if (remover < 1 || remover > carrinho.size()) {

                System.out.println("Item inválido!");
                return;
            }

            ItemCarrinho itemRemovido = carrinho.get(remover - 1);

            for (Produto produto : catalogo) {

                if (produto.getNome().equals(itemRemovido.getNome())) {

                    produto.setEstoque(
                        produto.getEstoque() + itemRemovido.getQuantidade()
                    );

                    break;
                }
            }

            carrinho.remove(remover - 1);

            System.out.println(itemRemovido.getNome() + " removido!");
        }

        public void finalizarCompra() {

                if (carrinho.isEmpty()) {

                        System.out.println("Carrinho vazio!");
                        return;
                }

                double total = 0;

                for (ItemCarrinho item : carrinho) {

                        total += item.getPreco() * item.getQuantidade();
                }

                double desconto = 0;

                sc.nextLine();

                System.out.print("Possui cupom? ");
                String resposta = sc.nextLine();

                if (resposta.equalsIgnoreCase("sim")) {

                        System.out.print("Digite o cupom: ");
                        String cupom = sc.nextLine();

                        if (cupom.equalsIgnoreCase("mercado10")) {

                                desconto = total * 0.10;
                        }
                }

                double valorFinal = total - desconto;

                System.out.println("\n===== RECIBO =====");
                System.out.println("Total: R$ " + df.format(total));
                System.out.println("Desconto: R$ " + df.format(desconto));
                System.out.println("Valor Final: R$ " + df.format(valorFinal));

                carrinho.clear();
        }
}

class Produto {

        private String nome;
        private double preco;
        private int estoque;

        public Produto(String nome, double preco, int estoque) {
                this.nome = nome;
                this.preco = preco;
                this.estoque = estoque;
        }

        public String getNome() {
                return nome;
        }

        public double getPreco() {
                return preco;
        }

        public int getEstoque() {
                return estoque;
        }

        public void setEstoque(int estoque) {
                this.estoque = estoque;
        }
}

class ItemCarrinho {

        private String nome;
        private double preco;
        private int quantidade;

        public ItemCarrinho(String nome, double preco, int quantidade) {
                this.nome = nome;
                this.preco = preco;
                this.quantidade = quantidade;
        }

        public String getNome() {
                return nome;
        }

        public double getPreco() {
                return preco;
        }

        public int getQuantidade() {
                return quantidade;
        }
}