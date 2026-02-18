package com.myapp.pojo;

import lombok.Data;

@Data
public class CommentRes {

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
    private Integer id;
    private String text;
    private String userName; // only username
}
