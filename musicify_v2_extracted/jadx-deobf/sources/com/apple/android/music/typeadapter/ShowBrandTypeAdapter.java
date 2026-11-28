package com.apple.android.music.typeadapter;

import com.apple.android.music.model.Show;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ShowBrandTypeAdapter extends TypeAdapter<Show.BrandType> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public Show.BrandType read(JsonReader jsonReader) throws IOException {
        Show.BrandType brandType = Show.BrandType.NONE;
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return null;
        }
        String strNextOptionalString = TypeAdapterUtil.nextOptionalString(jsonReader);
        if (strNextOptionalString != null) {
            Show.BrandType brandType2 = Show.BrandType.LINEAR;
            if (strNextOptionalString.equals(brandType2.toString())) {
                return brandType2;
            }
            Show.BrandType brandType3 = Show.BrandType.NONLINEAR;
            if (strNextOptionalString.equals(brandType3.toString())) {
                return brandType3;
            }
        }
        return brandType;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Show.BrandType brandType) throws IOException {
        jsonWriter.value(brandType.toString());
    }
}
