package vn.rikkeipay.core.filter;

import io.opentelemetry.api.trace.Span;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Filter trích xuất TraceId từ OpenTelemetry và quản lý vòng đời SLF4J MDC.
 * Áp dụng chuẩn OncePerRequestFilter đảm bảo chỉ thực thi 1 lần trên mỗi request.
 */
@Component
public class TraceMdcFilter extends OncePerRequestFilter {

    private static final String TRACE_ID_KEY = "trace_id";
    private static final String INVALID_TRACE_ID = "00000000000000000000000000000000";

    @Override
    protected void doFilterInternal(HttpServletRequest request, 
                                    HttpServletResponse response, 
                                    FilterChain filterChain) throws ServletException, IOException {
        try {
            // Trích xuất traceId từ OpenTelemetry Span hiện tại
            String traceId = Span.current().getSpanContext().getTraceId();

            // Validate traceId hợp lệ (không null, có độ dài và không phải chuỗi rỗng mặc định)
            if (traceId != null && !traceId.isEmpty() && !traceId.equals(INVALID_TRACE_ID)) {
                MDC.put(TRACE_ID_KEY, traceId);
            }

            // BẮT BUỘC: Đẩy request đi tiếp trong chuỗi filterChain (phải nằm trong khối try)
            filterChain.doFilter(request, response);
            
        } finally {
            // BẮT BUỘC: Xóa dữ liệu MDC khi request kết thúc
            // Ngăn chặn Data Contamination (Nhiễm chéo log) và Memory Leak trên Tomcat Thread Pool
            MDC.clear(); // Có thể dùng MDC.remove(TRACE_ID_KEY) nếu muốn giữ lại các key khác
        }
    }
}
