package com.apple.android.music.model.social;

import Hd.a;
import com.apple.android.music.model.PageModule;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;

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
        ArrayList arrayListD = a.d(jsonReader);
        while (jsonReader.hasNext()) {
            arrayListD.add(jsonReader.nextString());
        }
        jsonReader.endArray();
        if (arrayListD.isEmpty()) {
            return null;
        }
        pageModule.setContentIds(arrayListD);
        pageModule.setViewDisplayType(PageModule.DisplayType.COMPACT.getDisplayType());
        return pageModule;
    }
}
