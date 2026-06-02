package com.nexbrain.test.config;

import com.nexbrain.test.repository.VisitorRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import java.time.LocalDate;

@Component
public class PageCountInterceptor implements HandlerInterceptor {

    private static final Logger log = LoggerFactory.getLogger(PageCountInterceptor.class);
    private final VisitorRepository visitorRepository;

    // 생성자 주입 방식 사용 (@Autowired 대신 권장)
    public PageCountInterceptor(VisitorRepository visitorRepository) {
        this.visitorRepository = visitorRepository;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        String uri = request.getRequestURI();
        LocalDate today = LocalDate.now();

        // 정적 리소스나 에러 요청은 카운트에서 제외
        if (uri.startsWith("/error") || uri.startsWith("/css") || uri.startsWith("/js")
                || uri.startsWith("/favicon.ico")) {
            return true;
        }

        try {
            // 단일 UPSERT 쿼리로 동시성 이슈를 극복하며 1개의 쿼리로 처리
            visitorRepository.saveOrUpdateCount(today, uri);
        } catch (Exception e) {
            // DB 장애가 전체 서비스 장애(500 에러)로 전파되지 않도록 예외 차단
            log.error("페이지 카운트 갱신 중 에러 발생: URI={}, Error={}", uri, e.getMessage());
        }

        return true; // 에러가 나더라도 사용자 서비스 이용은 정상 진행되어야 함
    }
}
