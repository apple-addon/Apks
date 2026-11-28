package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class TvEpisodeSubTypeAdapter extends com.google.gson.TypeAdapter<com.apple.android.music.model.TvEpisode.VideoSubType> {
    public TvEpisodeSubTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public com.apple.android.music.model.TvEpisode.VideoSubType read(com.google.gson.stream.JsonReader r3) throws java.io.IOException {
            r2 = this;
            com.apple.android.music.model.TvEpisode$VideoSubType r2 = com.apple.android.music.model.TvEpisode.VideoSubType.NONE
            com.google.gson.stream.JsonToken r0 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r1 = r3.peek()
            if (r0 != r1) goto Lf
            r3.nextNull()
            r2 = 0
            return r2
        Lf:
            java.lang.String r3 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r3)
            if (r3 == 0) goto L49
            com.apple.android.music.model.TvEpisode$VideoSubType r0 = com.apple.android.music.model.TvEpisode.VideoSubType.TRAILER
            java.lang.String r1 = r0.toString()
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L22
            return r0
        L22:
            com.apple.android.music.model.TvEpisode$VideoSubType r0 = com.apple.android.music.model.TvEpisode.VideoSubType.EPISODE
            java.lang.String r1 = r0.toString()
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L2f
            return r0
        L2f:
            com.apple.android.music.model.TvEpisode$VideoSubType r0 = com.apple.android.music.model.TvEpisode.VideoSubType.EPISODEBONUS
            java.lang.String r1 = r0.toString()
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L3c
            return r0
        L3c:
            com.apple.android.music.model.TvEpisode$VideoSubType r0 = com.apple.android.music.model.TvEpisode.VideoSubType.SEASONBONUS
            java.lang.String r1 = r0.toString()
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L49
            return r0
        L49:
            return r2
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ com.apple.android.music.model.TvEpisode.VideoSubType read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.TvEpisode$VideoSubType r0 = r0.read(r1)
            return r0
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.TvEpisode.VideoSubType r2) throws java.io.IOException {
            r0 = this;
            java.lang.String r0 = r2.toString()
            r1.value(r0)
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.TvEpisode.VideoSubType r2) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.TvEpisode$VideoSubType r2 = (com.apple.android.music.model.TvEpisode.VideoSubType) r2
            r0.write2(r1, r2)
            return
    }
}
