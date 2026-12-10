package ru.krasnov.dao;

import java.util.List;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ru.krasnov.model.InvestigationStage;

@Repository 
public class InvestigationStageDao {
    private final JdbcTemplate jdbcTemplate;
    
    public InvestigationStageDao(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate=jdbcTemplate;
    }
    public List<InvestigationStage> findByInvestigationId(int investigationId){
        return jdbcTemplate.query("SELECT * FROM investigation_stage WHERE investigation_id=? ORDER BY stage_number",
         new BeanPropertyRowMapper<>(InvestigationStage.class),investigationId);



    }
    public void markAsCompleted(int stageId){
        jdbcTemplate.update("UPDATE investigation_stage SET completed=TRUE WHERE id=? ",stageId);
    }
    public int countIncompletedStages(int investigationId){
        Integer count= jdbcTemplate.queryForObject("SELECT COUNT(*) FROM investigation_stage WHERE completed=FALSE AND investigation_id=?",Integer.class,
        investigationId);
         return count!=null ? count:0;




    }
    public void incrementAttempts(int stageId){
        jdbcTemplate.update("UPDATE investigation_stage SET attempts=attempts+1 WHERE id=?",stageId);
    }
    public int getTotalAttempts(){
        Integer total = jdbcTemplate.queryForObject("SELECT COALESCE(SUM(attempts), 0) FROM investigation_stage", Integer.class);
        return total != null ? total : 0;
    }

    
}
