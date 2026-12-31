package com.mguatibonza.net;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

public class ApiKeysLoader {
    private static final Path CONFIG_PATH = Paths.get(System.getProperty("user.home"), ".trans_guati", "config.properties");

    public static String getOpenRouteServices(){
        String result = "";
        Properties properties = new Properties();
        if (Files.exists(CONFIG_PATH)){
            try (FileReader reader = new FileReader(CONFIG_PATH.toFile())){
                properties.load(reader);
                result = properties.getProperty("ORS_API_KEY");
            } catch (IOException e) {
                result = "";
            }
        }
        return result;
    }

    public static void saveOpenRouteServices(String apiKey) throws IOException {
        Files.createDirectories(CONFIG_PATH.getParent());
        Properties props = new Properties();
        try (FileReader in = new FileReader(CONFIG_PATH.toFile())){
            props.load(in);
        }
        props.setProperty("ORS_API_KEY", apiKey);
        try (FileWriter out = new FileWriter(CONFIG_PATH.toFile())) {
            props.store(out, "Configuracion local");
        }
    }

    public static String getDynamo(){
        String result = "";
        Properties properties = new Properties();
        if (Files.exists(CONFIG_PATH)){
            try (FileReader reader = new FileReader(CONFIG_PATH.toFile())){
                properties.load(reader);
                result = properties.getProperty("DYNAMO_API_KEY");
            } catch (IOException e) {
                result = "";
            }
        }
        return result;
    }

    public static void saveDynamo(String apiKey) throws IOException {
        Files.createDirectories(CONFIG_PATH.getParent());
        Properties props = new Properties();
        try (FileReader in = new FileReader(CONFIG_PATH.toFile())){
            props.load(in);
        }
        props.setProperty("DYNAMO_API_KEY", apiKey);
        try (FileWriter out = new FileWriter(CONFIG_PATH.toFile())) {
            props.store(out, "Configuracion local");
        }
    }
}
