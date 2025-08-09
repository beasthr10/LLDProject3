package com.beasthr10.lldproject3.models;


import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity(name = "Movies")
public class Movie extends BaseModel{
    private String name;
    //will add more fields later like description, cast, etc.


}
