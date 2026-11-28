package com.apple.android.music.typeadapter;

import com.apple.android.music.model.SocialProfileStatus;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class SocialProfileFollowStatusTypeAdapter extends TypeAdapter<SocialProfileStatus> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public SocialProfileStatus read(JsonReader jsonReader) throws IOException {
        SocialProfileStatus socialProfileStatus = SocialProfileStatus.PROFILE_NONE;
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return null;
        }
        String strNextOptionalString = TypeAdapterUtil.nextOptionalString(jsonReader);
        if (strNextOptionalString == null) {
            return socialProfileStatus;
        }
        try {
            return SocialProfileStatus.fromString(strNextOptionalString);
        } catch (IllegalArgumentException unused) {
            return SocialProfileStatus.PROFILE_NONE;
        }
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, SocialProfileStatus socialProfileStatus) throws IOException {
        jsonWriter.beginObject();
        jsonWriter.endObject();
    }
}
