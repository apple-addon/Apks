package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class UnavailableContentTypeAdapter extends com.google.gson.TypeAdapter<java.util.List<java.lang.String>> {
    public UnavailableContentTypeAdapter() {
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
    public java.util.List<java.lang.String> read2(com.google.gson.stream.JsonReader r4) throws java.io.IOException {
            r3 = this;
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            com.google.gson.stream.JsonToken r0 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r1 = r4.peek()
            if (r0 != r1) goto L12
            r4.nextNull()
            r3 = 0
            return r3
        L12:
            r4.beginObject()
        L15:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L2e
            java.lang.String r0 = r4.nextName()
            int r1 = r4.nextInt()
            r2 = 1
            if (r1 != r2) goto L2a
            r3.add(r0)
            goto L15
        L2a:
            r4.skipValue()
            goto L15
        L2e:
            r4.endObject()
            return r3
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
            r1.beginObject()
            r1.endObject()
            return
    }
}
