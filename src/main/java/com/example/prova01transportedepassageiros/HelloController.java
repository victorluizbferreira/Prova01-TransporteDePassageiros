package com.example.prova01transportedepassageiros;

import com.example.prova01transportedepassageiros.Model.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class HelloController {
    @FXML
    private TextField idNomePassageiro;
    @FXML
    private TextField idCpfPassageiro;
    @FXML
    private TextField idOrigemViagem;
    @FXML
    private TextField idDestinyViagem;
    @FXML
    private TextField idDataViagem;
    @FXML
    private TextField idDistanciaCorrida;
    @FXML
    private ComboBox<String> idVeiculoCorrida;
    @FXML
    private ComboBox<String> idTipoCorrida;
    @FXML
    private TextField idCupomDesconto;
    @FXML
    private ComboBox<String> idAcrecimoValor;
    @FXML
    private Button idSolicitar;
    @FXML
    private TextArea idResumo;
    @FXML
    private Label idCorridaNormalLabel;
    @FXML
    private Label idCorridaDinamicaLabel;
    @FXML
    private Label idCorridaPromocionalLabel;
    @FXML
    private Label idTextoCorridaPromocional;

    private int contadorViagens = 0;


    private void esconderCoisas(javafx.scene.Node... nodes){
        for (javafx.scene.Node node : nodes){
            node.setVisible(false);
            node.setManaged(false);
        }
    }

    private void mostrarCoisas(javafx.scene.Node... nodes){
        for (javafx.scene.Node node : nodes){
            node.setVisible(true);
            node.setManaged(true);
        }
    }

    @FXML
    private boolean validarDados(){


        if (idNomePassageiro.getText().trim().isEmpty()) return false;
        if (idCpfPassageiro.getText().trim().isEmpty()) return false;
        if (idDestinyViagem.getText().trim().isEmpty()) return false;
        if (idOrigemViagem.getText().trim().isEmpty()) return false;
        if(idDataViagem.getText().trim().isEmpty()) return false;
        if (idDistanciaCorrida.getText().trim().isEmpty()) return false;

        String veiculo  = idVeiculoCorrida.getValue();
        if(veiculo == null) return false;

        String tipo = idTipoCorrida.getValue();
        if (tipo == null) return false;

        if (tipo.equalsIgnoreCase("Dinâmica")){
            if (idAcrecimoValor.getValue() == null) return false ;
        }
        return true;
    }


    private void limitarCpf(TextField campo){
        campo.textProperty().addListener((obs, valorAntigo, valorNovo) -> {
            String apenasNumeros = valorNovo.replaceAll("\\D", "");

            if (apenasNumeros.length() > 11) {
                apenasNumeros = apenasNumeros.substring(0, 11);
            }

            if (!apenasNumeros.equals(valorNovo)) {
                campo.setText(apenasNumeros);
                campo.positionCaret(apenasNumeros.length());
            }
        });
    }


    @FXML
    private void initialize(){
        idVeiculoCorrida.getItems().addAll("Carro", "Moto");
        idTipoCorrida.getItems().addAll("Normal", "Promocional", "Dinâmica");
        idAcrecimoValor.getItems().addAll("50%", "100%");

        esconderCoisas(idCupomDesconto, idAcrecimoValor, idCorridaDinamicaLabel, idCorridaNormalLabel, idCorridaPromocionalLabel , idTextoCorridaPromocional);

        idTipoCorrida.setOnAction(e -> atualizarTipoCorrida());
        idSolicitar.setOnAction(e -> solicitarCorrida());


    }

    @FXML
    private void atualizarTipoCorrida(){
        String tipo = idTipoCorrida.getValue();

        boolean escolhaNormal = "Normal".equalsIgnoreCase(tipo);
        boolean escolhaPromocional = "Promocional".equalsIgnoreCase(tipo);
        boolean escolhaDinamica = "Dinâmica".equalsIgnoreCase(tipo);

        if (escolhaNormal){
            mostrarCoisas(idCorridaNormalLabel ,idCupomDesconto);
            esconderCoisas(idCorridaDinamicaLabel,idAcrecimoValor, idCorridaPromocionalLabel , idTextoCorridaPromocional);
        } else if (escolhaPromocional) {
            mostrarCoisas(idCorridaPromocionalLabel , idTextoCorridaPromocional);
            esconderCoisas(idCorridaNormalLabel,idCorridaDinamicaLabel,idCupomDesconto,idAcrecimoValor);

        } else if(escolhaDinamica){
            mostrarCoisas(idCorridaDinamicaLabel, idAcrecimoValor);
            esconderCoisas(idCorridaNormalLabel, idCupomDesconto, idCorridaPromocionalLabel , idTextoCorridaPromocional);
        }
    }

    @FXML
    private void solicitarCorrida(){
        if (!validarDados()){
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Campos Obrigatórios Pendentes");
            alerta.setHeaderText(null);
            alerta.setContentText("Todos os campos são obrigatórios!");
            alerta.showAndWait();
            return;
        }

        String nome = idNomePassageiro.getText();
        String cpf = idCpfPassageiro.getText();
        String origiem = idOrigemViagem.getText();
        String destino = idDestinyViagem.getText();
        String veiculo = idVeiculoCorrida.getValue();
        String tipo = idTipoCorrida.getValue();

        if (cpf.length() != 11) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("CPF Inválido");
            alerta.setHeaderText(null);
            alerta.setContentText("O CPF deve conter APENAS Números e exatamente 11 números!");
            alerta.showAndWait();
            return;
        }

        double distancia;
        LocalDate data;

        try {
            distancia = Double.parseDouble(idDistanciaCorrida.getText().trim());
        } catch (NumberFormatException e) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Valor Inválido");
            alerta.setHeaderText(null);
            alerta.setContentText("A distância deve conter apenas números!");
            alerta.showAndWait();
            return;
        }

        try {
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            data = LocalDate.parse(idDataViagem.getText().trim(), formato);
        } catch (DateTimeParseException e) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Data Inválida");
            alerta.setHeaderText(null);
            alerta.setContentText("Informe a data no formato dd/MM/yyyy!");
            alerta.showAndWait();
            return;
        }

        try {
            TipoCorrida tipoCorrida;

            if (tipo.equalsIgnoreCase("Normal")) {
                tipoCorrida = new CorridaNormal(idCupomDesconto.getText());
            } else if (tipo.equalsIgnoreCase("Promocional")) {
                tipoCorrida = new CorridaPromocional();
            } else {
                tipoCorrida = new CorridaDinamica(idAcrecimoValor.getValue());
            }

            Corrida corrida = new Corrida(nome, cpf, origiem,  destino, data, distancia, veiculo, tipoCorrida);

            contadorViagens++;
            String numeroViagem = String.format("%03d", contadorViagens);

            idResumo.appendText(String.format("""
                    Viagem nº %s
                    %s
                    """, numeroViagem, corrida.toString()));

            idNomePassageiro.clear();
            idCpfPassageiro.clear();
            idOrigemViagem.clear();
            idDestinyViagem.clear();
            idDataViagem.clear();
            idDistanciaCorrida.clear();
            idVeiculoCorrida.getSelectionModel().clearSelection();
            idTipoCorrida.getSelectionModel().clearSelection();
            idCupomDesconto.clear();
            idAcrecimoValor.getSelectionModel().clearSelection();
            esconderCoisas(idCorridaNormalLabel, idCupomDesconto, idCorridaDinamicaLabel, idAcrecimoValor,
                    idCorridaPromocionalLabel, idTextoCorridaPromocional);

        } catch (IllegalArgumentException e) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Corrida Inválida");
            alerta.setHeaderText(null);
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();
        }
    }

}
