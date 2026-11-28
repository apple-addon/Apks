package com.apple.android.music.typeadapter;

import com.apple.android.music.model.Notes;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class NotesTypeAdapter extends TypeAdapter<Notes> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public Notes read(JsonReader jsonReader) throws IOException {
        Notes notes = new Notes();
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return null;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("standard".equals(strNextName)) {
                notes.setStandardNotes(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else if ("short".equals(strNextName)) {
                notes.setShortNotes(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else if ("tagline".equals(strNextName)) {
                notes.setTagline(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return notes;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Notes notes) throws IOException {
        jsonWriter.beginObject();
        jsonWriter.endObject();
    }
}
