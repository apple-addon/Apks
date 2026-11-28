package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ContentIdAdapter extends com.google.gson.TypeAdapter<java.util.List<java.lang.String>> {
    public ContentIdAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    private static java.lang.String parseObject(com.google.gson.stream.JsonReader r3) throws java.io.IOException {
            r3.beginObject()
            r0 = 0
        L4:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L2c
            java.lang.String r1 = r3.nextName()
            java.lang.String r2 = "id"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L1b
            java.lang.String r0 = r3.nextString()
            goto L4
        L1b:
            java.lang.String r2 = "entityId"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L28
            java.lang.String r0 = r3.nextString()
            goto L4
        L28:
            r3.skipValue()
            goto L4
        L2c:
            r3.endObject()
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ java.util.List<java.lang.String> read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            java.util.List r0 = r0.read2(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public java.util.List<java.lang.String> read2(com.google.gson.stream.JsonReader r3) throws java.io.IOException {
            r2 = this;
            java.util.ArrayList r2 = Hd.a.d(r3)
        L4:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L22
            com.google.gson.stream.JsonToken r0 = r3.peek()
            com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.BEGIN_OBJECT
            if (r0 != r1) goto L1a
            java.lang.String r0 = parseObject(r3)
            r2.add(r0)
            goto L4
        L1a:
            java.lang.String r0 = r3.nextString()
            r2.add(r0)
            goto L4
        L22:
            r3.endArray()
            return r2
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
            r1.beginArray()
            r1.beginObject()
            r1.endObject()
            r1.endArray()
            return
    }
}
