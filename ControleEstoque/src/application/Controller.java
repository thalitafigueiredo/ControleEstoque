package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Controller {

    // Componentes de navegação
    @FXML private Button btnIniciar;
    @FXML private Button btnIrParaGerenciamento;
    @FXML private Button btnIrParaCarrinho;
    @FXML private Button seuBotaoAvancar;

    // Componentes da Tela de Catálogo
    @FXML private TextField txtPesquisa;
    @FXML private TableView<String[]> tabelaCatalogo; 
    @FXML private TableColumn<String[], String> colProduto;
    @FXML private TableColumn<String[], String> colPreco;
    @FXML private TableColumn<String[], String> colEstoque;
   
    // Componentes da Tela de Carrinho
    @FXML private TextField txtCupom;
    @FXML private Button btnCupom;
    @FXML private Button btnFinalizar;

    // Componentes da Tela de Gerenciamento
    @FXML private Button btnCadastrar;
    @FXML private Button btnAtualizar;
    @FXML private Button btnExcluir;
    @FXML private Button btnPesquisar;

    // Componentes da Tela de Adicionar Produto
    @FXML private TextField txtNovoNome;
    @FXML private TextField txtNovoPreco;
    @FXML private TextField txtNovoEstoque;
    @FXML private Button btnSalvarNovoProduto; // <-- MAPEADO O ID DO SEU BOTÃO DO FORMULÁRIO AQUI!

    // Controle do Cupom
    private boolean cupomValido = false;

    private FilteredList<String[]> listaFiltrada;

    @FXML
    public void initialize() {
        if (tabelaCatalogo != null) {
            colProduto.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue()[0]));
            colPreco.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue()[1]));
            colEstoque.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue()[2]));

            ObservableList<String[]> dadosOriginais = FXCollections.observableArrayList();
            dadosOriginais.add(new String[]{"Arroz 5kg", "24.90", "10"});
            dadosOriginais.add(new String[]{"Feijão Carioca 1kg", "8.49", "15"});
            dadosOriginais.add(new String[]{"Macarrão Espaguete 500g", "4.59", "20"});
            dadosOriginais.add(new String[]{"Açúcar Refinado 1kg", "3.99", "25"});
            dadosOriginais.add(new String[]{"Café Torrado 500g", "12.90", "30"});
            dadosOriginais.add(new String[]{"Leite Integral 1L", "5.49", "15"});
            dadosOriginais.add(new String[]{"Óleo de Soja 900ml", "6.29", "12"});
            dadosOriginais.add(new String[]{"Farinha de Trigo 1kg", "5.19", "20"});
            dadosOriginais.add(new String[]{"Sal Refinado 1kg", "2.49", "30"});
            dadosOriginais.add(new String[]{"Molho de Tomate 340g", "3.79", "20"});

            listaFiltrada = new FilteredList<>(dadosOriginais, p -> true);
            
            txtPesquisa.textProperty().addListener((observable, oldValue, newValue) -> {
                listaFiltrada.setPredicate(produto -> {
                    if (newValue == null || newValue.isEmpty()) {
                        return true;
                    }
                    String termo = newValue.toLowerCase();
                    return produto[0].toLowerCase().contains(termo);
                });
            });

            tabelaCatalogo.setItems(listaFiltrada);
        }
    }

    @FXML
    void aoIniciarSistema(ActionEvent event) {
        carregarNovaTela(btnIniciar, "/view/catalogo.fxml", "Catálogo de Produtos - Mercado Smart");
    }

    @FXML
    void aoIrParaGerenciamento(ActionEvent event) {
        carregarNovaTela(btnIrParaGerenciamento, "/view/gerenciamento.fxml", "Gerenciamento de Estoque - Mercado Smart");
    }

    @FXML
    void aoIrParaCarrinho(ActionEvent event) {
        carregarNovaTela(seuBotaoAvancar, "/view/carrinho.fxml", "Carrinho de Compras - Mercado Smart");
    }

    @FXML
    void aoAdicionarCupom(ActionEvent event) {
        if (txtCupom != null) {
            String cupomDigitado = txtCupom.getText().trim();

            if (cupomDigitado.equalsIgnoreCase("mercado10")) { 
                cupomValido = true;
                System.out.println("Cupom 'mercado10' applied! Desconto de 10% validado.");
            } else {
                cupomValido = false;
                System.out.println("Cupom inválido ou expirado!");
            }
        }
    }

    @FXML
    void aoFinalizarCompra(ActionEvent event) {
        System.out.println("\n===== RECIBO DA INTERFACE =====");
        if (cupomValido) {
            System.out.println("Desconto: 10% aplicado com sucesso.");
        } else {
            System.out.println("Desconto: R$ 0.00 (Nenhum cupom válido aplicado)");
        }
        System.out.println("Status: Pedido Finalizado com Sucesso!");

        carregarNovaTela(btnFinalizar, "/view/gerenciamento.fxml", "Gerenciamento de Estoque - Mercado Smart");
    }

    @FXML
    void aoCadastrarProduto(ActionEvent event) {
        carregarNovaTela(btnCadastrar, "/view/adicionar_produto.fxml", "Cadastrar Novo Produto - Mercado Smart");
    }

    @FXML
    void aoSalvarNovoProduto(ActionEvent event) {
        if (txtNovoNome != null && txtNovoPreco != null && txtNovoEstoque != null) {
            String nome = txtNovoNome.getText();
            String preco = txtNovoPreco.getText();
            String estoque = txtNovoEstoque.getText();

            System.out.println("\n===== NOVO PRODUTO CADASTRADO =====");
            System.out.println("Produto: " + nome);
            System.out.println("Preço: R$ " + preco);
            System.out.println("Estoque: " + estoque + " unidades");
            
            // Limpa as caixas de texto após coletar os dados
            txtNovoNome.clear();
            txtNovoPreco.clear();
            txtNovoEstoque.clear();
            
            System.out.println("Produto salvo! Redirecionando para o carrinho...");
            
            // FLUXO CORRIGIDO: Usa o ID mapeado para mudar a tela para o carrinho após salvar
            carregarNovaTela(btnSalvarNovoProduto, "/view/carrinho.fxml", "Carrinho de Compras - Mercado Smart");
        }
    }

    @FXML void aoAtualizarProduto(ActionEvent event) { System.out.println("Atualizar acionado!"); }
    @FXML void aoExcluirProduto(ActionEvent event) { System.out.println("Excluir acionado!"); }
    @FXML void aoPesquisarProduto(ActionEvent event) { System.out.println("Pesquisar acionado!"); }
    
    private void carregarNovaTela(Button botaoOrigem, String caminhoFXML, String tituloJanela) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(caminhoFXML));
            VBox root = loader.load();
            
            Stage stage = (Stage) botaoOrigem.getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setTitle(tituloJanela);
            stage.show();
        } catch(Exception e) {
            System.out.println("Erro crítico: Não conseguiu carregar o arquivo -> " + caminhoFXML);
            e.printStackTrace();
        }
    }
}
