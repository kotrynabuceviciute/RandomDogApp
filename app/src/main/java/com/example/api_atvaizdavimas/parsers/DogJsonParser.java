package com.example.api_atvaizdavimas.parsers;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class DogJsonParser {
    public static String getDogPicture(InputStream stream) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        StringBuilder data = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            data.append(line);
        }

        String result = "";
        try {
            JSONObject jData = new JSONObject(data.toString());
            String messageString = jData.getString("message");
            String statusString = jData.getString("status");
            result = messageString;
        } catch (JSONException e) {
            e.printStackTrace();
        }

        return result;
    }
}