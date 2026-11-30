package com.example.api_atvaizdavimas.utilities;

import android.os.AsyncTask;

import java.io.IOException;

public class AsyncDataLoader extends AsyncTask<String, Void, String> {

    @Override
    protected String doInBackground(String... params) {
        try {
            return ApiDataReader.getValuesFromApi(params[0]);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
