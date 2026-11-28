package com.apple.android.music.typeadapter;

import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.RecoMetricsObject;
import com.apple.android.music.model.social.ChildrenTypeAdapter;
import com.apple.android.music.model.social.PageModuleKindTypeAdapter;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import p163Hd.C1938a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class RecommendationsTypeAdapter extends TypeAdapter<PageModule> {
    private ArtworkUrlTypeAdapter artworkAdapter;

    private PageModule readModelObject(JsonReader jsonReader) throws IOException {
        PageModule pageModule = new PageModule();
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return pageModule;
        }
        jsonReader.beginObject();
        String strNextString = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("title".equals(strNextName)) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    if ("stringForDisplay".equals(jsonReader.nextName())) {
                        pageModule.setTitle(TypeAdapterUtil.nextOptionalString(jsonReader));
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
            } else if ("viewType".equals(strNextName)) {
                strNextString = jsonReader.nextString();
            } else if ("children".equals(strNextName)) {
                pageModule = new ChildrenTypeAdapter(pageModule).read(jsonReader);
            } else if ("seeAllUrl".equals(strNextName)) {
                pageModule.setRoomUrl(jsonReader.nextString());
            } else if ("refreshUrl".equals(strNextName)) {
                pageModule.setUrl(jsonReader.nextString());
            } else if ("recoId".equals(strNextName)) {
                pageModule.setRecoId(jsonReader.nextString());
            } else if ("maxAge".equals(strNextName)) {
                pageModule.setMaxAge(jsonReader.nextLong());
            } else if ("moduleType".equals(strNextName)) {
                pageModule.setModuleType(jsonReader.nextString());
            } else if ("artwork".equals(strNextName)) {
                if (this.artworkAdapter == null) {
                    this.artworkAdapter = new ArtworkUrlTypeAdapter();
                }
                pageModule.setImageUrl(this.artworkAdapter.read(jsonReader));
            } else if ("metrics".equals(strNextName)) {
                jsonReader.beginObject();
                RecoMetricsObject recoMetricsObject = new RecoMetricsObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    if ("timeStamp".equals(strNextName2)) {
                        recoMetricsObject.setTimeStamp(jsonReader.nextString());
                    } else if ("moduleType".equals(strNextName2)) {
                        recoMetricsObject.setModuleType(jsonReader.nextString());
                    } else if ("Platform".equals(strNextName2)) {
                        recoMetricsObject.setPlatform(jsonReader.nextString());
                    } else if ("algoId".equals(strNextName2)) {
                        recoMetricsObject.setAlgoId(jsonReader.nextString());
                    } else if ("eligible".equals(strNextName2)) {
                        recoMetricsObject.setEligible(jsonReader.nextString());
                    } else if ("id".equals(strNextName2)) {
                        recoMetricsObject.setId(jsonReader.nextString());
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                pageModule.setRecoMetricsObject(recoMetricsObject);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        pageModule.setKind(new PageModuleKindTypeAdapter(pageModule, strNextString).read(jsonReader).intValue());
        if (pageModule.getContentIds().isEmpty() && pageModule.getStaticContentItems().isEmpty() && pageModule.getChildren().isEmpty() && pageModule.getKind() != 112) {
            return null;
        }
        return pageModule;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, PageModule pageModule) throws IOException {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public PageModule read(JsonReader jsonReader) throws IOException {
        PageModule pageModule = new PageModule();
        ArrayList arrayListM3234d = C1938a.m3234d(jsonReader);
        while (jsonReader.hasNext()) {
            PageModule modelObject = readModelObject(jsonReader);
            if (modelObject != null) {
                arrayListM3234d.add(modelObject);
            }
        }
        jsonReader.endArray();
        pageModule.setChildren(arrayListM3234d);
        return pageModule;
    }
}
