package lopez.noa.evenMad.clients;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.time.Duration;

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
     * General method for app http requests
     *
     * @param uri desired
     */
    public HttpRequest getRequest(String uri) {
        return HttpRequest.newBuilder()
                .uri(URI.create(this.baseUrl + uri))
                .timeout(Duration.ofSeconds(20))
                .GET()
                .build();
    }
}
