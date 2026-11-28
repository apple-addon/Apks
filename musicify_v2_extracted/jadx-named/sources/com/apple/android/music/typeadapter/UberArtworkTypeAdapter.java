package com.apple.android.music.typeadapter;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import p922w2.C24287b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class UberArtworkTypeAdapter extends TypeAdapter<C24287b<String, Integer>> {
    private final ArtworkUrlBgColorTypeAdapter artworkUrlTypeAdapter = new ArtworkUrlBgColorTypeAdapter();

    @Override // com.google.gson.TypeAdapter
    public C24287b<String, Integer> read(JsonReader jsonReader) throws IOException {
        C24287b<String, Integer> c24287b = null;
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return null;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if ("masterArt".equals(jsonReader.nextName())) {
                c24287b = this.artworkUrlTypeAdapter.read(jsonReader);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return c24287b;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, C24287b<String, Integer> c24287b) throws IOException {
    }
}
