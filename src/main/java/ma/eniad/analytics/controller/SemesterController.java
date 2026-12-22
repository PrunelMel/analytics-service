package ma.eniad.analytics.controller;

import ma.eniad.analytics.dto.SemesterStatisticsDTO;
import ma.eniad.analytics.service.SemesterService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** F7 - GET /api/stats/semestres?annee=&filiere=&semestre= */
@RestController
@RequestMapping("/api/stats/semestres")
public class SemesterController {

    private final SemesterService semesterService;

    public SemesterController(SemesterService semesterService) {
        this.semesterService = semesterService;
    }

    @GetMapping
    public SemesterStatisticsDTO getStatistics(@RequestParam String annee,
                                               @RequestParam String filiere,
                                               @RequestParam String semestre) {
        return semesterService.getStatistics(annee, filiere, semestre);
    }
}
