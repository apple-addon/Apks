package com.apple.android.music.model;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class HasTrackBadgesTypeAdapter extends TypeAdapter<Boolean> {
    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Boolean bool) throws IOException {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public Boolean read(JsonReader jsonReader) throws IOException {
        boolean z10 = false;
        if (jsonReader.hasNext()) {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                if ("trackBadges".equals(jsonReader.nextString())) {
                    z10 = true;
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endArray();
        }
        return Boolean.valueOf(z10);
    }
}
