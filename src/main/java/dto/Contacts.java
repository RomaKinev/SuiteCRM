package dto;

public class Contacts {

    private String firstName;
    private String lastName;
    private String officePhone;
    private String phone;
    private String jobTitle;
    private String department;
    private String fax;
    private String email;
    private String address;
    private String city;
    private String region;
    private String zipcode;
    private String country;
    private String address2;
    private String city2;
    private String region2;
    private String zipcode2;
    private String country2;
    private String description;
    private String source;

    public Contacts(String firstName, String lastName, String officePhone, String phone, String jobTitle, String department,
                    String fax, String email, String address, String city, String region, String zipcode, String country,
                    String address2, String city2, String region2, String zipcode2, String country2, String description, String source) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.officePhone = officePhone;
        this.phone = phone;
        this.jobTitle = jobTitle;
        this.department = department;
        this.fax = fax;
        this.email = email;
        this.address = address;
        this.city = city;
        this.region = region;
        this.zipcode = zipcode;
        this.country = country;
        this.address2 = address2;
        this.city2 = city2;
        this.region2 = region2;
        this.zipcode2 = zipcode2;
        this.country2 = country2;
        this.description = description;
        this.source = source;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getOfficePhone() {
        return officePhone;
    }

    public void setOfficePhone(String officePhone) {
        this.officePhone = officePhone;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getZipcode() {
        return zipcode;
    }

    public void setZipcode(String zipcode) {
        this.zipcode = zipcode;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getAddress2() {
        return address2;
    }

    public void setAddress2(String address2) {
        this.address2 = address2;
    }

    public String getCity2() {
        return city2;
    }

    public void setCity2(String city2) {
        this.city2 = city2;
    }

    public String getRegion2() {
        return region2;
    }

    public void setRegion2(String region2) {
        this.region2 = region2;
    }

    public String getZipcode2() {
        return zipcode2;
    }

    public void setZipcode2(String zipcode2) {
        this.zipcode2 = zipcode2;
    }

    public String getCountry2() {
        return country2;
    }

    public void setCountry2(String country2) {
        this.country2 = country2;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }
}
