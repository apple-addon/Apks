package com.apple.android.music.typeadapter;

import android.text.Html;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class TypeAdapterUtil {
    public static String nextHTMLString(JsonReader jsonReader) throws IOException {
        String strNextOptionalString = nextOptionalString(jsonReader);
        if (strNextOptionalString != null) {
            return Html.fromHtml(strNextOptionalString).toString();
        }
        return null;
    }

    public static String nextOptionalString(JsonReader jsonReader) throws IOException {
        if (!JsonToken.NULL.equals(jsonReader.peek())) {
            return jsonReader.nextString();
        }
        jsonReader.nextNull();
        return null;
    }
}
