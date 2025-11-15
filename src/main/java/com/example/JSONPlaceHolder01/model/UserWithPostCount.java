package com.example.JSONPlaceHolder01.model;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class UserWithPostCount extends User{
    private int postCount = 0;
}