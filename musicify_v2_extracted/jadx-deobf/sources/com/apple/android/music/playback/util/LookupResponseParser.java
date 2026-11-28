package com.apple.android.music.playback.util;

import android.util.JsonReader;
import com.apple.android.music.playback.model.StoreMediaItemContainer;
import com.apple.android.music.playback.model.StoreMediaItemParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.Map;
import p108F.C1199a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class LookupResponseParser {
    public static Map<String, StoreMediaItemContainer> parseLookupResponse(InputStream inputStream) throws IOException {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
        Map<String, StoreMediaItemContainer> results = Collections.EMPTY_MAP;
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if ("results".equals(jsonReader.nextName())) {
                results = parseResults(jsonReader);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return results;
    }

    private static Map<String, StoreMediaItemContainer> parseResults(JsonReader jsonReader) throws IOException {
        C1199a c1199a = new C1199a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            c1199a.put(jsonReader.nextName(), StoreMediaItemParser.deserializeFromJson(jsonReader));
        }
        jsonReader.endObject();
        return c1199a;
    }
}
