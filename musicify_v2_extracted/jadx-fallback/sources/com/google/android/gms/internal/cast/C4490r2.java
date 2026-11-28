package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.r2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4490r2 implements Ed.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.internal.cast.C4490r2 f53273a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ com.google.android.gms.internal.cast.C4490r2 f53274b = null;

    static {
            com.google.android.gms.internal.cast.r2 r0 = new com.google.android.gms.internal.cast.r2
            r0.<init>()
            com.google.android.gms.internal.cast.C4490r2.f53273a = r0
            com.google.android.gms.internal.cast.r2 r0 = new com.google.android.gms.internal.cast.r2
            r0.<init>()
            com.google.android.gms.internal.cast.C4490r2.f53274b = r0
            return
    }

    @Override // Ed.g
    public java.lang.Object apply(java.lang.Object r5) {
            r4 = this;
            com.google.android.gms.internal.cast.j6 r5 = (com.google.android.gms.internal.cast.AbstractC4431j6) r5
            r5.getClass()
            r4 = r5
            com.google.android.gms.internal.cast.K6 r4 = (com.google.android.gms.internal.cast.K6) r4     // Catch: java.io.IOException -> L26
            int r0 = r4.a()     // Catch: java.io.IOException -> L26
            byte[] r1 = new byte[r0]     // Catch: java.io.IOException -> L26
            java.util.logging.Logger r2 = com.google.android.gms.internal.cast.AbstractC4526v6.f53347d     // Catch: java.io.IOException -> L26
            com.google.android.gms.internal.cast.t6 r2 = new com.google.android.gms.internal.cast.t6     // Catch: java.io.IOException -> L26
            r2.<init>(r1, r0)     // Catch: java.io.IOException -> L26
            r4.h(r2)     // Catch: java.io.IOException -> L26
            int r4 = r2.f53322h     // Catch: java.io.IOException -> L26
            int r0 = r0 - r4
            if (r0 != 0) goto L1e
            return r1
        L1e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.io.IOException -> L26
            java.lang.String r0 = "Did not write as much data as expected."
            r4.<init>(r0)     // Catch: java.io.IOException -> L26
            throw r4     // Catch: java.io.IOException -> L26
        L26:
            r4 = move-exception
            java.lang.Class r5 = r5.getClass()
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r5 = r5.getName()
            int r1 = r5.length()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r1 = r1 + 72
            r2.<init>(r1)
            java.lang.String r1 = "Serializing "
            java.lang.String r3 = " to a byte array threw an IOException (should never happen)."
            java.lang.String r5 = F9.k.c(r2, r1, r5, r3)
            r0.<init>(r5, r4)
            throw r0
    }
}
