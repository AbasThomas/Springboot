package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private String name;
    private String email;

    public User(){}
        public User(String name, String email){
            this.name = name;
            this.email = email;
        }

        public Long getId(){
            return Id;
        }

        public String getName(){
        return name;
        }

        public String getEmail(){
        return email;
        }



}
