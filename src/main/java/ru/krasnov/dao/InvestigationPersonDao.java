package ru.krasnov.dao;

import java.util.List;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ru.krasnov.model.InvestigationPerson;
@Repository 
public class InvestigationPersonDao {
     
    private final JdbcTemplate jdbcTemplate;
    public InvestigationPersonDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        
    }
    public List<InvestigationPerson> findByInvestigationId(int investigationId){
        return jdbcTemplate.query("SELECT * FROM investigation_person WHERE investigation_id=?",new BeanPropertyRowMapper<>(InvestigationPerson.class), investigationId);
    }
}
