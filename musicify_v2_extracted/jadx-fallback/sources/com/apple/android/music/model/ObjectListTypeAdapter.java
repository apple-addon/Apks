package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ObjectListTypeAdapter extends com.google.gson.TypeAdapter<java.util.List<java.lang.String>> {
    public ObjectListTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ java.util.List<java.lang.String> read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            java.util.List r0 = r0.read2(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public java.util.List<java.lang.String> read2(com.google.gson.stream.JsonReader r2) throws java.io.IOException {
            r1 = this;
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2.beginObject()
        L8:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1b
            r2.nextName()
            java.lang.String r0 = r2.nextString()
            if (r0 == 0) goto L8
            r1.add(r0)
            goto L8
        L1b:
            r2.endObject()
            return r1
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, java.util.List<java.lang.String> r2) throws java.io.IOException {
            r0 = this;
            java.util.List r2 = (java.util.List) r2
            r0.write2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, java.util.List<java.lang.String> r2) throws java.io.IOException {
            r0 = this;
            return
    }
}
