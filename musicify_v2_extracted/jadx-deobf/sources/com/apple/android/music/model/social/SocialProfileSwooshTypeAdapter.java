package com.apple.android.music.model.social;

import com.apple.android.music.model.PageModule;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import p163Hd.C1938a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialProfileSwooshTypeAdapter extends TypeAdapter<PageModule> {
    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, PageModule pageModule) throws IOException {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public PageModule read(JsonReader jsonReader) throws IOException {
        PageModule pageModule = new PageModule();
        ArrayList arrayListM3234d = C1938a.m3234d(jsonReader);
        while (jsonReader.hasNext()) {
            arrayListM3234d.add(jsonReader.nextString());
        }
        jsonReader.endArray();
        if (arrayListM3234d.isEmpty()) {
            return null;
        }
        pageModule.setContentIds(arrayListM3234d);
        pageModule.setViewDisplayType(PageModule.DisplayType.COMPACT.getDisplayType());
        return pageModule;
    }
}
