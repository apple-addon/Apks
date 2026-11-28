package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B extends com.google.android.gms.internal.cast.K6 implements com.google.android.gms.internal.cast.j7 {
    private static final com.google.android.gms.internal.cast.B zzg = null;
    private int zzb;
    private long zzd;
    private long zze;
    private int zzf;

    static {
            com.google.android.gms.internal.cast.B r0 = new com.google.android.gms.internal.cast.B
            r0.<init>()
            com.google.android.gms.internal.cast.B.zzg = r0
            java.lang.Class<com.google.android.gms.internal.cast.B> r1 = com.google.android.gms.internal.cast.B.class
            com.google.android.gms.internal.cast.K6.j(r1, r0)
            return
    }

    public B() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final java.lang.Object l(int r2, com.google.android.gms.internal.cast.K6 r3) {
            r1 = this;
            int r2 = r2 + (-1)
            if (r2 == 0) goto L39
            r1 = 2
            if (r2 == r1) goto L23
            r1 = 3
            if (r2 == r1) goto L1d
            r1 = 4
            if (r2 == r1) goto L15
            r1 = 5
            if (r2 != r1) goto L13
            com.google.android.gms.internal.cast.B r1 = com.google.android.gms.internal.cast.B.zzg
            return r1
        L13:
            r1 = 0
            throw r1
        L15:
            com.google.android.gms.internal.cast.A r1 = new com.google.android.gms.internal.cast.A
            com.google.android.gms.internal.cast.B r2 = com.google.android.gms.internal.cast.B.zzg
            r1.<init>(r2)
            return r1
        L1d:
            com.google.android.gms.internal.cast.B r1 = new com.google.android.gms.internal.cast.B
            r1.<init>()
            return r1
        L23:
            java.lang.String r1 = "zzb"
            java.lang.String r2 = "zzd"
            java.lang.String r3 = "zze"
            java.lang.String r0 = "zzf"
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r3, r0}
            com.google.android.gms.internal.cast.B r2 = com.google.android.gms.internal.cast.B.zzg
            com.google.android.gms.internal.cast.q7 r3 = new com.google.android.gms.internal.cast.q7
            java.lang.String r0 = "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003င\u0002"
            r3.<init>(r2, r0, r1)
            return r3
        L39:
            r1 = 1
            java.lang.Byte r1 = java.lang.Byte.valueOf(r1)
            return r1
    }
}
