package dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@AllArgsConstructor
@Data
@Builder
public class Account {

    @Builder.Default
    private String name = "Test";
    @Builder.Default
    private String phone = "";
    @Builder.Default
    private String fax = "";
    @Builder.Default
    private String website = "";
    @Builder.Default
    private String email = "";
    @Builder.Default
    private String street = "";
    @Builder.Default
    private String city = "";
    @Builder.Default
    private String region = "";
    @Builder.Default
    private String zipcode = "";
    @Builder.Default
    private String country = "";
    @Builder.Default
    private String street2 = "";
    @Builder.Default
    private String city2 = "";
    @Builder.Default
    private String region2 = "";
    @Builder.Default
    private String zipcode2 = "";
    @Builder.Default
    private String country2 = "";
    @Builder.Default
    private String description = "";
    @Builder.Default
    private String type = "";
    @Builder.Default
    private String industry = "";
}
