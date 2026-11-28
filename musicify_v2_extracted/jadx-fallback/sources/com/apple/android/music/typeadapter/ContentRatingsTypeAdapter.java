package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ContentRatingsTypeAdapter extends com.google.gson.TypeAdapter<com.apple.android.music.model.ContentRating> {
    private static final java.lang.String FIELD_NAME_NAME = "name";
    private static final java.lang.String FIELD_NAME_RANK = "rank";
    private static final java.lang.String FIELD_NAME_RIAA = "riaa";
    private static final java.lang.String FIELD_NAME_VALUE = "value";
    private static final java.lang.String VALUE_EXPLICIT = "Explicit";

    public ContentRatingsTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    private com.apple.android.music.model.ContentRating parseRatingObject(com.google.gson.stream.JsonReader r3) throws java.io.IOException {
            r2 = this;
            com.apple.android.music.model.ContentRating r2 = new com.apple.android.music.model.ContentRating
            r2.<init>()
            r3.beginObject()
        L8:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L5c
            java.lang.String r0 = r3.nextName()
            java.lang.String r1 = "name"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L22
            java.lang.String r0 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r3)
            r2.setName(r0)
            goto L8
        L22:
            java.lang.String r1 = "value"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L3d
            java.lang.String r0 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r3)
            if (r0 == 0) goto L8
            float r0 = java.lang.Float.parseFloat(r0)
            int r0 = (int) r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.setValue(r0)
            goto L8
        L3d:
            java.lang.String r1 = "rank"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L58
            java.lang.String r0 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r3)
            if (r0 == 0) goto L8
            float r0 = java.lang.Float.parseFloat(r0)
            int r0 = (int) r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.setRank(r0)
            goto L8
        L58:
            r3.skipValue()
            goto L8
        L5c:
            r3.endObject()
            return r2
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public com.apple.android.music.model.ContentRating read(com.google.gson.stream.JsonReader r4) throws java.io.IOException {
            r3 = this;
            com.apple.android.music.model.ContentRating r0 = new com.apple.android.music.model.ContentRating
            r0.<init>()
            com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r2 = r4.peek()
            if (r1 != r2) goto L12
            r4.nextNull()
            r3 = 0
            return r3
        L12:
            r4.beginObject()
        L15:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L5b
            java.lang.String r0 = r4.nextName()
            com.apple.android.music.model.ContentRating r1 = r3.parseRatingObject(r4)
            r1.setRatingType(r0)
            java.lang.String r2 = "riaa"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L47
            java.lang.String r0 = "Explicit"
            java.lang.String r2 = r1.getName()
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L3d
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            goto L3f
        L3d:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        L3f:
            boolean r0 = r0.booleanValue()
            r1.setExplicit(r0)
            goto L59
        L47:
            java.lang.Integer r0 = r1.getValue()
            int r0 = r0.intValue()
            r2 = 500(0x1f4, float:7.0E-43)
            if (r0 < r2) goto L55
            r0 = 1
            goto L56
        L55:
            r0 = 0
        L56:
            r1.setExplicit(r0)
        L59:
            r0 = r1
            goto L15
        L5b:
            r4.endObject()
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ com.apple.android.music.model.ContentRating read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.ContentRating r0 = r0.read(r1)
            return r0
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r2, com.apple.android.music.model.ContentRating r3) throws java.io.IOException {
            r1 = this;
            r2.beginObject()
            java.lang.String r1 = r3.getRatingType()
            if (r1 == 0) goto L30
            java.lang.String r1 = r3.getRatingType()
            r2.name(r1)
            r2.beginObject()
            java.lang.String r1 = "name"
            com.google.gson.stream.JsonWriter r1 = r2.name(r1)
            java.lang.String r0 = r3.getName()
            r1.value(r0)
            java.lang.String r1 = "value"
            com.google.gson.stream.JsonWriter r1 = r2.name(r1)
            java.lang.Integer r3 = r3.getValue()
            r1.value(r3)
            r2.endObject()
        L30:
            r2.endObject()
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.ContentRating r2) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.ContentRating r2 = (com.apple.android.music.model.ContentRating) r2
            r0.write2(r1, r2)
            return
    }
}
