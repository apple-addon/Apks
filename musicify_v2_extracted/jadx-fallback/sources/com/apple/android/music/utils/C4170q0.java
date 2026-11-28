package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4170q0 {

    /* JADX INFO: renamed from: com.apple.android.music.utils.q0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public static final java.lang.Integer a(com.apple.android.music.mediaapi.models.internals.Relationship r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r1 = r1.getNext()
            java.lang.Integer r1 = b(r1)
            return r1
    }

    public static final java.lang.Integer b(java.lang.String r2) {
            r0 = 0
            if (r2 == 0) goto L24
            android.net.Uri r2 = android.net.Uri.parse(r2)     // Catch: java.lang.Exception -> Le
            java.lang.String r1 = "offset"
            java.lang.String r2 = r2.getQueryParameter(r1)     // Catch: java.lang.Exception -> Le
            goto L1a
        Le:
            java.lang.Class<com.apple.android.music.utils.q0$a> r2 = com.apple.android.music.utils.C4170q0.a.class
            java.lang.reflect.Method r2 = r2.getEnclosingMethod()
            if (r2 == 0) goto L19
            r2.getName()
        L19:
            r2 = r0
        L1a:
            if (r2 == 0) goto L24
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.NumberFormatException -> L24
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.NumberFormatException -> L24
        L24:
            return r0
    }

    public static final int c(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            q8.W2 r0 = new q8.W2
            r0.<init>()
            int r1 = r0.b(r1)
            if (r1 <= 0) goto L11
            return r1
        L11:
            r1 = -1
            return r1
    }
}
