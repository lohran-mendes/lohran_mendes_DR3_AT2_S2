package edu.infnet.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

public class MensalistasClient {
    public final String BASE_URL = "http://localhost:8080";


    public HttpURLConnection initConnection(String resource, String method) throws IOException {
        URI uri = URI.create(BASE_URL + resource);
        URL url = uri.toURL();


        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod(method);
        connection.setRequestProperty("Accept", "application/json");
        connection.setConnectTimeout(5000);
        return connection;
    }

    public HttpURLConnection configBodyRequisition(HttpURLConnection connection, String body) throws IOException {
        connection.setDoOutput(true);
        byte[] bBody = body.getBytes();

        connection.getOutputStream().write(bBody);
        return connection;
    }

    public String configBodyResponse(HttpURLConnection connection) throws IOException {
        StringBuilder result = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
        String line;

        while ((line = bufferedReader.readLine()) != null) {
            result.append(line);
        }

        return result.toString();
    }

    public String responseConnection(HttpURLConnection connection, int expectedCode) throws IOException {
        int responseCode = connection.getResponseCode();

        if (responseCode == expectedCode) {
            return configBodyResponse(connection);
        } else {
            return ("Falha na conexão com o código: " + responseCode);
        }
    }

    public void createMensalista(String nome, String matricula) throws IOException {
        String body = "{\"nome\":\"" + nome + "\",\"matricula\":\"" + matricula + "\"}";
        HttpURLConnection connection = configBodyRequisition(initConnection("/mensalista", "POST"), body);

        responseConnection(connection, HttpURLConnection.HTTP_CREATED);
    }

    public String listMensalistas() throws IOException {
        HttpURLConnection connection = initConnection("/mensalistas", "GET");

        return responseConnection(connection, HttpURLConnection.HTTP_OK);
    }

    public String getMensalistaByMatricula(String matricula) throws IOException {
        HttpURLConnection connection = initConnection("/mensalista/" + matricula, "GET");

        return responseConnection(connection, HttpURLConnection.HTTP_OK);
    }

    public String getStatus() throws IOException {
        HttpURLConnection connection = initConnection("/status", "GET");

        return responseConnection(connection, HttpURLConnection.HTTP_OK);
    }
}
