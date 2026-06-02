package com.nexbrain.test.controller;

import com.nexbrain.test.entity.Visitor;
import com.nexbrain.test.repository.VisitorRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/visitor")
public class VisitorController {

    private final VisitorRepository visitorRepository;

    public VisitorController(VisitorRepository visitorRepository) {
        this.visitorRepository = visitorRepository;
    }

    @GetMapping("/stats")
    public List<Visitor> getStats() {
        // 데이터베이스에서 오늘 날짜의 페이지별 뷰 카운트 현황 조회 후 반환
        return visitorRepository.findByVisitDate(LocalDate.now());
    }
}
