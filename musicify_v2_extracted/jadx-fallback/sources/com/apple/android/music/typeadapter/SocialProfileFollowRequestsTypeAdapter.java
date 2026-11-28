package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class SocialProfileFollowRequestsTypeAdapter extends com.google.gson.TypeAdapter<java.util.List<java.lang.String>> {
    public SocialProfileFollowRequestsTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ java.util.List<java.lang.String> read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            java.util.List r0 = r0.read2(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public java.util.List<java.lang.String> read2(com.google.gson.stream.JsonReader r3) throws java.io.IOException {
            r2 = this;
            r3.beginArray()
            com.google.gson.stream.JsonToken r2 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r0 = r3.peek()
            if (r2 != r0) goto L10
            r3.nextNull()
            r2 = 0
            return r2
        L10:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L15:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L40
            r3.beginObject()
        L1e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L3c
            java.lang.String r0 = r3.nextName()
            java.lang.String r1 = "followerProfileId"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L38
            java.lang.String r0 = r3.nextString()
            r2.add(r0)
            goto L1e
        L38:
            r3.skipValue()
            goto L1e
        L3c:
            r3.endObject()
            goto L15
        L40:
            r3.endArray()
            return r2
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, java.util.List<java.lang.String> r2) throws java.io.IOException {
            r0 = this;
            java.util.List r2 = (java.util.List) r2
            r0.write2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, java.util.List<java.lang.String> r2) throws java.io.IOException {
            r0 = this;
            r1.beginObject()
            r1.endObject()
            return
    }
}
