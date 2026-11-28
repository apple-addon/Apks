package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class HeroArtworkTypeAdapter extends com.google.gson.TypeAdapter<com.apple.android.music.model.Artwork> {
    private final com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter artworkUrlTypeAdapter;

    public HeroArtworkTypeAdapter() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter r0 = new com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter
            r0.<init>()
            r1.artworkUrlTypeAdapter = r0
            return
    }

    private com.apple.android.music.model.Artwork parseArtwork(com.google.gson.stream.JsonReader r3, com.apple.android.music.model.Artwork r4) throws java.io.IOException {
            r2 = this;
            r3.beginObject()
        L3:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L23
            java.lang.String r0 = r3.nextName()
            java.lang.String r1 = "artwork"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1f
            com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter r0 = r2.artworkUrlTypeAdapter
            java.lang.String r0 = r0.read2(r3)
            r4.setUrl(r0)
            goto L3
        L1f:
            r3.skipValue()
            goto L3
        L23:
            r3.endObject()
            return r4
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public com.apple.android.music.model.Artwork read(com.google.gson.stream.JsonReader r4) throws java.io.IOException {
            r3 = this;
            com.google.gson.stream.JsonToken r0 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r1 = r4.peek()
            if (r0 != r1) goto L11
            r4.nextNull()
            com.apple.android.music.model.Artwork r3 = new com.apple.android.music.model.Artwork
            r3.<init>()
            return r3
        L11:
            com.apple.android.music.model.Artwork r0 = new com.apple.android.music.model.Artwork
            r0.<init>()
            r4.beginArray()
        L19:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L4d
            r4.beginObject()
        L22:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L49
            java.lang.String r1 = r4.nextName()
            java.lang.String r2 = "content"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L45
            r4.beginArray()
        L37:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L41
            r3.parseArtwork(r4, r0)
            goto L37
        L41:
            r4.endArray()
            goto L22
        L45:
            r4.skipValue()
            goto L22
        L49:
            r4.endObject()
            goto L19
        L4d:
            r4.endArray()
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ com.apple.android.music.model.Artwork read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.Artwork r0 = r0.read(r1)
            return r0
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.Artwork r2) throws java.io.IOException {
            r0 = this;
            r1.beginObject()
            com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter r0 = r0.artworkUrlTypeAdapter
            java.lang.String r2 = r2.url
            r0.write2(r1, r2)
            r1.endObject()
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.Artwork r2) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.Artwork r2 = (com.apple.android.music.model.Artwork) r2
            r0.write2(r1, r2)
            return
    }
}
