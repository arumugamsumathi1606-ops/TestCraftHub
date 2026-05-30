package com.testcrafthub.utils;
import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties = new Properties();
    static{
        try{
         
        FileInputStream file = new FileInputStream("src/main/resources/config.properties");
        properties.load(file);
        }catch(Exception e){
            e.printStackTrace();
        }
    } public static String getProperty(String key){
        return properties.getProperty(key);
    }
}
