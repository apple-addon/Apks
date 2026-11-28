package com.apple.android.music.typeadapter;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Map;
import p108F.C1199a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ArtworkTracksTypeAdapter extends TypeAdapter<Map<String, String>> {
    private ArtworkUrlTypeAdapter artworkUrlTypeAdapter = new ArtworkUrlTypeAdapter();

    private void parseIdAndArtwork(JsonReader jsonReader, Map<String, String> map) throws IOException {
        String strNextName = jsonReader.nextName();
        jsonReader.beginObject();
        String str = null;
        while (jsonReader.hasNext()) {
            if ("artwork".equals(jsonReader.nextName())) {
                str = this.artworkUrlTypeAdapter.read(jsonReader);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (strNextName == null || str == null) {
            return;
        }
        map.put(strNextName, str);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Map<String, String> map) throws IOException {
    }

    @Override // com.google.gson.TypeAdapter
    public Map<String, String> read(JsonReader jsonReader) throws IOException {
        C1199a c1199a = new C1199a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            parseIdAndArtwork(jsonReader, c1199a);
        }
        jsonReader.endObject();
        return c1199a;
    }
}
