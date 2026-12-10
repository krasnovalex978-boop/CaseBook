package ru.krasnov.dao;

import java.util.List;


import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ru.krasnov.model.Evidence;

@Repository 
public class EvidenceDao {
    private final JdbcTemplate jdbcTemplate;
    public EvidenceDao(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate=jdbcTemplate;
    }
    public List<Evidence> findAllEvidencesByInvestigationId(int investigationId){
        return jdbcTemplate.query("SELECT * FROM evidence WHERE investigation_id=?",new BeanPropertyRowMapper<>(Evidence.class),
    investigationId);
    }
    public boolean existsById(int id){
        return jdbcTemplate.queryForObject("SELECT EXISTS(SELECT 1 FROM evidence WHERE id=?)",
        Boolean.class,id);
        
    }
    public void markAsExamined(int id){
        jdbcTemplate.update("UPDATE evidence SET examined=TRUE WHERE id=?",id);
    }

    
}
