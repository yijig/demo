package com.example.democss.model;

import jakarta.persistence.*;
import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;


@Entity
@Table(name = "member")
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    private String account;

    private String email;

    private String name;
    

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date birthday;

    private String password;

    private String telephone;

    private String address;

    private char gender; 
    
    private String role;

   

    // getter / setter
   
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    
    public String getAccount() { return account; }
    public void setAccount(String account) { this.account = account; }
    
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
 
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    
    public Date getBirthday() { return birthday; }
    public void setBirthday(Date birthday) { this.birthday = birthday; }

    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    
    public char getGender() { return gender; }
    public void setGender(char gender) { this.gender = gender; }

     public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }





}