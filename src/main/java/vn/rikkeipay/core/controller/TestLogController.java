package vn.rikkeipay.core.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.rikkeipay.core.service.TestLogService;

@Slf4j
@RestController
@RequestMapping("/api/test-log")
@RequiredArgsConstructor
public class TestLogController {

    private final TestLogService testLogService;

    @GetMapping
    public ResponseEntity<String> executeLogTest() {
        // trace_id đã được chèn vào MDC tại TraceMdcFilter trước khi chạm đến Controller
        log.info("Tiếp nhận request mới tại Controller, chuẩn bị chuyển xuống Service.");
        
        testLogService.processTransaction();
        
        log.info("Hoàn tất quy trình xử lý tại Controller, chuẩn bị trả về Client.");
        return ResponseEntity.ok("Kiểm tra log thành công. Vui lòng xem Console!");
    }
}
