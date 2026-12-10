package ru.krasnov.dao;

import java.util.List;


import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ru.krasnov.model.AnswerOption;

@Repository 
public class AnswerOptionDao {
    
    private final JdbcTemplate jdbcTemplate;

    public AnswerOptionDao(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate=jdbcTemplate;
       
    }
    public List<AnswerOption> findAnswersByStageId(int stageId){
        return jdbcTemplate.query("SELECT id,answer_text FROM answer_option WHERE stage_id=?",
        new BeanPropertyRowMapper<>(AnswerOption.class),stageId);

    }
    public boolean isCorrectAnswer(int stageId, int answerId){
        return  jdbcTemplate.queryForObject("SELECT EXISTS(SELECT 1 FROM answer_option WHERE id=? and stage_id=? and correct=TRUE)",
        Boolean.class,answerId,stageId);

    }
    public List<AnswerOption> findAnswersByInvestigationId(int investigationId){
        return jdbcTemplate.query("SELECT ao.id,answer_text,ao.stage_id FROM answer_option ao JOIN investigation_stage s ON ao.stage_id=s.id WHERE investigation_id=?", 
        new BeanPropertyRowMapper<>(AnswerOption.class),investigationId);
    }

    

}
