@Component
public class TraceFilter implements Filter {

    public static final String TRACE_ID = "X-Trace-Id";

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;

        String traceId = req.getHeader(TRACE_ID);

        if (traceId == null) {
            traceId = UUID.randomUUID().toString();
        }

        MDC.put("traceId", traceId);

        HttpServletResponse res = (HttpServletResponse) response;
        res.setHeader(TRACE_ID, traceId);

        chain.doFilter(request, response);

        MDC.clear();
    }
}