package util.api;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class configManager_Scrap {

    private configManager_Scrap() {
    }

    private static Properties prop = new Properties();
    private static String path = "config/config.properties";
    public static String env;

    static {
        /*File configFile = new File(System.getProperty("user.dir") +File.separator+"src"+File.separator+"main"+File.separator+
                "resources"+File.separator+"config"+File.separator+"config.properties");*/
        env = System.getProperty("env","qa");//this data is coming from CLI when we pass command mvn test -denv= qa
        //if nothing is pass in getproperty the take default as QA
        env = env.toLowerCase();
        switch (env) {
            case "dev":
                path = "config/config.dev.properties";
                break;
            case "test":
                path = "config/config.qa.properties";
                break;
            case "uat":
                path = "config/config.uat.properties";
                break;
            default:
                path = "config/config.qa.properties";
        }

        InputStream input = Thread.currentThread().getContextClassLoader().getResourceAsStream(path);
        if (input == null) {
            throw new RuntimeException("File not found!!");
        }
        try {
            //FileReader fp = new FileReader(configFile);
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
    //public static String getProperty(String key) {

        /*//create object of properties file
        Properties prop = new Properties();

        //load the file from location
        File ConfigFile = new File(System.getProperty("user.dir") + "//src//main//resources//config//config.properties");

        //read config file
        FileReader fp = new FileReader(ConfigFile);

        //give file to prop object
        prop.load(fp);

        return prop.getProperty(key); //we will pass from properties file which URI or which kwy i want to access in my test
        //that will pass when call method read its value & then return to calling method.
    }*/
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