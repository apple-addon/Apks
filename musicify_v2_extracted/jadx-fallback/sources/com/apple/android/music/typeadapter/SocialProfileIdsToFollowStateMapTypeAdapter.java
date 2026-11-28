package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class SocialProfileIdsToFollowStateMapTypeAdapter extends com.google.gson.TypeAdapter<java.util.Map<java.lang.String, com.apple.android.music.model.SocialProfileStatus>> {
    public SocialProfileIdsToFollowStateMapTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ java.util.Map<java.lang.String, com.apple.android.music.model.SocialProfileStatus> read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            java.util.Map r0 = r0.read2(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public java.util.Map<java.lang.String, com.apple.android.music.model.SocialProfileStatus> read2(com.google.gson.stream.JsonReader r7) throws java.io.IOException {
            r6 = this;
            r7.beginArray()
            com.google.gson.stream.JsonToken r6 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r0 = r7.peek()
            r1 = 0
            if (r6 != r0) goto L10
            r7.nextNull()
            return r1
        L10:
            F.a r6 = new F.a
            r6.<init>()
            com.apple.android.music.typeadapter.SocialProfileFollowStatusTypeAdapter r0 = new com.apple.android.music.typeadapter.SocialProfileFollowStatusTypeAdapter
            r0.<init>()
        L1a:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L58
            r7.beginObject()
            r2 = r1
            r3 = r2
        L25:
            boolean r4 = r7.hasNext()
            if (r4 == 0) goto L4d
            java.lang.String r4 = r7.nextName()
            java.lang.String r5 = "id"
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L3c
            java.lang.String r2 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r7)
            goto L25
        L3c:
            java.lang.String r5 = "followState"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L49
            com.apple.android.music.model.SocialProfileStatus r3 = r0.read(r7)
            goto L25
        L49:
            r7.skipValue()
            goto L25
        L4d:
            r7.endObject()
            if (r2 == 0) goto L1a
            if (r3 == 0) goto L1a
            r6.put(r2, r3)
            goto L1a
        L58:
            r7.endArray()
            return r6
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, java.util.Map<java.lang.String, com.apple.android.music.model.SocialProfileStatus> r2) throws java.io.IOException {
            r0 = this;
            java.util.Map r2 = (java.util.Map) r2
            r0.write2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, java.util.Map<java.lang.String, com.apple.android.music.model.SocialProfileStatus> r2) throws java.io.IOException {
            r0 = this;
            r1.beginObject()
            r1.endObject()
            return
    }
}
