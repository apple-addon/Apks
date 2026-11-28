package com.apple.android.music.typeadapter;

import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.BaseStorePlatformResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.queue.LookupType;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Map;
import p108F.C1199a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
class StorePlatformDataTypeAdapter extends TypeAdapter<Map<String, CollectionItemView>> {
    private final Gson gson;

    public StorePlatformDataTypeAdapter(Gson gson) {
        this.gson = gson;
    }

    private void parseContainerObject(JsonReader jsonReader, Map<String, CollectionItemView> map) throws IOException {
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if ("results".equals(jsonReader.nextName())) {
                parseResultsObject(jsonReader, map);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
    }

    private void parseResultsObject(JsonReader jsonReader, Map<String, CollectionItemView> map) throws IOException {
        boolean zContains = jsonReader.getPath().contains("product");
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            CollectionItemView collectionItemView = (CollectionItemView) this.gson.fromJson(jsonReader, CollectionItemView.class);
            if (collectionItemView != null) {
                map.put(strNextName, collectionItemView);
                if (zContains) {
                    map.put(BaseStorePlatformResponse.PRODUCT_KEY, collectionItemView);
                }
            }
        }
        jsonReader.endObject();
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Map<String, CollectionItemView> map) throws IOException {
    }

    @Override // com.google.gson.TypeAdapter
    public Map<String, CollectionItemView> read(JsonReader jsonReader) throws IOException {
        C1199a c1199a = new C1199a();
        String path = jsonReader.getPath();
        if (path.endsWith("results") || path.endsWith(Relationship.WORKS_RELATIONSHIP_KEY)) {
            parseResultsObject(jsonReader, c1199a);
            return c1199a;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.contains(LookupType.LOCKUP) || strNextName.contains("product") || strNextName.contains("artist")) {
                parseContainerObject(jsonReader, c1199a);
            }
        }
        jsonReader.endObject();
        return c1199a;
    }
}
