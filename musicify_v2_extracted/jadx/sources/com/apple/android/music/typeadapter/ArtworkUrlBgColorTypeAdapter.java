package com.apple.android.music.typeadapter;

import android.graphics.Color;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import p448w2.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ArtworkUrlBgColorTypeAdapter extends TypeAdapter<b<String, Integer>> {
    public static final String FIELD_NAME_BACKGROUND_COLOR = "bgColor";
    public static final String FIELD_NAME_URL = "url";

    @Override // com.google.gson.TypeAdapter
    public b<String, Integer> read(JsonReader jsonReader) throws IOException {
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
        return new b<>(strNextString, Integer.valueOf(color));
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, b<String, Integer> bVar) throws IOException {
        jsonWriter.beginObject();
        jsonWriter.name("url").value(bVar.f80194a);
        jsonWriter.name(FIELD_NAME_BACKGROUND_COLOR).value(bVar.f80195b);
        jsonWriter.endObject();
    }
}
