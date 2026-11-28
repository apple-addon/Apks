package com.apple.android.music.typeadapter;

import F.C1093a;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import p448w2.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class EditorialArtworkTypeAdapter extends TypeAdapter<b<Map<String, String>, Map<String, Integer>>> {
    private final ArtworkUrlBgColorTypeAdapter artworkUrlTypeAdapter = new ArtworkUrlBgColorTypeAdapter();

    @Override // com.google.gson.TypeAdapter
    public b<Map<String, String>, Map<String, Integer>> read(JsonReader jsonReader) throws IOException {
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            Map map = Collections.EMPTY_MAP;
            return new b<>(map, map);
        }
        C1093a c1093a = new C1093a();
        C1093a c1093a2 = new C1093a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            b<String, Integer> bVar = this.artworkUrlTypeAdapter.read(jsonReader);
            c1093a.put(strNextName, bVar.f80194a);
            c1093a2.put(strNextName, bVar.f80195b);
        }
        jsonReader.endObject();
        return new b<>(c1093a, c1093a2);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, b<Map<String, String>, Map<String, Integer>> bVar) throws IOException {
        jsonWriter.beginObject();
        for (String str : bVar.f80194a.keySet()) {
            String str2 = bVar.f80194a.get(str);
            Integer num = bVar.f80195b.get(str);
            num.intValue();
            if (str2 != null) {
                jsonWriter.name(str);
                this.artworkUrlTypeAdapter.write(jsonWriter, new b<>(str2, num));
            }
        }
        jsonWriter.endObject();
    }
}
