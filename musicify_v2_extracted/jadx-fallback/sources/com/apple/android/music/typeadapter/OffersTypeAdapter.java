package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class OffersTypeAdapter extends com.google.gson.TypeAdapter<com.apple.android.music.model.Offer> {
    private static final java.lang.String EXPECTED_RELEASE_DATE = "expectedReleaseDate";
    private static final java.lang.String FIELD_NAME_TYPE = "type";
    private static final java.lang.String VALUE_PREORDER = "preorder";
    private static final java.lang.String VALUE_SUBSCRIPTION = "subscription";

    public OffersTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public com.apple.android.music.model.Offer read(com.google.gson.stream.JsonReader r8) throws java.io.IOException {
            r7 = this;
            com.apple.android.music.model.Offer r7 = new com.apple.android.music.model.Offer
            r7.<init>()
            r0 = 0
            r7.available = r0
            com.google.gson.stream.JsonToken r0 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r1 = r8.peek()
            if (r0 != r1) goto L14
            r8.nextNull()
            return r7
        L14:
            r8.beginArray()
            r0 = 0
            r2 = r0
        L1a:
            boolean r4 = r8.hasNext()
            if (r4 == 0) goto Lf3
            r8.beginObject()
        L23:
            boolean r4 = r8.hasNext()
            if (r4 == 0) goto Lee
            java.lang.String r4 = r8.nextName()
            java.lang.String r5 = "type"
            boolean r5 = r5.equals(r4)
            r6 = 1
            if (r5 == 0) goto L52
            java.lang.String r4 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r8)
            java.lang.String r5 = "subscription"
            boolean r5 = r5.equals(r4)
            if (r5 == 0) goto L47
            r7.available = r6
            r7.duration = r2
            goto L23
        L47:
            java.lang.String r5 = "preorder"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L23
            r7.isPrerelease = r6
            goto L23
        L52:
            java.lang.String r5 = "assets"
            boolean r5 = r5.equals(r4)
            if (r5 == 0) goto Ld4
            r8.beginArray()
        L5d:
            boolean r4 = r8.hasNext()
            if (r4 == 0) goto Lcf
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 == 0) goto L70
            boolean r4 = r7.hasHD
            if (r4 != 0) goto L6c
            goto L70
        L6c:
            r8.skipValue()
            goto L5d
        L70:
            r8.beginObject()
        L73:
            boolean r4 = r8.hasNext()
            if (r4 == 0) goto Lcb
            java.lang.String r4 = r8.nextName()
            java.lang.String r5 = "duration"
            boolean r5 = r5.equals(r4)
            if (r5 == 0) goto L9e
            com.google.gson.stream.JsonToken r4 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r5 = r8.peek()
            if (r4 != r5) goto L91
            r8.nextNull()
            goto L73
        L91:
            long r2 = r8.nextLong()
            long r4 = r7.duration
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 != 0) goto L73
            r7.duration = r2
            goto L73
        L9e:
            java.lang.String r5 = "flavor"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto Lc7
            com.google.gson.stream.JsonToken r4 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r5 = r8.peek()
            if (r4 != r5) goto Lb2
            r8.nextNull()
            goto L73
        Lb2:
            java.lang.String r4 = r8.nextString()
            if (r4 == 0) goto L73
            java.lang.String r4 = r4.toLowerCase()
            java.lang.String r5 = "hd"
            boolean r4 = r4.contains(r5)
            if (r4 == 0) goto L73
            r7.hasHD = r6
            goto L73
        Lc7:
            r8.skipValue()
            goto L73
        Lcb:
            r8.endObject()
            goto L5d
        Lcf:
            r8.endArray()
            goto L23
        Ld4:
            java.lang.String r5 = "expectedReleaseDate"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto Le9
            com.apple.android.music.typeadapter.ReleaseDateTypeAdapter r4 = new com.apple.android.music.typeadapter.ReleaseDateTypeAdapter
            r4.<init>()
            java.util.Date r4 = r4.read2(r8)
            r7.expectedReleaseDate = r4
            goto L23
        Le9:
            r8.skipValue()
            goto L23
        Lee:
            r8.endObject()
            goto L1a
        Lf3:
            r8.endArray()
            return r7
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ com.apple.android.music.model.Offer read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.Offer r0 = r0.read(r1)
            return r0
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r3, com.apple.android.music.model.Offer r4) throws java.io.IOException {
            r2 = this;
            r3.beginArray()
            if (r4 == 0) goto L25
            boolean r2 = r4.available
            if (r2 == 0) goto L25
            r3.beginObject()
            java.lang.String r2 = "type"
            com.google.gson.stream.JsonWriter r2 = r3.name(r2)
            java.lang.String r0 = "subscription"
            r2.value(r0)
            java.lang.String r2 = "duration"
            com.google.gson.stream.JsonWriter r2 = r3.name(r2)
            long r0 = r4.duration
            r2.value(r0)
            r3.endObject()
        L25:
            r3.endArray()
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.Offer r2) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.Offer r2 = (com.apple.android.music.model.Offer) r2
            r0.write2(r1, r2)
            return
    }
}
