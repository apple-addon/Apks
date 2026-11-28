package com.apple.android.music.typeadapter;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p163Hd.C1938a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ContentIdAdapter extends TypeAdapter<List<String>> {
    private static String parseObject(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        String strNextString = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("id")) {
                strNextString = jsonReader.nextString();
            } else if (strNextName.equals("entityId")) {
                strNextString = jsonReader.nextString();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return strNextString;
    }

    @Override // com.google.gson.TypeAdapter
    public List<String> read(JsonReader jsonReader) throws IOException {
        ArrayList arrayListM3234d = C1938a.m3234d(jsonReader);
        while (jsonReader.hasNext()) {
            if (jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                arrayListM3234d.add(parseObject(jsonReader));
            } else {
                arrayListM3234d.add(jsonReader.nextString());
            }
        }
        jsonReader.endArray();
        return arrayListM3234d;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, List<String> list) throws IOException {
        jsonWriter.beginArray();
        jsonWriter.beginObject();
        jsonWriter.endObject();
        jsonWriter.endArray();
    }
}
