package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ExplicitTypeAdapter extends com.google.gson.TypeAdapter<java.lang.Boolean> {
    private static final int EXPLICIT_LEVEL = 500;
    private static final java.lang.String FIELD_NAME_NAME = "name";
    private static final java.lang.String FIELD_NAME_RIAA = "riaa";
    private static final java.lang.String FIELD_NAME_VALUE = "value";
    private static final java.lang.String VALUE_EXPLICIT = "Explicit";

    public ExplicitTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    private java.lang.Boolean parseRatingObject(com.google.gson.stream.JsonReader r3) throws java.io.IOException {
            r2 = this;
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r3.beginObject()
        L5:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2d
            java.lang.String r0 = r3.nextName()
            java.lang.String r1 = "name"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L29
            java.lang.String r2 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r3)
            java.lang.String r0 = "Explicit"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L26
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            goto L5
        L26:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            goto L5
        L29:
            r3.skipValue()
            goto L5
        L2d:
            r3.endObject()
            return r2
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public java.lang.Boolean read(com.google.gson.stream.JsonReader r4) throws java.io.IOException {
            r3 = this;
            com.google.gson.stream.JsonToken r0 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r1 = r4.peek()
            if (r0 != r1) goto Le
            r4.nextNull()
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            return r3
        Le:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r4.beginObject()
        L13:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L2e
            java.lang.String r1 = r4.nextName()
            java.lang.String r2 = "riaa"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L2a
            java.lang.Boolean r0 = r3.parseRatingObject(r4)
            goto L13
        L2a:
            r4.skipValue()
            goto L13
        L2e:
            r4.endObject()
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ java.lang.Boolean read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            java.lang.Boolean r0 = r0.read(r1)
            return r0
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r3, java.lang.Boolean r4) throws java.io.IOException {
            r2 = this;
            r3.beginObject()
            boolean r2 = r4.booleanValue()
            if (r2 == 0) goto L2a
            java.lang.String r2 = "riaa"
            r3.name(r2)
            r3.beginObject()
            java.lang.String r2 = "name"
            com.google.gson.stream.JsonWriter r2 = r3.name(r2)
            java.lang.String r4 = "Explicit"
            r2.value(r4)
            java.lang.String r2 = "value"
            com.google.gson.stream.JsonWriter r2 = r3.name(r2)
            r0 = 500(0x1f4, double:2.47E-321)
            r2.value(r0)
            r3.endObject()
        L2a:
            r3.endObject()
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
