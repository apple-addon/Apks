package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.v6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4526v6 extends com.google.android.gms.internal.cast.U1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.logging.Logger f53347d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f53348e = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.gms.internal.cast.C4534w6 f53349c;

    static {
            java.lang.Class<com.google.android.gms.internal.cast.v6> r0 = com.google.android.gms.internal.cast.AbstractC4526v6.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            com.google.android.gms.internal.cast.AbstractC4526v6.f53347d = r0
            boolean r0 = com.google.android.gms.internal.cast.C4416i.f53154e
            com.google.android.gms.internal.cast.AbstractC4526v6.f53348e = r0
            return
    }

    public AbstractC4526v6() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static int b(int r0) {
            int r0 = java.lang.Integer.numberOfLeadingZeros(r0)
            int r0 = r0 * 9
            int r0 = 352 - r0
            int r0 = r0 >>> 6
            return r0
    }

    public static int c(long r0) {
            int r0 = java.lang.Long.numberOfLeadingZeros(r0)
            int r0 = r0 * 9
            int r0 = 640 - r0
            int r0 = r0 >>> 6
            return r0
    }

    public static int d(java.lang.String r1) {
            int r1 = com.google.android.gms.internal.cast.C4432k.a(r1)     // Catch: com.google.android.gms.internal.cast.C4424j -> L5
            goto Lc
        L5:
            java.nio.charset.Charset r0 = com.google.android.gms.internal.cast.Q6.f52973a
            byte[] r1 = r1.getBytes(r0)
            int r1 = r1.length
        Lc:
            int r0 = b(r1)
            int r0 = r0 + r1
            return r0
    }
}
