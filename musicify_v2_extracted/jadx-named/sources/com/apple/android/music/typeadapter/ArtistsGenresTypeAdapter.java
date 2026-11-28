package com.apple.android.music.typeadapter;

import com.apple.android.music.model.Link;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p163Hd.C1938a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ArtistsGenresTypeAdapter extends TypeAdapter<List<Link>> {
    private Link readLink(JsonReader jsonReader) throws IOException {
        String strNextOptionalString = null;
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return null;
        }
        jsonReader.beginObject();
        String strNextOptionalString2 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("name".equals(strNextName)) {
                strNextOptionalString = TypeAdapterUtil.nextOptionalString(jsonReader);
            } else if ("url".equals(strNextName)) {
                strNextOptionalString2 = TypeAdapterUtil.nextOptionalString(jsonReader);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        Link link = new Link();
        link.setLabel(strNextOptionalString);
        link.setUrl(strNextOptionalString2);
        return link;
    }

    @Override // com.google.gson.TypeAdapter
    public List<Link> read(JsonReader jsonReader) throws IOException {
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return null;
        }
        ArrayList arrayListM3234d = C1938a.m3234d(jsonReader);
        while (jsonReader.hasNext()) {
            arrayListM3234d.add(readLink(jsonReader));
        }
        jsonReader.endArray();
        arrayListM3234d.trimToSize();
        return arrayListM3234d;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, List<Link> list) throws IOException {
        jsonWriter.beginArray();
        for (Link link : list) {
            jsonWriter.beginObject();
            jsonWriter.name("name");
            jsonWriter.value(link.getLabel());
            jsonWriter.name("url");
            jsonWriter.value(link.getUrl());
            jsonWriter.endObject();
        }
        jsonWriter.endArray();
    }
}
