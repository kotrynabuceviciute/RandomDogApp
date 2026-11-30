package com.example.api_atvaizdavimas.utilities;

import com.example.api_atvaizdavimas.parsers.DogJsonParser;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class ApiDataReader {
    public static String getValuesFromApi(String urlString) throws IOException {
        URL url = new URL(urlString);
        HttpURLConnection urlConnection = (HttpURLConnection) url.openConnection();
        try {
            InputStream inputStream = urlConnection.getInputStream();
            return DogJsonParser.getDogPicture(inputStream);
        } finally {
            urlConnection.disconnect();
        }
    }
}
