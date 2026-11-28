package com.apple.android.music.typeadapter;

import com.apple.android.music.model.Editor;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class BrandTypeAdapter extends TypeAdapter<Editor.BrandType> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public Editor.BrandType read(JsonReader jsonReader) throws IOException {
        Editor.BrandType brandType = Editor.BrandType.NONE;
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return null;
        }
        String strNextOptionalString = TypeAdapterUtil.nextOptionalString(jsonReader);
        if (strNextOptionalString != null) {
            Editor.BrandType brandType2 = Editor.BrandType.GENRE;
            if (strNextOptionalString.equals(brandType2.toString())) {
                return brandType2;
            }
            Editor.BrandType brandType3 = Editor.BrandType.SHOW;
            if (strNextOptionalString.equals(brandType3.toString())) {
                return brandType3;
            }
            Editor.BrandType brandType4 = Editor.BrandType.CURATOR;
            if (strNextOptionalString.equals(brandType4.toString())) {
                return brandType4;
            }
        }
        return brandType;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Editor.BrandType brandType) throws IOException {
        jsonWriter.beginObject();
        jsonWriter.endObject();
    }
}
