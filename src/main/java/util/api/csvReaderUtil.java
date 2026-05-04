package util.api;

import com.opencsv.CSVReader;
import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import com.util.POJO.userLogin_withoutBean;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class csvReaderUtil {

    private csvReaderUtil() {
    }

    //this method is enhahncemnet of below 2 where make type as generic so we should not be able to cratinh any methods
    /*public static <T> Iterator<T> loadCSVFile(String pathOFCsvFile, Class<T> bean) {

        InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream(pathOFCsvFile);
        InputStreamReader isr = new InputStreamReader(is);
        CSVReader csvReader = new CSVReader(isr);

        CsvToBean<T> ctb = new CsvToBeanBuilder(csvReader)
                .withType(bean)
                .withIgnoreEmptyLine(true)
                .build();

        List<T> list = ctb.parse();
        return list.iterator();

    }*/

    public static void loadOnlyCSVFile(String filePath) {
        List<String[]> list = new ArrayList<>();
        InputStream ip = Thread.currentThread().getContextClassLoader().getResourceAsStream(filePath);
        InputStreamReader isr = new InputStreamReader(ip);
        CSVReader csvReader = new CSVReader(isr);

        try {
            list = csvReader.readAll();
        } catch (Exception e) {
            e.printStackTrace();
        }

        for (String[] data : list) {
            System.out.println(data[0]);
            System.out.println(data[1]);
        }
    }

    public static void loadCSVFileMapToPojo(String filepath) {
        InputStream ip = Thread.currentThread().getContextClassLoader().getResourceAsStream(filepath);
        InputStreamReader isr = new InputStreamReader(ip);
        CSVReader csvReader = new CSVReader(isr);
        List<userLogin_withoutBean> list = null;

        //CsvToBean - convert CSV to POJO
        CsvToBean<userLogin_withoutBean> csvToBean = new CsvToBeanBuilder(csvReader)
                .withType(userLogin_withoutBean.class) //become a userPOJO type class
                .withIgnoreEmptyLine(true)
                .build();
        try {
            list = csvToBean.parse();
            /*for (userPOJO userPOJO : list) {
                System.out.println(userPOJO);
            }*/
            System.out.println(list.get(0));
            System.out.println(list.get(0).getUsername());
            System.out.println(list.get(0).getPassword());
        } catch (Exception e) {
            e.printStackTrace();
        }


    }

}
