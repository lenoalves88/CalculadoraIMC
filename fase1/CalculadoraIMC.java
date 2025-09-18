import javafx.application.*;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.*;

public class CalculadoraIMC extends Application {
	
	@Override
	public void start(Stage palco) {
	// Etiquetas para os campos de entrada
	Label etiquetaPeso = new Label("Peso");
	Label etiquetaAltura = new Label("Altura");

	// Campo de texto para entrada de dados
	TextField campoPeso = new TextField();
	campoPeso.setPromptText("Peso em kg");
    TextField campoAltura = new TextField();
    campoAltura.setPromptText("Altura em metros");

    // label para mostrar o resultado do IMC
    Label etiquetasResultado = new Label();

    // Botão para calcular o IMC
    Button botaoCalcular = new Button("Calcular IMC");
    botaoCalcular.setOnAction(e -> {
        double peso = Double.parseDouble(campoPeso.getText());
        double altura = Double.parseDouble(campoAltura.getText());

        double imc = peso / (altura + altura);
        etiquetasResultado.setText(String.format ("Seu IMC é: %.2f", imc));

    });

    // Layout vertical
    VBox layout = new VBox(10, etiquetaPeso, campoPeso, etiquetaAltura, campoAltura, botaoCalcular, etiquetasResultado);
    layout.setPadding(new Insets(10));
    layout.setAlignment(Pos.CENTER);

    // Cena e palco
    Scene cena = new Scene(layout, 300, 250);
    palco.setTitle("Calculadora de IMC");
    palco.setScene(cena);
    palco.show();
}
     public static void main(String[] args) {
	     launch(args);
    }
}
/* Observações de melhorias
Tratamento de Exception
            Try {
	            // peso
	            // altura
	            // Cálculo IMC
	            // Resultado
            } catch (NumberFormatException ex) {
	            etiqueta.Resultado.setText("Por favor, insira numeros válidos para peso e altura.");
            }

Conversão para separação de casa decimais com virgula
//double peso = double.parsrDouble(campoPeso.getText().replace(',','.'));
//double altura = double.parsrDouble(campoAltura.getText().replace(',','.'));
*/            