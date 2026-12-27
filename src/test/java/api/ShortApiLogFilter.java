package api;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

// Logs each API call without printing headers or request bodies.
public class ShortApiLogFilter implements Filter {

    @Override
    public Response filter(
            FilterableRequestSpecification request,
            FilterableResponseSpecification responseSpec,
            FilterContext context) {

        String method = request.getMethod();
        String path = request.getUserDefinedPath();

        // Remove query parameters from the log.
        if (path == null) {
            path = "[endpoint]";
        }
        path = path.split("\\?", 2)[0];

        long start = System.nanoTime();

        try {
            Response response = context.next(request, responseSpec);
            long ms = (System.nanoTime() - start) / 1_000_000;

            System.out.println("[API] " + method + " " + path
                    + " -> " + response.statusCode()
                    + " | " + ms + " ms");

            return response;
        } catch (RuntimeException e) {
            System.out.println("[API] " + method + " " + path
                    + " -> " + e.getClass().getSimpleName());
            throw e;
        }
    }
}