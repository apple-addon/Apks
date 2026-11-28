package com.apple.android.music.typeadapter;

import com.apple.android.music.model.Contact;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ContactRecommendationTypeAdapter extends TypeAdapter<List<Contact>> {
    List<Contact> recommendedContacts = new ArrayList();

    @Override // com.google.gson.TypeAdapter
    public List<Contact> read(JsonReader jsonReader) throws IOException {
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return this.recommendedContacts;
        }
        Gson gson = new Gson();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("contacts") || strNextName.equals("friends")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    this.recommendedContacts.add((Contact) gson.fromJson(jsonReader, Contact.class));
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return this.recommendedContacts;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, List<Contact> list) throws IOException {
        jsonWriter.beginArray();
        jsonWriter.beginObject();
        jsonWriter.endObject();
        jsonWriter.endArray();
    }
}
