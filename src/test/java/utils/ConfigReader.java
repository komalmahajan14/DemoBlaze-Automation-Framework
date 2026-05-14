package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    static Properties properties;

    public static String getProperty(String key) {

        try {
            properties = new Properties();
            FileInputStream file = new FileInputStream("src/test/resources/config/config.properties");
            properties.load(file);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return properties.getProperty(key);
    }
}