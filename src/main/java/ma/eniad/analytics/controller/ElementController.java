package ma.eniad.analytics.controller;

import ma.eniad.analytics.dto.ElementStatisticsDTO;
import ma.eniad.analytics.service.ElementService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** F5 - GET /api/stats/elements?pvId= */
@RestController
@RequestMapping("/api/stats/elements")
public class ElementController {

    private final ElementService elementService;

    public ElementController(ElementService elementService) {
        this.elementService = elementService;
    }

    @GetMapping
    public ElementStatisticsDTO getStatistics(@RequestParam Long pvId) {
        return elementService.getStatistics(pvId);
    }
}
