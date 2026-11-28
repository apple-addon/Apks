package com.apple.android.music.typeadapter;

import android.graphics.Color;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import p922w2.C24287b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ArtworkUrlBgColorTypeAdapter extends TypeAdapter<C24287b<String, Integer>> {
    public static final String FIELD_NAME_BACKGROUND_COLOR = "bgColor";
    public static final String FIELD_NAME_URL = "url";

    @Override // com.google.gson.TypeAdapter
    public C24287b<String, Integer> read(JsonReader jsonReader) throws IOException {
        String strNextString = null;
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return null;
        }
        jsonReader.beginObject();
        int color = 0;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("url".equals(strNextName)) {
                strNextString = jsonReader.nextString();
            } else if (FIELD_NAME_BACKGROUND_COLOR.equals(strNextName)) {
                color = Color.parseColor("#" + jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return new C24287b<>(strNextString, Integer.valueOf(color));
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, C24287b<String, Integer> c24287b) throws IOException {
        jsonWriter.beginObject();
        jsonWriter.name("url").value(c24287b.f82021a);
        jsonWriter.name(FIELD_NAME_BACKGROUND_COLOR).value(c24287b.f82022b);
        jsonWriter.endObject();
    }
}
