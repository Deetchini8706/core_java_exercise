import java.net.URI;
import java.net.http.*;
import java.net.http.HttpResponse.BodyHandlers;

public class exercise_36 {
    public static void main(String[] args) throws Exception {
        String url = "https://api.github.com/users/octocat";

        HttpClient  client  = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "application/vnd.github.v3+json")
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, BodyHandlers.ofString());

        System.out.println("Status Code : " + response.statusCode());
        System.out.println("Response Body:");
        System.out.println(response.body());
    }
}