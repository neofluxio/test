package com.nexbrain.test.repository;

import com.nexbrain.test.entity.Visitor;
import com.nexbrain.test.entity.VisitorId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

public interface VisitorRepository extends JpaRepository<Visitor, VisitorId> {

    @Transactional
    @Modifying
    @Query(value = "INSERT INTO visitor_count (visit_date, page_path, count) " +
            "VALUES (:visitDate, :pagePath, 1) " +
            "ON DUPLICATE KEY UPDATE count = count + 1", nativeQuery = true)
    void saveOrUpdateCount(@Param("visitDate") LocalDate visitDate, @Param("pagePath") String pagePath);

    // 오늘 날짜에 해당하는 모든 페이지 통계 조회
    List<Visitor> findByVisitDate(LocalDate visitDate);
}