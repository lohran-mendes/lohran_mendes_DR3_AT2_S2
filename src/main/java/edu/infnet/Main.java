package edu.infnet;

import edu.infnet.client.MensalistasClient;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        MensalistasClient mensalistasClient = new MensalistasClient();

        // adiciona alguns mensalistas
        mensalistasClient.createMensalista("Lohran Mendes", "123456");
        mensalistasClient.createMensalista("Maria Eduarda", "123457");
        mensalistasClient.createMensalista("Marcela Mendes", "123458");

        // lista todos os mensalistas
        System.out.println("\nListando todos os mensalistas registrados:\n" + mensalistasClient.listMensalistas());

        // lista mensalista pela matrícula 123456
        System.out.println("\nListando mensalista da matrícula 123456\n" + mensalistasClient.getMensalistaByMatricula("123456"));

        // imprime o status da API
        System.out.println("\nImprimindo mensagem de status da API:\n" + mensalistasClient.getStatus());
    }
}