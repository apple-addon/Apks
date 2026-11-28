package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class TopChartsTypeAdapter extends com.google.gson.TypeAdapter<java.util.List<com.apple.android.music.model.PageModule>> {
    public TopChartsTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    private com.apple.android.music.model.PageModule readChartObject(com.google.gson.stream.JsonReader r4) throws java.io.IOException {
            r3 = this;
            com.apple.android.music.model.TopChartsPageModule r0 = new com.apple.android.music.model.TopChartsPageModule
            r0.<init>()
            com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r2 = r4.peek()
            if (r1 != r2) goto L11
            r4.nextNull()
            return r0
        L11:
            r4.beginObject()
        L14:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L7a
            java.lang.String r1 = r4.nextName()
            java.lang.String r2 = "adamIds"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L2a
            r3.readContentArray(r4, r0)
            goto L14
        L2a:
            java.lang.String r2 = "seeAllUrl"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L3a
            java.lang.String r1 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r4)
            r0.setRoomUrl(r1)
            goto L14
        L3a:
            java.lang.String r2 = "kinds"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L46
            r3.readKind(r4, r0)
            goto L14
        L46:
            java.lang.String r2 = "title"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L56
            java.lang.String r1 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r4)
            r0.setTitle(r1)
            goto L14
        L56:
            java.lang.String r2 = "shortTitle"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L66
            java.lang.String r1 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r4)
            r0.setShortTitle(r1)
            goto L14
        L66:
            java.lang.String r2 = "id"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L76
            java.lang.String r1 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r4)
            r0.setId(r1)
            goto L14
        L76:
            r4.skipValue()
            goto L14
        L7a:
            r4.endObject()
            return r0
    }

    private void readContentArray(com.google.gson.stream.JsonReader r2, com.apple.android.music.model.PageModule r3) throws java.io.IOException {
            r1 = this;
            com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r0 = r2.peek()
            if (r1 != r0) goto Lc
            r2.nextNull()
            return
        Lc:
            java.util.ArrayList r1 = Hd.a.d(r2)
        L10:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L20
            java.lang.String r0 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r2)
            if (r0 == 0) goto L10
            r1.add(r0)
            goto L10
        L20:
            r2.endArray()
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L2f
            r1.trimToSize()
            r3.setContentIds(r1)
        L2f:
            return
    }

    private void readKind(com.google.gson.stream.JsonReader r2, com.apple.android.music.model.PageModule r3) throws java.io.IOException {
            r1 = this;
            r2.beginObject()
        L3:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L2d
            java.lang.String r1 = r2.nextName()
            java.lang.String r0 = "song"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L24
            java.lang.String r0 = "uploadedAudio"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L1e
            goto L24
        L1e:
            r1 = 326(0x146, float:4.57E-43)
            r3.setKind(r1)
            goto L29
        L24:
            r1 = 327(0x147, float:4.58E-43)
            r3.setKind(r1)
        L29:
            r2.skipValue()
            goto L3
        L2d:
            r2.endObject()
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ java.util.List<com.apple.android.music.model.PageModule> read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            java.util.List r0 = r0.read2(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public java.util.List<com.apple.android.music.model.PageModule> read2(com.google.gson.stream.JsonReader r3) throws java.io.IOException {
            r2 = this;
            java.util.ArrayList r0 = Hd.a.d(r3)
        L4:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L12
            com.apple.android.music.model.PageModule r1 = r2.readChartObject(r3)
            r0.add(r1)
            goto L4
        L12:
            r3.endArray()
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, java.util.List<com.apple.android.music.model.PageModule> r2) throws java.io.IOException {
            r0 = this;
            java.util.List r2 = (java.util.List) r2
            r0.write2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, java.util.List<com.apple.android.music.model.PageModule> r2) throws java.io.IOException {
            r0 = this;
            return
    }
}
