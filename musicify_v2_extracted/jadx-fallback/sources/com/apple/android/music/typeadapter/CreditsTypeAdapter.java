package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class CreditsTypeAdapter extends com.google.gson.TypeAdapter<java.util.Map<java.lang.String, java.util.List<com.apple.android.music.model.Link>>> {
    private java.util.LinkedHashMap<java.lang.String, java.util.List<com.apple.android.music.model.Link>> creditsMap;

    public CreditsTypeAdapter() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.creditsMap = r0
            return
    }

    private java.util.List<com.apple.android.music.model.Link> readLink(com.google.gson.stream.JsonReader r5) throws java.io.IOException {
            r4 = this;
            com.google.gson.stream.JsonToken r4 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r0 = r5.peek()
            r1 = 0
            if (r4 != r0) goto Ld
            r5.nextNull()
            return r1
        Ld:
            java.util.ArrayList r4 = Hd.a.d(r5)
            r0 = r1
        L12:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L55
            r5.beginObject()
        L1b:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L43
            java.lang.String r2 = r5.nextName()
            java.lang.String r3 = "url"
            boolean r3 = r3.equals(r2)
            if (r3 == 0) goto L32
            java.lang.String r0 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r5)
            goto L1b
        L32:
            java.lang.String r3 = "name"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L3f
            java.lang.String r1 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r5)
            goto L1b
        L3f:
            r5.skipValue()
            goto L1b
        L43:
            com.apple.android.music.model.Link r2 = new com.apple.android.music.model.Link
            r2.<init>()
            r2.setLabel(r1)
            r2.setUrl(r0)
            r4.add(r2)
            r5.endObject()
            goto L12
        L55:
            r5.endArray()
            return r4
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ java.util.Map<java.lang.String, java.util.List<com.apple.android.music.model.Link>> read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            java.util.Map r0 = r0.read2(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public java.util.Map<java.lang.String, java.util.List<com.apple.android.music.model.Link>> read2(com.google.gson.stream.JsonReader r4) throws java.io.IOException {
            r3 = this;
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r3.creditsMap = r0
            r4.beginObject()
        La:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L26
            java.lang.String r0 = r4.nextName()
            java.util.List r1 = r3.readLink(r4)
            if (r1 == 0) goto La
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto La
            java.util.LinkedHashMap<java.lang.String, java.util.List<com.apple.android.music.model.Link>> r2 = r3.creditsMap
            r2.put(r0, r1)
            goto La
        L26:
            r4.endObject()
            java.util.LinkedHashMap<java.lang.String, java.util.List<com.apple.android.music.model.Link>> r3 = r3.creditsMap
            return r3
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, java.util.Map<java.lang.String, java.util.List<com.apple.android.music.model.Link>> r2) throws java.io.IOException {
            r0 = this;
            java.util.Map r2 = (java.util.Map) r2
            r0.write2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, java.util.Map<java.lang.String, java.util.List<com.apple.android.music.model.Link>> r2) throws java.io.IOException {
            r0 = this;
            r1.beginObject()
            r1.endObject()
            return
    }
}
