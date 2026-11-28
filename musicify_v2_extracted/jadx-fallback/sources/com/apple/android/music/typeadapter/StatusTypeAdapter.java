package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class StatusTypeAdapter extends com.google.gson.TypeAdapter<java.lang.Object> {
    public StatusTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.gson.TypeAdapter
    public java.lang.Object read(com.google.gson.stream.JsonReader r3) throws java.io.IOException {
            r2 = this;
            com.google.gson.stream.JsonToken r2 = r3.peek()
            com.google.gson.stream.JsonToken r0 = com.google.gson.stream.JsonToken.NULL
            java.lang.String r1 = "success"
            if (r0 != r2) goto Le
            r3.nextNull()
            return r1
        Le:
            com.google.gson.stream.JsonToken r0 = com.google.gson.stream.JsonToken.STRING
            if (r0 != r2) goto L17
            java.lang.String r2 = r3.nextString()
            return r2
        L17:
            com.google.gson.stream.JsonToken r0 = com.google.gson.stream.JsonToken.NUMBER
            if (r0 != r2) goto L24
            int r2 = r3.nextInt()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L24:
            r3.skipValue()
            return r1
    }

    @Override // com.google.gson.TypeAdapter
    public void write(com.google.gson.stream.JsonWriter r3, java.lang.Object r4) throws java.io.IOException {
            r2 = this;
            if (r4 != 0) goto L6
            r3.nullValue()
            return
        L6:
            boolean r2 = r4 instanceof java.lang.String
            if (r2 == 0) goto L10
            java.lang.String r4 = (java.lang.String) r4
            r3.value(r4)
            return
        L10:
            boolean r2 = r4 instanceof java.lang.Integer
            if (r2 == 0) goto L1f
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r2 = r4.intValue()
            long r0 = (long) r2
            r3.value(r0)
            return
        L1f:
            java.lang.String r2 = "success"
            r3.value(r2)
            return
    }
}
