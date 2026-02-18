package com.myapp.pojo;

import lombok.Data;

@Data
public class ErrorRes {

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
    private String status;
    private String message;

}
