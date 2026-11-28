package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class MovieClipsTypeAdapter extends com.google.gson.TypeAdapter<java.util.List<java.util.List<com.apple.android.music.model.Trailer>>> {
    private com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter artworkUrlTypeAdapter;

    public MovieClipsTypeAdapter() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter r0 = new com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter
            r0.<init>()
            r1.artworkUrlTypeAdapter = r0
            return
    }

    private static java.util.List<com.apple.android.music.model.Trailer> parseClipAssets(com.google.gson.stream.JsonReader r4) throws java.io.IOException {
            java.util.ArrayList r0 = Hd.a.d(r4)
        L4:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L67
            r4.beginObject()
            com.apple.android.music.model.Trailer r1 = new com.apple.android.music.model.Trailer
            r1.<init>()
        L12:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L50
            java.lang.String r2 = r4.nextName()
            java.lang.String r3 = "flavor"
            boolean r3 = r3.equals(r2)
            if (r3 == 0) goto L2b
            java.lang.String r2 = r4.nextString()
            r1.flavor = r2
            goto L12
        L2b:
            java.lang.String r3 = "url"
            boolean r3 = r3.equals(r2)
            if (r3 == 0) goto L3b
            java.lang.String r2 = r4.nextString()
            r1.setAssetUrl(r2)
            goto L12
        L3b:
            java.lang.String r3 = "duration"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L4c
            int r2 = r4.nextInt()
            long r2 = (long) r2
            r1.setPlaybackDuration(r2)
            goto L12
        L4c:
            r4.skipValue()
            goto L12
        L50:
            r4.endObject()
            java.lang.String r2 = r1.getAssetUrl()
            java.lang.String r2 = android.webkit.MimeTypeMap.getFileExtensionFromUrl(r2)
            java.lang.String r3 = "mov"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L4
            r0.add(r1)
            goto L4
        L67:
            r4.endArray()
            return r0
    }

    private java.util.List<com.apple.android.music.model.Trailer> parseMovieClipObject(com.google.gson.stream.JsonReader r6) throws java.io.IOException {
            r5 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r6.beginObject()
            r1 = 0
            r2 = r1
        La:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L41
            java.lang.String r3 = r6.nextName()
            java.lang.String r4 = "title"
            boolean r4 = r4.equals(r3)
            if (r4 == 0) goto L21
            java.lang.String r1 = r6.nextString()
            goto La
        L21:
            java.lang.String r4 = "previewArtwork"
            boolean r4 = r4.equals(r3)
            if (r4 == 0) goto L30
            com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter r2 = r5.artworkUrlTypeAdapter
            java.lang.String r2 = r2.read2(r6)
            goto La
        L30:
            java.lang.String r4 = "clipAssets"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L3d
            java.util.List r0 = parseClipAssets(r6)
            goto La
        L3d:
            r6.skipValue()
            goto La
        L41:
            r6.endObject()
            java.util.Iterator r5 = r0.iterator()
        L48:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L5b
            java.lang.Object r6 = r5.next()
            com.apple.android.music.model.Trailer r6 = (com.apple.android.music.model.Trailer) r6
            r6.setTitle(r1)
            r6.setImageUrl(r2)
            goto L48
        L5b:
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ java.util.List<java.util.List<com.apple.android.music.model.Trailer>> read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            java.util.List r0 = r0.read2(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public java.util.List<java.util.List<com.apple.android.music.model.Trailer>> read2(com.google.gson.stream.JsonReader r4) throws java.io.IOException {
            r3 = this;
            java.util.ArrayList r0 = Hd.a.d(r4)
        L4:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L1e
            com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.BEGIN_OBJECT
            com.google.gson.stream.JsonToken r2 = r4.peek()
            if (r1 != r2) goto L1a
            java.util.List r1 = r3.parseMovieClipObject(r4)
            r0.add(r1)
            goto L4
        L1a:
            r4.skipValue()
            goto L4
        L1e:
            r4.endArray()
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, java.util.List<java.util.List<com.apple.android.music.model.Trailer>> r2) throws java.io.IOException {
            r0 = this;
            java.util.List r2 = (java.util.List) r2
            r0.write2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, java.util.List<java.util.List<com.apple.android.music.model.Trailer>> r2) throws java.io.IOException {
            r0 = this;
            return
    }
}
