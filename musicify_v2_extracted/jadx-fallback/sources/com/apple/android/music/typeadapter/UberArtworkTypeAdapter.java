package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class UberArtworkTypeAdapter extends com.google.gson.TypeAdapter<p448w2.b<java.lang.String, java.lang.Integer>> {
    private final com.apple.android.music.typeadapter.ArtworkUrlBgColorTypeAdapter artworkUrlTypeAdapter;

    public UberArtworkTypeAdapter() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.typeadapter.ArtworkUrlBgColorTypeAdapter r0 = new com.apple.android.music.typeadapter.ArtworkUrlBgColorTypeAdapter
            r0.<init>()
            r1.artworkUrlTypeAdapter = r0
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ p448w2.b<java.lang.String, java.lang.Integer> read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            w2.b r0 = r0.read2(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public p448w2.b<java.lang.String, java.lang.Integer> read2(com.google.gson.stream.JsonReader r4) throws java.io.IOException {
            r3 = this;
            com.google.gson.stream.JsonToken r0 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r1 = r4.peek()
            r2 = 0
            if (r0 != r1) goto Ld
            r4.nextNull()
            return r2
        Ld:
            r4.beginObject()
        L10:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L2e
            java.lang.String r0 = r4.nextName()
            java.lang.String r1 = "masterArt"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2a
            com.apple.android.music.typeadapter.ArtworkUrlBgColorTypeAdapter r0 = r3.artworkUrlTypeAdapter
            w2.b r0 = r0.read2(r4)
            r2 = r0
            goto L10
        L2a:
            r4.skipValue()
            goto L10
        L2e:
            r4.endObject()
            return r2
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, p448w2.b<java.lang.String, java.lang.Integer> r2) throws java.io.IOException {
            r0 = this;
            w2.b r2 = (p448w2.b) r2
            r0.write2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, p448w2.b<java.lang.String, java.lang.Integer> r2) throws java.io.IOException {
            r0 = this;
            return
    }
}
