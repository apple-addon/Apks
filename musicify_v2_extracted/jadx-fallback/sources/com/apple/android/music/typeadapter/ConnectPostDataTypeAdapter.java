package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ConnectPostDataTypeAdapter extends com.google.gson.TypeAdapter<com.apple.android.music.model.ConnectPost[]> {
    public ConnectPostDataTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ com.apple.android.music.model.ConnectPost[] read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.ConnectPost[] r0 = r0.read2(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public com.apple.android.music.model.ConnectPost[] read2(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            r0 = 0
            com.apple.android.music.model.ConnectPost[] r0 = new com.apple.android.music.model.ConnectPost[r0]
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.ConnectPost[] r2) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.ConnectPost[] r2 = (com.apple.android.music.model.ConnectPost[]) r2
            r0.write2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.ConnectPost[] r2) throws java.io.IOException {
            r0 = this;
            return
    }
}
