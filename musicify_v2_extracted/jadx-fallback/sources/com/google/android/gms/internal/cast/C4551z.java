package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4551z extends com.google.android.gms.internal.cast.K6 implements com.google.android.gms.internal.cast.j7 {
    private static final com.google.android.gms.internal.cast.C4551z zzd = null;
    private com.google.android.gms.internal.cast.P6 zzb;

    static {
            com.google.android.gms.internal.cast.z r0 = new com.google.android.gms.internal.cast.z
            r0.<init>()
            com.google.android.gms.internal.cast.C4551z.zzd = r0
            java.lang.Class<com.google.android.gms.internal.cast.z> r1 = com.google.android.gms.internal.cast.C4551z.class
            com.google.android.gms.internal.cast.K6.j(r1, r0)
            return
    }

    public C4551z() {
            r1 = this;
            r1.<init>()
            com.google.android.gms.internal.cast.p7 r0 = com.google.android.gms.internal.cast.p7.f53245e
            r1.zzb = r0
            return
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final java.lang.Object l(int r2, com.google.android.gms.internal.cast.K6 r3) {
            r1 = this;
            int r2 = r2 + (-1)
            if (r2 == 0) goto L35
            r1 = 2
            if (r2 == r1) goto L23
            r1 = 3
            if (r2 == r1) goto L1d
            r1 = 4
            if (r2 == r1) goto L15
            r1 = 5
            if (r2 != r1) goto L13
            com.google.android.gms.internal.cast.z r1 = com.google.android.gms.internal.cast.C4551z.zzd
            return r1
        L13:
            r1 = 0
            throw r1
        L15:
            com.google.android.gms.internal.cast.y r1 = new com.google.android.gms.internal.cast.y
            com.google.android.gms.internal.cast.z r2 = com.google.android.gms.internal.cast.C4551z.zzd
            r1.<init>(r2)
            return r1
        L1d:
            com.google.android.gms.internal.cast.z r1 = new com.google.android.gms.internal.cast.z
            r1.<init>()
            return r1
        L23:
            java.lang.String r1 = "zzb"
            java.lang.Class<com.google.android.gms.internal.cast.B> r2 = com.google.android.gms.internal.cast.B.class
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            com.google.android.gms.internal.cast.z r2 = com.google.android.gms.internal.cast.C4551z.zzd
            com.google.android.gms.internal.cast.q7 r3 = new com.google.android.gms.internal.cast.q7
            java.lang.String r0 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b"
            r3.<init>(r2, r0, r1)
            return r3
        L35:
            r1 = 1
            java.lang.Byte r1 = java.lang.Byte.valueOf(r1)
            return r1
    }
}
