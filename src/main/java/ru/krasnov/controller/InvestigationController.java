package ru.krasnov.controller;



import java.util.List;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;





import ru.krasnov.model.InvestigationStage;
import ru.krasnov.service.InvestigationService;

@Controller 
@RequestMapping ("/investigations")
public class InvestigationController {
  
    
    private final InvestigationService investigationService;
    public InvestigationController(InvestigationService investigationService){
        this.investigationService=investigationService;
       
  
    }
    @GetMapping 
    public String index(Model model){
        model.addAttribute("investigations",investigationService.findAll());
        model.addAttribute("attempts",investigationService.getTotalAttempts());
        return "investigations/index";
    }
    @GetMapping ("/{id}")
    public String show(@PathVariable ("id") int id,Model model){
        model.addAttribute("investigation",investigationService.findbyIdInvestigation(id));
        
        model.addAttribute("investigationPersons",investigationService.findPersonByInvestigationId(id));

        List<InvestigationStage> stages=investigationService.findStagesByInvestigationId(id);
        model.addAttribute("stages",stages);

      model.addAttribute("answersByStage", investigationService.findAnswersByInvestigationId(id));
      model.addAttribute("evidence",investigationService.findAllEvidencesByInvestigationId(id));

            
            

        
        return "investigations/show";
    }
    @PostMapping ("/{investigationId}/stages/{stageId}/answer")
    
    public String checkAnswer(@PathVariable ("investigationId")int investigationId,@PathVariable("stageId") int stageId,
    @RequestParam ("answerId") int answerId,RedirectAttributes redirectAttributes){
            boolean correct=investigationService.submitAnswer(investigationId, stageId, answerId);
            redirectAttributes.addFlashAttribute("answerCorrect",correct);

            return "redirect:/investigations/"+investigationId;
        
    }
    @PatchMapping("/{investigationId}/evidence/{evidenceId}")
    public String lookAtEvidence(@PathVariable ("investigationId") int investigationId,@PathVariable ("evidenceId")int evidenceId){
        investigationService.markAsExamined(evidenceId);
        return "redirect:/investigations/"+investigationId;
    }


    
}
