package com.apple.android.music.typeadapter;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import p108F.C1199a;
import p922w2.C24287b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class EditorialArtworkTypeAdapter extends TypeAdapter<C24287b<Map<String, String>, Map<String, Integer>>> {
    private final ArtworkUrlBgColorTypeAdapter artworkUrlTypeAdapter = new ArtworkUrlBgColorTypeAdapter();

    @Override // com.google.gson.TypeAdapter
    public C24287b<Map<String, String>, Map<String, Integer>> read(JsonReader jsonReader) throws IOException {
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            Map map = Collections.EMPTY_MAP;
            return new C24287b<>(map, map);
        }
        C1199a c1199a = new C1199a();
        C1199a c1199a2 = new C1199a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            C24287b<String, Integer> c24287b = this.artworkUrlTypeAdapter.read(jsonReader);
            c1199a.put(strNextName, c24287b.f82021a);
            c1199a2.put(strNextName, c24287b.f82022b);
        }
        jsonReader.endObject();
        return new C24287b<>(c1199a, c1199a2);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, C24287b<Map<String, String>, Map<String, Integer>> c24287b) throws IOException {
        jsonWriter.beginObject();
        for (String str : c24287b.f82021a.keySet()) {
            String str2 = c24287b.f82021a.get(str);
            Integer num = c24287b.f82022b.get(str);
            num.intValue();
            if (str2 != null) {
                jsonWriter.name(str);
                this.artworkUrlTypeAdapter.write(jsonWriter, new C24287b<>(str2, num));
            }
        }
        jsonWriter.endObject();
    }
}
