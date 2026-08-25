package vn.rikkeipay.core.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class TestLogService {

    public void processTransaction() {
        // Log tại tầng Service sẽ tự động kế thừa trace_id từ MDC do chung Thread thực thi
        log.info("Bắt đầu xử lý nghiệp vụ giao dịch tại Service...");
        
        // Mô phỏng delay xử lý logic
        try {
            Thread.sleep(50); 
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Tiến trình bị gián đoạn", e);
        }
        
        log.info("Xử lý nghiệp vụ giao dịch thành công.");
    }
}
