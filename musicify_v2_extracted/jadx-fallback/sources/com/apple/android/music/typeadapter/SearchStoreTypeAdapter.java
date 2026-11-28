package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class SearchStoreTypeAdapter extends com.google.gson.TypeAdapter<com.apple.android.music.model.PageModule> {
    public SearchStoreTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public com.apple.android.music.model.PageModule read(com.google.gson.stream.JsonReader r3) throws java.io.IOException {
            r2 = this;
            com.apple.android.music.model.SearchStorePageData r2 = new com.apple.android.music.model.SearchStorePageData
            r2.<init>()
            com.google.gson.Gson r0 = new com.google.gson.Gson
            r0.<init>()
            java.lang.Class<com.apple.android.music.model.search.PageData> r1 = com.apple.android.music.model.search.PageData.class
            java.lang.Object r3 = r0.fromJson(r3, r1)
            com.apple.android.music.model.search.PageData r3 = (com.apple.android.music.model.search.PageData) r3
            r2.pageData = r3
            return r2
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ com.apple.android.music.model.PageModule read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.PageModule r0 = r0.read(r1)
            return r0
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.PageModule r2) throws java.io.IOException {
            r0 = this;
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.PageModule r2) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.PageModule r2 = (com.apple.android.music.model.PageModule) r2
            r0.write2(r1, r2)
            return
    }
}
