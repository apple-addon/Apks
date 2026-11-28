package com.apple.android.music.typeadapter;

import com.apple.android.music.model.Link;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class GenresLinksTypeAdapter extends TypeAdapter<List<Link>> {
    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, List<Link> list) throws IOException {
    }

    @Override // com.google.gson.TypeAdapter
    public List<Link> read(JsonReader jsonReader) throws IOException {
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        GenreLinkTypeAdapter genreLinkTypeAdapter = new GenreLinkTypeAdapter();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(genreLinkTypeAdapter.read(jsonReader));
        }
        jsonReader.endArray();
        arrayList.trimToSize();
        return arrayList;
    }
}
