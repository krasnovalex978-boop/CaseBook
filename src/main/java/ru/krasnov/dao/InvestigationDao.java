package ru.krasnov.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import org.springframework.stereotype.Repository;

import ru.krasnov.model.Investigation;


@Repository 
public class InvestigationDao {

    private final JdbcTemplate jdbcTemplate;
    public InvestigationDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        
    }
    
    public List<Investigation> findAll(){
        return jdbcTemplate.query("SELECT * FROM Investigation", new BeanPropertyRowMapper<>(Investigation.class));
    }
    public  Optional<Investigation> findById(int id){
        return jdbcTemplate.query("SELECT * FROM Investigation WHERE id =?", new Object[]{id},
                new BeanPropertyRowMapper<>(Investigation.class)).stream().findAny();
    }
    public void updateStatus(int investigatonId){
        jdbcTemplate.update("UPDATE investigation SET status='COMPLETED' WHERE id=?",investigatonId);
    }
    

}
