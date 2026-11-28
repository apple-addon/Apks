package com.apple.android.music.typeadapter;

import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class InAppPushBannerLocationAdapter extends TypeAdapter<BannerTargetLocation> {
    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, BannerTargetLocation bannerTargetLocation) throws IOException {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public BannerTargetLocation read(JsonReader jsonReader) throws IOException {
        if (JsonToken.NULL != jsonReader.peek()) {
            return BannerTargetLocation.getEnum(jsonReader.nextString());
        }
        jsonReader.nextNull();
        return null;
    }
}
