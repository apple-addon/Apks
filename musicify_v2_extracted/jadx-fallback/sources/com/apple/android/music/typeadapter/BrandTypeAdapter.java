package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class BrandTypeAdapter extends com.google.gson.TypeAdapter<com.apple.android.music.model.Editor.BrandType> {
    public BrandTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public com.apple.android.music.model.Editor.BrandType read(com.google.gson.stream.JsonReader r3) throws java.io.IOException {
            r2 = this;
            com.apple.android.music.model.Editor$BrandType r2 = com.apple.android.music.model.Editor.BrandType.NONE
            com.google.gson.stream.JsonToken r0 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r1 = r3.peek()
            if (r0 != r1) goto Lf
            r3.nextNull()
            r2 = 0
            return r2
        Lf:
            java.lang.String r3 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r3)
            if (r3 == 0) goto L3c
            com.apple.android.music.model.Editor$BrandType r0 = com.apple.android.music.model.Editor.BrandType.GENRE
            java.lang.String r1 = r0.toString()
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L22
            return r0
        L22:
            com.apple.android.music.model.Editor$BrandType r0 = com.apple.android.music.model.Editor.BrandType.SHOW
            java.lang.String r1 = r0.toString()
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L2f
            return r0
        L2f:
            com.apple.android.music.model.Editor$BrandType r0 = com.apple.android.music.model.Editor.BrandType.CURATOR
            java.lang.String r1 = r0.toString()
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L3c
            return r0
        L3c:
            return r2
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ com.apple.android.music.model.Editor.BrandType read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.Editor$BrandType r0 = r0.read(r1)
            return r0
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.Editor.BrandType r2) throws java.io.IOException {
            r0 = this;
            r1.beginObject()
            r1.endObject()
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.Editor.BrandType r2) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.Editor$BrandType r2 = (com.apple.android.music.model.Editor.BrandType) r2
            r0.write2(r1, r2)
            return
    }
}
