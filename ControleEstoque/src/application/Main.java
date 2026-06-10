package application;
	
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;

public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
		try {
			// Carrega a sua tela inicial do mercadinho
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/inicio.fxml"));
			VBox root = loader.load();
			
			// Define o tamanho ideal da janela inicial
			Scene scene = new Scene(root, 650, 600);
			
			primaryStage.setTitle("Sistema Mercadinho - Bem-vindo");
			primaryStage.setScene(scene);
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}