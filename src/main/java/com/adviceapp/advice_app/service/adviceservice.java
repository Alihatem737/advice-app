package com.adviceapp.advice_app.service;

import com.adviceapp.advice_app.dto.adviceresponse;
import com.adviceapp.advice_app.entity.adviceentity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.adviceapp.advice_app.repositry.advicerepositry;

import java.util.List;
@Service
public class adviceservice {

    @Autowired
    public advicerepositry advicerepositry;



        public adviceresponse getrandomadvice (){
            List<adviceentity> all = advicerepositry.findAll();



            int randomindex = (int) (Math.random() * all.size());

            adviceentity randomadvice = all.get(randomindex);

            adviceresponse response = new adviceresponse();
            response.setId(randomadvice.getId());
            response.setText(randomadvice.getText());


            return response;

    }
}
