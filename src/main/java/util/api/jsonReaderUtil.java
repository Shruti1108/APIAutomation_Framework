package util.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.util.POJO.Records.userLoginRecord;
import org.apache.poi.ss.formula.functions.T;

import java.io.InputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class jsonReaderUtil {


    private jsonReaderUtil() {
    }

    public static Iterator<userLoginRecord> readJson(String filepath) {
        InputStream inputStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("userlogin.json");
        ObjectMapper mapper = new ObjectMapper();
        userLoginRecord[] loginRecordArray ;
        List<userLoginRecord> userLoginlist=null;
        try {
            loginRecordArray= mapper.readValue(inputStream, userLoginRecord[].class);
            userLoginlist = Arrays.asList(loginRecordArray);//convert array to string to use iterate
            //map multiple array with pojo
        } catch (Exception e) {
            e.printStackTrace();
        }
        return userLoginlist.iterator();
    }

    //make generic method
    public static Iterator<T> readJsonGeneric(String filepath, Class<userLoginRecord[]> classType) {
        InputStream inputStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("userlogin.json");
        ObjectMapper mapper = new ObjectMapper();
        T[] loginRecordArray1 ;
        List<T> userLoginlist=null;
        try {
           // <T>= mapper.readValue(inputStream, classType);
            //userLoginlist = Arrays.asList(loginRecordArray1);//convert array to string to use iterate
            //map multiple array with pojo
        } catch (Exception e) {
            e.printStackTrace();
        }
        return userLoginlist.iterator();
    }

}

/// ////////// Steps to create utility
// 1. if you are reading any file pass it into method signature
//Make Methods static & should return
//create private clas constructor to restrict object creation
// declare repetative variable as instance variable as Final static
//make method as generic to accept type of data
