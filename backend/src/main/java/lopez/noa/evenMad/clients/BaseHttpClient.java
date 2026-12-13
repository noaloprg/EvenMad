package lopez.noa.evenMad.clients;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Map;

/**
 * Abstract class for inheritance for classes requesting data to APIs
 */
public abstract class BaseHttpClient {

    private final String baseUrl;
    private final String apiToken;
    private final HttpClient httpClient;

    public BaseHttpClient(String baseUrl, String apiToken) {
        this.baseUrl = baseUrl;
        this.apiToken = apiToken;
        // creates directly the httpclient
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(20))
                .followRedirects(HttpClient.Redirect.NORMAL)
                .version(HttpClient.Version.HTTP_2)
                .build();
        ;
    }

    public String getBaseUrl() {
        return baseUrl;
    }

    public String getApiToken() {
        return apiToken;
    }

    public HttpClient getHttpClient() {
        return this.httpClient;
    }

    /**
     *
     * @param uri
     * @param headers -> map of heather and value
     * @return body of petition, probably in a JSON format (String)
     */
    public String get(String uri, Map<String, String> headers) throws IOException, InterruptedException {
        // basic builder for any GET petition, without headers
        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(URI.create(this.baseUrl + uri))
                .timeout(Duration.ofSeconds(20))
                .GET();

        // checks if there are heathers
        if (headers != null) {
            // goes over every heather and asssigns it to the builder
            headers.forEach((key, value) -> builder.header(key, value));
        }

        HttpResponse<String> response = httpClient.send(builder.build(), HttpResponse.BodyHandlers.ofString());

        // TODO cambiar excepcion
        if (response.statusCode() < 200 || response.statusCode() >= 300) throw new IOException();

        return response.body();
    }
}
