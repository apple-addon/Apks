package com.apple.android.music.typeadapter;

import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.TopChartsPageModule;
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
public class TopChartsTypeAdapter extends TypeAdapter<List<PageModule>> {
    private PageModule readChartObject(JsonReader jsonReader) throws IOException {
        TopChartsPageModule topChartsPageModule = new TopChartsPageModule();
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return topChartsPageModule;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("adamIds".equals(strNextName)) {
                readContentArray(jsonReader, topChartsPageModule);
            } else if ("seeAllUrl".equals(strNextName)) {
                topChartsPageModule.setRoomUrl(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else if ("kinds".equals(strNextName)) {
                readKind(jsonReader, topChartsPageModule);
            } else if ("title".equals(strNextName)) {
                topChartsPageModule.setTitle(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else if ("shortTitle".equals(strNextName)) {
                topChartsPageModule.setShortTitle(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else if ("id".equals(strNextName)) {
                topChartsPageModule.setId(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return topChartsPageModule;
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
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (Relationship.SONG_RELATIONSHIP_KEY.equals(strNextName) || "uploadedAudio".equals(strNextName)) {
                pageModule.setKind(327);
            } else {
                pageModule.setKind(326);
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
    }

    @Override // com.google.gson.TypeAdapter
    public List<PageModule> read(JsonReader jsonReader) throws IOException {
        ArrayList arrayListM3234d = C1938a.m3234d(jsonReader);
        while (jsonReader.hasNext()) {
            arrayListM3234d.add(readChartObject(jsonReader));
        }
        jsonReader.endArray();
        return arrayListM3234d;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, List<PageModule> list) throws IOException {
    }
}
