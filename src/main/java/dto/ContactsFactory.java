package dto;

import com.github.javafaker.Faker;

public class ContactsFactory {

    public static Contacts getContacts(String source) {
        Faker faker = new Faker();
        return new Contacts(faker.name().firstName(),
                faker.name().lastName(),
                faker.phoneNumber().phoneNumber(),
                faker.phoneNumber().phoneNumber(),
                faker.company().profession(),
                faker.company().profession(),
                faker.phoneNumber().phoneNumber(),
                faker.internet().emailAddress(),
                faker.address().streetAddress(),
                faker.address().city(),
                faker.address().cityPrefix(),
                faker.address().zipCode(),
                faker.address().country(),
                faker.address().streetAddress(),
                faker.address().city(),
                faker.address().cityPrefix(),
                faker.address().zipCode(),
                faker.address().country(),
                faker.lorem().paragraph(),
                source
        );
    }
}
