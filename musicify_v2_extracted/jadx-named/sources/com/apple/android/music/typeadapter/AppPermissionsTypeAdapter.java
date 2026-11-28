package com.apple.android.music.typeadapter;

import com.apple.android.music.model.AppPermissionsData;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class AppPermissionsTypeAdapter extends TypeAdapter<List<AppPermissionsData>> {
    public static final String CHROMECAST_APP = "com.apple.music.Chromecast";
    public static final String VOICE_SEARCH_APP = "com.apple.android.music";
    private final List<String> appsToIgnore = new ArrayList(Arrays.asList(CHROMECAST_APP, VOICE_SEARCH_APP));

    private AppPermissionsData readAppData(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        AppPermissionsData appPermissionsData = new AppPermissionsData();
        String strNextOptionalString = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("id".equals(strNextName)) {
                strNextOptionalString = TypeAdapterUtil.nextOptionalString(jsonReader);
                appPermissionsData.setId(strNextOptionalString);
            } else if ("name".equals(strNextName)) {
                appPermissionsData.setName(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else if ("created".equals(strNextName)) {
                appPermissionsData.setCreated(jsonReader.nextLong());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (this.appsToIgnore.contains(strNextOptionalString)) {
            return null;
        }
        return appPermissionsData;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, List<AppPermissionsData> list) throws IOException {
    }

    @Override // com.google.gson.TypeAdapter
    public List<AppPermissionsData> read(JsonReader jsonReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if ("attributes".equals(jsonReader.nextName())) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    if ("appList".equals(jsonReader.nextName())) {
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            AppPermissionsData appData = readAppData(jsonReader);
                            if (appData != null) {
                                arrayList.add(appData);
                            }
                        }
                        jsonReader.endArray();
                    } else {
                        jsonReader.skipValue();
                    }
                }
            } else {
                jsonReader.skipValue();
            }
        }
        return arrayList;
    }
}
