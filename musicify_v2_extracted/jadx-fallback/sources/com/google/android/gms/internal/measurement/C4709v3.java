package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4709v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.nio.charset.Charset f53901a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f53902b = null;

    static {
            java.lang.String r0 = "US-ASCII"
            java.nio.charset.Charset.forName(r0)
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            com.google.android.gms.internal.measurement.C4709v3.f53901a = r0
            java.lang.String r0 = "ISO-8859-1"
            java.nio.charset.Charset.forName(r0)
            r0 = 0
            byte[] r1 = new byte[r0]
            com.google.android.gms.internal.measurement.C4709v3.f53902b = r1
            java.nio.ByteBuffer.wrap(r1)
            int r1 = r1.length
            if (r1 < 0) goto L33
            int r0 = r0 - r0
            int r0 = r0 + r1
            if (r0 < 0) goto L2e
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 > r1) goto L27
            return
        L27:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.d()     // Catch: com.google.android.gms.internal.measurement.B3 -> L2c
            throw r0     // Catch: com.google.android.gms.internal.measurement.B3 -> L2c
        L2c:
            r0 = move-exception
            goto L38
        L2e:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.c()     // Catch: com.google.android.gms.internal.measurement.B3 -> L2c
            throw r0     // Catch: com.google.android.gms.internal.measurement.B3 -> L2c
        L33:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.b()     // Catch: com.google.android.gms.internal.measurement.B3 -> L2c
            throw r0     // Catch: com.google.android.gms.internal.measurement.B3 -> L2c
        L38:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r0)
            throw r1
    }

    public static int a(long r2) {
            r0 = 32
            long r0 = r2 >>> r0
            long r2 = r2 ^ r0
            int r2 = (int) r2
            return r2
    }
}
