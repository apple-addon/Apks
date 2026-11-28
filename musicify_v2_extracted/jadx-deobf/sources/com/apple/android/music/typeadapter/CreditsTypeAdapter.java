package com.apple.android.music.typeadapter;

import com.apple.android.music.model.Link;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p163Hd.C1938a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class CreditsTypeAdapter extends TypeAdapter<Map<String, List<Link>>> {
    private LinkedHashMap<String, List<Link>> creditsMap = new LinkedHashMap<>();

    private List<Link> readLink(JsonReader jsonReader) throws IOException {
        String strNextOptionalString = null;
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return null;
        }
        ArrayList arrayListM3234d = C1938a.m3234d(jsonReader);
        String strNextOptionalString2 = null;
        while (jsonReader.hasNext()) {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if ("url".equals(strNextName)) {
                    strNextOptionalString2 = TypeAdapterUtil.nextOptionalString(jsonReader);
                } else if ("name".equals(strNextName)) {
                    strNextOptionalString = TypeAdapterUtil.nextOptionalString(jsonReader);
                } else {
                    jsonReader.skipValue();
                }
            }
            Link link = new Link();
            link.setLabel(strNextOptionalString);
            link.setUrl(strNextOptionalString2);
            arrayListM3234d.add(link);
            jsonReader.endObject();
        }
        jsonReader.endArray();
        return arrayListM3234d;
    }

    @Override // com.google.gson.TypeAdapter
    public Map<String, List<Link>> read(JsonReader jsonReader) throws IOException {
        this.creditsMap = new LinkedHashMap<>();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            List<Link> link = readLink(jsonReader);
            if (link != null && !link.isEmpty()) {
                this.creditsMap.put(strNextName, link);
            }
        }
        jsonReader.endObject();
        return this.creditsMap;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Map<String, List<Link>> map) throws IOException {
        jsonWriter.beginObject();
        jsonWriter.endObject();
    }
}
