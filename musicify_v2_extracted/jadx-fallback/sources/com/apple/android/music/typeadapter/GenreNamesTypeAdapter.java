package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class GenreNamesTypeAdapter extends com.google.gson.TypeAdapter<java.lang.String> {
    public GenreNamesTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ java.lang.String read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            java.lang.String r0 = r0.read2(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public java.lang.String read2(com.google.gson.stream.JsonReader r3) throws java.io.IOException {
            r2 = this;
            com.google.gson.stream.JsonToken r2 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r0 = r3.peek()
            r1 = 0
            if (r2 != r0) goto Ld
            r3.nextNull()
            return r1
        Ld:
            r3.beginArray()
        L10:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L21
            if (r1 != 0) goto L1d
            java.lang.String r1 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r3)
            goto L10
        L1d:
            r3.skipValue()
            goto L10
        L21:
            r3.endArray()
            return r1
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, java.lang.String r2) throws java.io.IOException {
            r0 = this;
            java.lang.String r2 = (java.lang.String) r2
            r0.write2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, java.lang.String r2) throws java.io.IOException {
            r0 = this;
            r1.beginArray()
            r1.value(r2)
            r1.endArray()
            return
    }
}
