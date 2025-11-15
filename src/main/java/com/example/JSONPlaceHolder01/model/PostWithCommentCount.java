package com.example.JSONPlaceHolder01.model;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class PostWithCommentCount extends Post {
    private int commentCount = 0;
}