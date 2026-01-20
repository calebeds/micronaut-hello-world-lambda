package me.calebeoliveira;
import io.micronaut.function.aws.MicronautRequestHandler;
import io.micronaut.json.JsonMapper;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyResponseEvent;
import jakarta.inject.Inject;

import java.util.Collections;
import java.util.Map;

public class FunctionRequestHandler extends MicronautRequestHandler<APIGatewayProxyRequestEvent, APIGatewayProxyResponseEvent> {

    @Inject
    JsonMapper objectMapper;

    @Override
    public APIGatewayProxyResponseEvent execute(APIGatewayProxyRequestEvent input) {
        APIGatewayProxyResponseEvent response = new APIGatewayProxyResponseEvent();

        try {
            // Log the incoming request
            System.out.println("HTTP Method: " + input.getHttpMethod());
            System.out.println("Path: " + input.getPath());
            System.out.println("Body: " + input.getBody());

            // Create response
            Map<String, String> responseBody = Collections.singletonMap("message", "Hello World");
            String jsonResponse = objectMapper.writeValueAsString(responseBody);

            response.setStatusCode(200);
            response.setBody(jsonResponse);
            response.setHeaders(Collections.singletonMap("Content-Type", "application/json"));

        } catch (Exception e) {
            response.setStatusCode(500);
            response.setBody("{\"error\":\"Internal Server Error\"}");
        }

        return response;
    }
}