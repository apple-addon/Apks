package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4853d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Class<?> f55423a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f55424b = false;

    static {
            java.lang.String r0 = "libcore.io.Memory"
            r1 = 0
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Throwable -> L8
            goto L9
        L8:
            r0 = r1
        L9:
            com.google.crypto.tink.shaded.protobuf.C4853d.f55423a = r0
            java.lang.String r0 = "org.robolectric.Robolectric"
            java.lang.Class r1 = java.lang.Class.forName(r0)     // Catch: java.lang.Throwable -> L11
        L11:
            if (r1 == 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            com.google.crypto.tink.shaded.protobuf.C4853d.f55424b = r0
            return
    }

    public static boolean a() {
            java.lang.Class<?> r0 = com.google.crypto.tink.shaded.protobuf.C4853d.f55423a
            if (r0 == 0) goto La
            boolean r0 = com.google.crypto.tink.shaded.protobuf.C4853d.f55424b
            if (r0 != 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }
}
