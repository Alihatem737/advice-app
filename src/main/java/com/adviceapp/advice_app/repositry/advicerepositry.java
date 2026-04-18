package com.adviceapp.advice_app.repositry;

import org.springframework.data.jpa.repository.JpaRepository;
import com.adviceapp.advice_app.entity.adviceentity;

public interface advicerepositry extends JpaRepository<adviceentity , Long> {


}
