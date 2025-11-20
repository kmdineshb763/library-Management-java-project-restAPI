package com.example.bookrestapi.dao;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.bookrestapi.model.*;
public interface BookRepo extends JpaRepository<Book,Long>{

}
