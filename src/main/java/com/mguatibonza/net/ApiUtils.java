package com.mguatibonza.net;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ApiUtils {
    private static final String API_ORS_KEY = ApiKeysLoader.getOpenRouteServices().replace("\"", "");
    private static final String DYNAMO_API_KEY = ApiKeysLoader.getDynamo();
    private static final HttpClient HTTP_CLIENT = HttpClient.newHttpClient();
    private static final String DIRECTIONS_URL = "https://api.heigit.org/openrouteservice/v2/directions/driving-car";
    private static final String GEOCODE_URL = "https://api.heigit.org/pelias/v1/search";

    public static short getKilometers(String departureCity, String arrivalCity) {
        short result = 0;
        try {
            String departureCoords = obtainCoords(departureCity);
            String arrivalCoords = obtainCoords(arrivalCity);
            if (!departureCoords.isEmpty() && !arrivalCoords.isEmpty()) {
                String routeUrl = DIRECTIONS_URL + "?api_key=" + API_ORS_KEY
                        + "&start=" + departureCoords + "&end=" + arrivalCoords;
                String jsonRoute = getPetition(routeUrl);
                Matcher matcher = Pattern.compile("\"distance\":([0-9.]+)").matcher(jsonRoute);
                if (matcher.find()) {
                    double distanceMeters = Double.parseDouble(matcher.group(1));
                    result = (short) Math.round(distanceMeters / 1000.0);
                }
            }
        } catch (Exception e) {
            result = -1;
        }
        return result;
    }

    private static String obtainCoords(String city) throws IOException, InterruptedException {
        String q = URLEncoder.encode(city + ", Colombia", StandardCharsets.UTF_8);
        String url = GEOCODE_URL + "?api_key=" + API_ORS_KEY + "&text=" + q + "&size=1";
        Matcher m = Pattern.compile("\"coordinates\":\\[([-0-9.]+),([-0-9.]+)\\]").matcher(getPetition(url));
        return m.find() ? m.group(1) + "," + m.group(2) : "";
    }

    static String getPetition(String url) throws IOException, InterruptedException {
        return HTTP_CLIENT.send(HttpRequest.newBuilder(URI.create(url)).build(), HttpResponse.BodyHandlers.ofString()).body();
    }
}
