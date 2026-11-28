package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class HasTrackBadgesTypeAdapter extends com.google.gson.TypeAdapter<java.lang.Boolean> {
    public HasTrackBadgesTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public java.lang.Boolean read(com.google.gson.stream.JsonReader r3) throws java.io.IOException {
            r2 = this;
            boolean r2 = r3.hasNext()
            r0 = 0
            if (r2 == 0) goto L26
            r3.beginArray()
        La:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L23
            java.lang.String r2 = r3.nextString()
            java.lang.String r1 = "trackBadges"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L1f
            r2 = 1
            r0 = r2
            goto La
        L1f:
            r3.skipValue()
            goto La
        L23:
            r3.endArray()
        L26:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            return r2
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ java.lang.Boolean read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            java.lang.Boolean r0 = r0.read(r1)
            return r0
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, java.lang.Boolean r2) throws java.io.IOException {
            r0 = this;
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, java.lang.Boolean r2) throws java.io.IOException {
            r0 = this;
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            r0.write2(r1, r2)
            return
    }
}
