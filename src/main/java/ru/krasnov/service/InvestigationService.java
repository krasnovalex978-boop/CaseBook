package ru.krasnov.service;

import java.util.List;
import java.util.Map;

import java.util.stream.Collectors;

import org.springframework.stereotype.Service;


import ru.krasnov.dao.AnswerOptionDao;
import ru.krasnov.dao.EvidenceDao;
import ru.krasnov.dao.InvestigationDao;
import ru.krasnov.dao.InvestigationPersonDao;
import ru.krasnov.dao.InvestigationStageDao;
import ru.krasnov.exception.NotFoundException;
import ru.krasnov.model.AnswerOption;
import ru.krasnov.model.Evidence;
import ru.krasnov.model.Investigation;
import ru.krasnov.model.InvestigationPerson;
import ru.krasnov.model.InvestigationStage;

@Service 
public class InvestigationService {
  
    private final InvestigationDao investigationDao;
    private final InvestigationPersonDao investigationPersonDao;
    private final InvestigationStageDao investigationStageDao;
    private final AnswerOptionDao answerOptionDao;
    private final EvidenceDao evidenceDao;
    
    public InvestigationService(InvestigationDao investigationDao,InvestigationPersonDao investigationPersonDao,
        InvestigationStageDao investigationStageDao,AnswerOptionDao answerOptionDao,EvidenceDao evidenceDao)
    {
        this.investigationDao=investigationDao;
        this.investigationPersonDao=investigationPersonDao;
        this.investigationStageDao=investigationStageDao;
        this.answerOptionDao=answerOptionDao;
        this.evidenceDao=evidenceDao;
       
    }
    public List<Investigation> findAll(){
        return investigationDao.findAll();
    }
    public Investigation findbyIdInvestigation(int id){
        return investigationDao.findById(id).orElseThrow(()-> new NotFoundException("This page didn't find.404"));
    }
    public List<InvestigationPerson> findPersonByInvestigationId(int investigationId){
        return investigationPersonDao.findByInvestigationId(investigationId);
    }
    public List<InvestigationStage> findStagesByInvestigationId(int investigationId){
        return  investigationStageDao.findByInvestigationId(investigationId);
    }
    public List<AnswerOption> findAnswersByStageId(int stageId){
        return answerOptionDao.findAnswersByStageId(stageId);
    }
    public boolean isCorrectAnswer(int stageId,int answerId){
        return answerOptionDao.isCorrectAnswer(stageId, answerId);

    }
    public Map<Integer, List<AnswerOption>> findAnswersByInvestigationId(int investigationId){
        return answerOptionDao.findAnswersByInvestigationId(investigationId).stream().collect(Collectors.groupingBy(AnswerOption::getStageId));
    }
    public List<Evidence> findAllEvidencesByInvestigationId(int investigationId){
        return evidenceDao.findAllEvidencesByInvestigationId(investigationId);
    }
    public void markAsExamined(int id){
        if(!evidenceDao.existsById(id)){
            throw new NotFoundException("Evidence not found");
        }
        evidenceDao.markAsExamined(id);
    }
    
    public boolean submitAnswer(int investigationId,int stageId,int answerId){
        boolean correct=answerOptionDao.isCorrectAnswer(stageId, answerId);
        
        if(correct){
            investigationStageDao.markAsCompleted(stageId);
            int count=investigationStageDao.countIncompletedStages(investigationId);
            if(count==0){
                 investigationDao.updateStatus(investigationId);
            }
        } else {
            investigationStageDao.incrementAttempts(stageId);
        }
         return correct;
    }
    public int getTotalAttempts(){
        return  investigationStageDao.getTotalAttempts();
    }

    


    
}
