
package util.POJO;

import java.util.List;

public class plainPojoClass {

    // 1. when JSON is simple "name": "shruti"

    private String name;

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    /// ////////////////////////////////////////////////////////////////////////

    //2. When json is in format of "language": ["java", "python", "c++"]

    private List<String> language;

    public List<String> getLanguage()
    {
        return language;
    }

    public void setLanguage(List<String> language)
    {
        this.language =  language;
    }

    /// /////////////////////////////////////////////////////////////////////////

    //3. nested json
    private List<city> city;

    public List<city> getCity()
    {
        return city;
    }
    public void setCity(List<city> city)
    {
        this.city= city;
    }

    public static class city
    {
        private String cname;
        private String temp;

        public String getCname()
        {
            return cname;
        }

        public void setCname(String cname)
        {
            this.cname = cname;
        }
        public String getTemp()
        {
            return temp;
        }

        public void setTemp(String temp)
        {
            this.temp = temp;
        }
    }

}

// 3 when json is in nested format "City\": [\n" +
//                "        {\n" +
//                "            \"Name\": \"bangalore\",\n" +
//                "            \"Temperature\": \"30\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"Name\": \"delhi\",\n" +
//                "            \"Temperature\": \"40\"\n" +
//                "        }\n"
// we have to create class to call the getter & setters for cname & temp

