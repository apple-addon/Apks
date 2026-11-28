package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class GenresLinksTypeAdapter extends com.google.gson.TypeAdapter<java.util.List<com.apple.android.music.model.Link>> {
    public GenresLinksTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ java.util.List<com.apple.android.music.model.Link> read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            java.util.List r0 = r0.read2(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public java.util.List<com.apple.android.music.model.Link> read2(com.google.gson.stream.JsonReader r3) throws java.io.IOException {
            r2 = this;
            com.google.gson.stream.JsonToken r2 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r0 = r3.peek()
            if (r2 != r0) goto Ld
            r3.nextNull()
            r2 = 0
            return r2
        Ld:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.apple.android.music.typeadapter.GenreLinkTypeAdapter r0 = new com.apple.android.music.typeadapter.GenreLinkTypeAdapter
            r0.<init>()
            r3.beginArray()
        L1a:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L28
            com.apple.android.music.model.Link r1 = r0.read(r3)
            r2.add(r1)
            goto L1a
        L28:
            r3.endArray()
            r2.trimToSize()
            return r2
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, java.util.List<com.apple.android.music.model.Link> r2) throws java.io.IOException {
            r0 = this;
            java.util.List r2 = (java.util.List) r2
            r0.write2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, java.util.List<com.apple.android.music.model.Link> r2) throws java.io.IOException {
            r0 = this;
            return
    }
}
