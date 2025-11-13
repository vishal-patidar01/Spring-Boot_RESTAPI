package com.vishal.learning.week1.introductionToSpringBoot.advices;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Apiresponse<T> {

//    @JsonFormat(Pattern = "hh-mm-ss dd-mm-yy")
//    @JsonFormat(pattern = "HH:mm:ss dd-MM-yyyy")
    private LocalDateTime timeStamp;
    private T data;
    private ApiError error;

    public Apiresponse() {
        this.timeStamp = LocalDateTime.now();
    }

    public Apiresponse(T data) {
        this();
        this.data = data;
    }

    public Apiresponse(ApiError error) {
        this();
        this.error = error;
    }
}
