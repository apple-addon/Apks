package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class SupportedDrmsTypeAdapter extends com.google.gson.TypeAdapter<java.util.List<java.lang.String>> {
    public SupportedDrmsTypeAdapter() {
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
            com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r0 = r2.peek()
            if (r1 != r0) goto Ld
            r2.nextNull()
            r1 = 0
            return r1
        Ld:
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            r2.beginArray()
        L15:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L23
            java.lang.String r0 = r2.nextString()
            r1.add(r0)
            goto L15
        L23:
            r2.endArray()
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
            java.lang.String r0 = "supportedDrms"
            r1.name(r0)
            r1.beginArray()
            if (r2 == 0) goto L1e
            java.util.Iterator r0 = r2.iterator()
        Le:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L1e
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            r1.value(r2)
            goto Le
        L1e:
            r1.endArray()
            return
    }
}
