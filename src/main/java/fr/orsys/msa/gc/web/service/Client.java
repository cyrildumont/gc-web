package fr.orsys.msa.gc.web.service;


import lombok.Data;

@Data

public class Client {

    private Integer id;
    private String lastname;
    private String firstname;
    private String city;
    private String zipCode;
    private String address;

}
