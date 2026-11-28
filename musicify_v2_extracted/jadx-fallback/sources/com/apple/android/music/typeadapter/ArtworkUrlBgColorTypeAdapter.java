package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ArtworkUrlBgColorTypeAdapter extends com.google.gson.TypeAdapter<p448w2.b<java.lang.String, java.lang.Integer>> {
    public static final java.lang.String FIELD_NAME_BACKGROUND_COLOR = "bgColor";
    public static final java.lang.String FIELD_NAME_URL = "url";

    public ArtworkUrlBgColorTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ p448w2.b<java.lang.String, java.lang.Integer> read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            w2.b r0 = r0.read2(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public p448w2.b<java.lang.String, java.lang.Integer> read2(com.google.gson.stream.JsonReader r4) throws java.io.IOException {
            r3 = this;
            com.google.gson.stream.JsonToken r3 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r0 = r4.peek()
            r1 = 0
            if (r3 != r0) goto Ld
            r4.nextNull()
            return r1
        Ld:
            r4.beginObject()
            r3 = 0
        L11:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L4c
            java.lang.String r0 = r4.nextName()
            java.lang.String r2 = "url"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L29
            java.lang.String r0 = r4.nextString()
            r1 = r0
            goto L11
        L29:
            java.lang.String r2 = "bgColor"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L48
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "#"
            r3.<init>(r0)
            java.lang.String r0 = r4.nextString()
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            int r3 = android.graphics.Color.parseColor(r3)
            goto L11
        L48:
            r4.skipValue()
            goto L11
        L4c:
            r4.endObject()
            w2.b r4 = new w2.b
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4.<init>(r1, r3)
            return r4
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, p448w2.b<java.lang.String, java.lang.Integer> r2) throws java.io.IOException {
            r0 = this;
            w2.b r2 = (p448w2.b) r2
            r0.write2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r2, p448w2.b<java.lang.String, java.lang.Integer> r3) throws java.io.IOException {
            r1 = this;
            r2.beginObject()
            java.lang.String r1 = "url"
            com.google.gson.stream.JsonWriter r1 = r2.name(r1)
            F r0 = r3.f80194a
            java.lang.String r0 = (java.lang.String) r0
            r1.value(r0)
            java.lang.String r1 = "bgColor"
            com.google.gson.stream.JsonWriter r1 = r2.name(r1)
            S r3 = r3.f80195b
            java.lang.Number r3 = (java.lang.Number) r3
            r1.value(r3)
            r2.endObject()
            return
    }
}
