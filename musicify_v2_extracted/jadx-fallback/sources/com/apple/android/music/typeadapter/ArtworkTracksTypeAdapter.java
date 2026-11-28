package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ArtworkTracksTypeAdapter extends com.google.gson.TypeAdapter<java.util.Map<java.lang.String, java.lang.String>> {
    private com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter artworkUrlTypeAdapter;

    public ArtworkTracksTypeAdapter() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter r0 = new com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter
            r0.<init>()
            r1.artworkUrlTypeAdapter = r0
            return
    }

    private void parseIdAndArtwork(com.google.gson.stream.JsonReader r5, java.util.Map<java.lang.String, java.lang.String> r6) throws java.io.IOException {
            r4 = this;
            java.lang.String r0 = r5.nextName()
            r5.beginObject()
            r1 = 0
        L8:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L25
            java.lang.String r2 = r5.nextName()
            java.lang.String r3 = "artwork"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L21
            com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter r1 = r4.artworkUrlTypeAdapter
            java.lang.String r1 = r1.read2(r5)
            goto L8
        L21:
            r5.skipValue()
            goto L8
        L25:
            r5.endObject()
            if (r0 == 0) goto L2f
            if (r1 == 0) goto L2f
            r6.put(r0, r1)
        L2f:
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ java.util.Map<java.lang.String, java.lang.String> read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            java.util.Map r0 = r0.read2(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public java.util.Map<java.lang.String, java.lang.String> read2(com.google.gson.stream.JsonReader r3) throws java.io.IOException {
            r2 = this;
            F.a r0 = new F.a
            r0.<init>()
            r3.beginObject()
        L8:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L12
            r2.parseIdAndArtwork(r3, r0)
            goto L8
        L12:
            r3.endObject()
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, java.util.Map<java.lang.String, java.lang.String> r2) throws java.io.IOException {
            r0 = this;
            java.util.Map r2 = (java.util.Map) r2
            r0.write2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, java.util.Map<java.lang.String, java.lang.String> r2) throws java.io.IOException {
            r0 = this;
            return
    }
}
