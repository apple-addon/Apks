package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class EditorialArtworkTypeAdapter extends com.google.gson.TypeAdapter<p448w2.b<java.util.Map<java.lang.String, java.lang.String>, java.util.Map<java.lang.String, java.lang.Integer>>> {
    private final com.apple.android.music.typeadapter.ArtworkUrlBgColorTypeAdapter artworkUrlTypeAdapter;

    public EditorialArtworkTypeAdapter() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.typeadapter.ArtworkUrlBgColorTypeAdapter r0 = new com.apple.android.music.typeadapter.ArtworkUrlBgColorTypeAdapter
            r0.<init>()
            r1.artworkUrlTypeAdapter = r0
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ p448w2.b<java.util.Map<java.lang.String, java.lang.String>, java.util.Map<java.lang.String, java.lang.Integer>> read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            w2.b r0 = r0.read2(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public p448w2.b<java.util.Map<java.lang.String, java.lang.String>, java.util.Map<java.lang.String, java.lang.Integer>> read2(com.google.gson.stream.JsonReader r6) throws java.io.IOException {
            r5 = this;
            com.google.gson.stream.JsonToken r0 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r1 = r6.peek()
            if (r0 != r1) goto L13
            r6.nextNull()
            w2.b r5 = new w2.b
            java.util.Map r6 = java.util.Collections.EMPTY_MAP
            r5.<init>(r6, r6)
            return r5
        L13:
            F.a r0 = new F.a
            r0.<init>()
            F.a r1 = new F.a
            r1.<init>()
            r6.beginObject()
        L20:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L3f
            java.lang.String r2 = r6.nextName()
            com.apple.android.music.typeadapter.ArtworkUrlBgColorTypeAdapter r3 = r5.artworkUrlTypeAdapter
            w2.b r3 = r3.read2(r6)
            F r4 = r3.f80194a
            java.lang.String r4 = (java.lang.String) r4
            r0.put(r2, r4)
            S r3 = r3.f80195b
            java.lang.Integer r3 = (java.lang.Integer) r3
            r1.put(r2, r3)
            goto L20
        L3f:
            r6.endObject()
            w2.b r5 = new w2.b
            r5.<init>(r0, r1)
            return r5
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, p448w2.b<java.util.Map<java.lang.String, java.lang.String>, java.util.Map<java.lang.String, java.lang.Integer>> r2) throws java.io.IOException {
            r0 = this;
            w2.b r2 = (p448w2.b) r2
            r0.write2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r6, p448w2.b<java.util.Map<java.lang.String, java.lang.String>, java.util.Map<java.lang.String, java.lang.Integer>> r7) throws java.io.IOException {
            r5 = this;
            r6.beginObject()
            F r0 = r7.f80194a
            java.util.Map r0 = (java.util.Map) r0
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L42
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            F r2 = r7.f80194a
            java.util.Map r2 = (java.util.Map) r2
            java.lang.Object r2 = r2.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            S r3 = r7.f80195b
            java.util.Map r3 = (java.util.Map) r3
            java.lang.Object r3 = r3.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.intValue()
            if (r2 == 0) goto Lf
            r6.name(r1)
            com.apple.android.music.typeadapter.ArtworkUrlBgColorTypeAdapter r1 = r5.artworkUrlTypeAdapter
            w2.b r4 = new w2.b
            r4.<init>(r2, r3)
            r1.write2(r6, r4)
            goto Lf
        L42:
            r6.endObject()
            return
    }
}
