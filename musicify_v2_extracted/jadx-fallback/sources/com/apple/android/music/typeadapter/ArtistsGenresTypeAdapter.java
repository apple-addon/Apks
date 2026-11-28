package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ArtistsGenresTypeAdapter extends com.google.gson.TypeAdapter<java.util.List<com.apple.android.music.model.Link>> {
    public ArtistsGenresTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    private com.apple.android.music.model.Link readLink(com.google.gson.stream.JsonReader r4) throws java.io.IOException {
            r3 = this;
            com.google.gson.stream.JsonToken r3 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r0 = r4.peek()
            r1 = 0
            if (r3 != r0) goto Ld
            r4.nextNull()
            return r1
        Ld:
            r4.beginObject()
            r3 = r1
        L11:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L3a
            java.lang.String r0 = r4.nextName()
            java.lang.String r2 = "name"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L29
            java.lang.String r0 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r4)
            r1 = r0
            goto L11
        L29:
            java.lang.String r2 = "url"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L36
            java.lang.String r3 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r4)
            goto L11
        L36:
            r4.skipValue()
            goto L11
        L3a:
            r4.endObject()
            com.apple.android.music.model.Link r4 = new com.apple.android.music.model.Link
            r4.<init>()
            r4.setLabel(r1)
            r4.setUrl(r3)
            return r4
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
            com.google.gson.stream.JsonToken r0 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r1 = r3.peek()
            if (r0 != r1) goto Ld
            r3.nextNull()
            r2 = 0
            return r2
        Ld:
            java.util.ArrayList r0 = Hd.a.d(r3)
        L11:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L1f
            com.apple.android.music.model.Link r1 = r2.readLink(r3)
            r0.add(r1)
            goto L11
        L1f:
            r3.endArray()
            r0.trimToSize()
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, java.util.List<com.apple.android.music.model.Link> r2) throws java.io.IOException {
            r0 = this;
            java.util.List r2 = (java.util.List) r2
            r0.write2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r2, java.util.List<com.apple.android.music.model.Link> r3) throws java.io.IOException {
            r1 = this;
            r2.beginArray()
            java.util.Iterator r1 = r3.iterator()
        L7:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L32
            java.lang.Object r3 = r1.next()
            com.apple.android.music.model.Link r3 = (com.apple.android.music.model.Link) r3
            r2.beginObject()
            java.lang.String r0 = "name"
            r2.name(r0)
            java.lang.String r0 = r3.getLabel()
            r2.value(r0)
            java.lang.String r0 = "url"
            r2.name(r0)
            java.lang.String r3 = r3.getUrl()
            r2.value(r3)
            r2.endObject()
            goto L7
        L32:
            r2.endArray()
            return
    }
}
