package com.example.agenda;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public final class ContacteStorage {

    private static final String PREFS_NAME = "agenda_contactes_prefs";
    private static final String KEY_CONTACTES = "contactes_json";

    private ContacteStorage() {
    }

    public static boolean hasSavedContactes(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        return prefs.contains(KEY_CONTACTES);
    }

    public static List<Contacte> loadContactes(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String json = prefs.getString(KEY_CONTACTES, "[]");
        List<Contacte> contactes = new ArrayList<>();

        try {
            JSONArray array = new JSONArray(json);
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                contactes.add(new Contacte(
                        obj.optString("nom", ""),
                        obj.optString("cognom", ""),
                        obj.optString("adreca", ""),
                        obj.optString("telefon", ""),
                        obj.optString("mail", ""),
                        obj.optString("dataNaixement", "")
                ));
            }
        } catch (JSONException ignored) {
            // Return empty list if stored JSON is malformed.
        }

        return contactes;
    }

    public static void saveContactes(Context context, List<Contacte> contactes) {
        JSONArray array = new JSONArray();
        for (Contacte contacte : contactes) {
            JSONObject obj = new JSONObject();
            try {
                obj.put("nom", contacte.getNom());
                obj.put("cognom", contacte.getCognom());
                obj.put("adreca", contacte.getAdreca());
                obj.put("telefon", contacte.getTelefon());
                obj.put("mail", contacte.getMail());
                obj.put("dataNaixement", contacte.getDataNaixement());
                array.put(obj);
            } catch (JSONException ignored) {
            }
        }

        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        prefs.edit().putString(KEY_CONTACTES, array.toString()).apply();
    }
}
