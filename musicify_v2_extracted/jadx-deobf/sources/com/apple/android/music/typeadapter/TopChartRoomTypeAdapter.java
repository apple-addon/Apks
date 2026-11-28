package com.apple.android.music.typeadapter;

import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.PageModule;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import p163Hd.C1938a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class TopChartRoomTypeAdapter extends TypeAdapter<PageModule> {
    private PageModule readChartObject(JsonReader jsonReader) throws IOException {
        PageModule pageModule = new PageModule();
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return pageModule;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("adamIds".equals(strNextName)) {
                readContentArray(jsonReader, pageModule);
            } else if ("seeAllUrl".equals(strNextName)) {
                pageModule.setRoomUrl(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else if ("title".equals(strNextName)) {
                pageModule.setTitle(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return pageModule;
    }

    private void readContentArray(JsonReader jsonReader, PageModule pageModule) throws IOException {
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return;
        }
        ArrayList arrayListM3234d = C1938a.m3234d(jsonReader);
        while (jsonReader.hasNext()) {
            String strNextOptionalString = TypeAdapterUtil.nextOptionalString(jsonReader);
            if (strNextOptionalString != null) {
                arrayListM3234d.add(strNextOptionalString);
            }
        }
        jsonReader.endArray();
        if (arrayListM3234d.isEmpty()) {
            return;
        }
        arrayListM3234d.trimToSize();
        pageModule.setContentIds(arrayListM3234d);
    }

    private void readKind(JsonReader jsonReader, PageModule pageModule) throws IOException {
        jsonReader.beginObject();
        String strNextName = jsonReader.nextName();
        if (Relationship.SONG_RELATIONSHIP_KEY.equals(strNextName) || "uploadedAudio".equals(strNextName)) {
            pageModule.setKind(327);
        } else if (Relationship.ALBUM_RELATIONSHIP_KEY.equals(strNextName) || "musicVideo".equals(strNextName) || "uploadedVideo".equals(strNextName)) {
            pageModule.setKind(326);
        }
        jsonReader.skipValue();
        jsonReader.endObject();
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, PageModule pageModule) throws IOException {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public PageModule read(JsonReader jsonReader) throws IOException {
        return readChartObject(jsonReader);
    }
}
