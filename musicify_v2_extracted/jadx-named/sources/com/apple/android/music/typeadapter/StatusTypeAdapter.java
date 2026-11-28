package com.apple.android.music.typeadapter;

import com.apple.android.music.model.BaseResponse;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class StatusTypeAdapter extends TypeAdapter<Object> {
    @Override // com.google.gson.TypeAdapter
    public Object read(JsonReader jsonReader) throws IOException {
        JsonToken jsonTokenPeek = jsonReader.peek();
        if (JsonToken.NULL == jsonTokenPeek) {
            jsonReader.nextNull();
            return BaseResponse.SUCCESS;
        }
        if (JsonToken.STRING == jsonTokenPeek) {
            return jsonReader.nextString();
        }
        if (JsonToken.NUMBER == jsonTokenPeek) {
            return Integer.valueOf(jsonReader.nextInt());
        }
        jsonReader.skipValue();
        return BaseResponse.SUCCESS;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Object obj) throws IOException {
        if (obj == null) {
            jsonWriter.nullValue();
            return;
        }
        if (obj instanceof String) {
            jsonWriter.value((String) obj);
        } else if (obj instanceof Integer) {
            jsonWriter.value(((Integer) obj).intValue());
        } else {
            jsonWriter.value(BaseResponse.SUCCESS);
        }
    }
}
