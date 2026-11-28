package com.apple.android.music.model.social;

import com.apple.android.music.model.ForYouModuleType;
import com.apple.android.music.model.PageModule;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PageModuleKindTypeAdapter extends TypeAdapter<Integer> {

    /* JADX INFO: renamed from: pm */
    PageModule f46789pm;
    String viewType;

    public PageModuleKindTypeAdapter(PageModule pageModule, String str) {
        this.f46789pm = pageModule;
        this.viewType = str;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public Integer read(JsonReader jsonReader) throws IOException {
        if ("PERSONAL_MIX".equals(this.viewType)) {
            return 53;
        }
        if ("SINGLE_ROW".equals(this.viewType)) {
            return ForYouModuleType.FRIENDS_LISTENING.equals(this.f46789pm.getModuleType()) ? 113 : 54;
        }
        if ("FLAT_PLAYLIST".equals(this.viewType)) {
            return 55;
        }
        if ("GROUP_ALBUM".equals(this.viewType)) {
            return 56;
        }
        if ("MUSIC_GRID".equals(this.viewType)) {
            return 108;
        }
        if (ForYouModuleType.RECENTLY_PLAYED.equals(this.viewType)) {
            return 110;
        }
        if ("MUSIC_LIST".equals(this.viewType)) {
            return 111;
        }
        if ("UPSELL".equals(this.viewType)) {
            return "FRIENDS_UPSELL".equals(this.f46789pm.getModuleType()) ? 112 : 52;
        }
        return 59;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Integer num) throws IOException {
        jsonWriter.beginObject();
        jsonWriter.endObject();
    }
}
