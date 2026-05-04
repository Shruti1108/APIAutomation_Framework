package util.api;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class configManager_Final {

    private configManager_Final() {
    }

    private static Properties prop = new Properties();
    private static String path = "config/config.properties";
    public static String env;

    static {

        env = System.getProperty("env", "qa");//this data is coming from CLI when we pass command mvn test -denv= qa
        //if nothing is pass in getproperty the take default as QA
        env = env.toLowerCase();
        switch (env) {
            case "qa"-> path = "config/config.dev.properties";

            case "test" -> path = "config/config.qa.properties";

            case "uat" -> path = "config/config.uat.properties";

            default -> path = "config/config.qa.properties";
        }

        InputStream input = Thread.currentThread().getContextClassLoader().getResourceAsStream(path);
        if (input == null) {
            throw new RuntimeException("File not found!!");
        }
        try {
            prop.load(input);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String getProperty(String key) {

        return prop.getProperty(key);
    }
}

//intitally we wrote this method as non-statc that is not memory friendly because if 10 tests are using this class 10 time
//class object will be created and 10 more file & property class objects will be creatd in memory
//throghout the execution of program we this should be done only once that can be achieve with static
//so only with the help of class name we can call the property key multiple times & save memory
//this will be loaded only once at class level


//we also dont want to creat the object of configmanager class in test so we should creat private constructor

/// /highlights
// Static property variable class level
//static block for file operation with try catch
//static getproperty() method
//we should not create object of utility class