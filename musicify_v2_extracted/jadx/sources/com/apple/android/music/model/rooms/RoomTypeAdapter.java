package com.apple.android.music.model.rooms;

import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.model.MetricsBase;
import com.apple.android.music.model.PageModule;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class RoomTypeAdapter extends TypeAdapter<RoomPageData> {
    public void readMetricBaseData(JsonReader jsonReader, RoomPageData roomPageData) throws IOException {
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (Event.PAGE_TYPE.equals(strNextName)) {
                roomPageData.metricsBase.pageType = jsonReader.nextString();
            } else if (Event.PAGE_ID.equals(strNextName)) {
                roomPageData.metricsBase.pageId = jsonReader.nextString();
            } else if (Event.PAGE_DETAILS.equals(strNextName)) {
                roomPageData.metricsBase.pageDetails = jsonReader.nextString();
            } else if (Event.PAGE.equals(strNextName)) {
                roomPageData.metricsBase.page = jsonReader.nextString();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, RoomPageData roomPageData) throws IOException {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public RoomPageData read(JsonReader jsonReader) throws IOException {
        RoomPageData roomPageData = new RoomPageData();
        roomPageData.rootModule = new PageModule();
        roomPageData.metricsBase = new MetricsBase();
        ArrayList arrayList = new ArrayList();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("adamIds".equals(strNextName)) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    arrayList.add(jsonReader.nextString());
                }
                jsonReader.endArray();
            } else if ("pageTitle".equals(strNextName)) {
                roomPageData.rootModule.setTitle(jsonReader.nextString());
            } else if ("componentName".equals(strNextName)) {
                roomPageData.componentName = jsonReader.nextString();
            } else if ("metricsBase".equals(strNextName)) {
                readMetricBaseData(jsonReader, roomPageData);
            } else if ("shouldShowAsTracklist".equals(strNextName)) {
                roomPageData.shouldShowAsTracklist = jsonReader.nextBoolean();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        roomPageData.rootModule.setContentIds(arrayList);
        return roomPageData;
    }
}
