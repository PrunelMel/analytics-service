package ma.eniad.analytics.controller;

import ma.eniad.analytics.dto.GradeStatisticsDTO;
import ma.eniad.analytics.service.GradeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** F6 - GET /api/stats/elements/{code}/distribution?pvId= */
@RestController
@RequestMapping("/api/stats/elements")
public class GradeController {

    private final GradeService gradeService;

    public GradeController(GradeService gradeService) {
        this.gradeService = gradeService;
    }

    @GetMapping("/{code}/distribution")
    public GradeStatisticsDTO getDistribution(@PathVariable String code, @RequestParam Long pvId) {
        return gradeService.getDistribution(code, pvId);
    }
}
