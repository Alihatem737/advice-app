package com.adviceapp.advice_app.dto;

import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import com.adviceapp.advice_app.repositry.advicerepositry;
import com.adviceapp.advice_app.entity.adviceentity;





@Data
public class adviceresponse {

    private Long id ;
    private String text;
}
