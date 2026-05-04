package api.model.request;

public class SignUpRequest_withBuilder {

    private String username;
    private String password;
    private String email;
    private String firstName;
    private String  lastNames;
    private String mobileNumber;


    public SignUpRequest_withBuilder(String username, String password, String email, String firstName, String lastNames, String mobileNumber) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.firstName = firstName;
        this.lastNames = lastNames;
        this.mobileNumber = mobileNumber;
    }

    @Override
    public String toString() {
        return "SignUpRequest{" +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", email='" + email + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastNames='" + lastNames + '\'' +
                ", mobileNumber=" + mobileNumber +
                '}';
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getLastNames() {
        return lastNames;
    }

    public void setLastNames(String lastNames) {
        this.lastNames = lastNames;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public static class Builder
    {
        private String username;
        private String password;
        private String email;
        private String firstName;
        private String  lastNames;
        private String mobileNumber;

        public Builder username(String username)
        {
            this.username = username;
            return this; //return current class object
        }
        public Builder password(String password)
        {
            this.password = password;
            return this; //return current class object
        }
        public Builder email(String email)
        {
            this.email = email;
            return this; //return current class object
        }
        public Builder firstName(String firstName)
        {
            this.firstName = firstName;
            return this; //return current class object
        }
        public Builder lastNames(String lastNames)
        {
            this.lastNames = lastNames;
            return this; //return current class object
        }
        public Builder mobileNumber(String mobileNumber)
        {
            this.mobileNumber = mobileNumber;
            return this; //return current class object
        }

        public SignUpRequest_withBuilder build()
        {
            //SignUpRequest_withBuilder req = new SignUpRequest_withBuilder( username,  password,  email,  firstName,  lastNames,  mobileNumber);
            //turn SignUpRequest_withBuilder;
            SignUpRequest_withBuilder req = new SignUpRequest_withBuilder(username,  password,  email,  firstName,  lastNames,  mobileNumber);
            return req;

        }
    }


}

// We can use POJO constructor to pass the parameter & we need to remember the order of the param we have passed in case f 10-15 params
// but if we use builder it allow us to add the parameter flexible at any order
