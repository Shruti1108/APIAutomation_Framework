package util.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.util.POJO.Records.userLoginRecord;

import java.io.InputStream;

public class objectJsonMapper {
    public static void main(String[] args) {

        InputStream inputStream = null;
        try {
            inputStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("userlogin.json");
            //InputStreamReader inputstreamreader = new InputStreamReader(inputStream);

            ObjectMapper mapper = new ObjectMapper();
            /*//here mapped json file to POJO/Record for single record
            userLoginRecord usingLoginRecord = mapper.readValue(inputStream,userLoginRecord.class);
            System.out.println(usingLoginRecord);
            System.out.println(usingLoginRecord.username());
            System.out.println(usingLoginRecord.password());
*/
            //to map json array with POJO
            userLoginRecord[] loginRecord = mapper.readValue(inputStream, userLoginRecord[].class); //map multiple array with pojo
            System.out.println(loginRecord); //gives hashvalue

            for (userLoginRecord u : loginRecord) {
                System.out.println(u);
                System.out.println(u.username());
                System.out.println(u.password());
            }


        } catch (Exception e) {
            e.printStackTrace();
        }


    }
}
