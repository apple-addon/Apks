package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class TypeAdapterUtil {
    public TypeAdapterUtil() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.lang.String nextHTMLString(com.google.gson.stream.JsonReader r0) throws java.io.IOException {
            java.lang.String r0 = nextOptionalString(r0)
            if (r0 == 0) goto Lf
            android.text.Spanned r0 = android.text.Html.fromHtml(r0)
            java.lang.String r0 = r0.toString()
            return r0
        Lf:
            r0 = 0
            return r0
    }

    public static java.lang.String nextOptionalString(com.google.gson.stream.JsonReader r2) throws java.io.IOException {
            com.google.gson.stream.JsonToken r0 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r1 = r2.peek()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L11
            r2.nextNull()
            r2 = 0
            return r2
        L11:
            java.lang.String r2 = r2.nextString()
            return r2
    }
}
