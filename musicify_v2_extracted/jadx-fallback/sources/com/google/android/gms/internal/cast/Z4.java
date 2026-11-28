package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z4 extends com.google.android.gms.internal.cast.K6 implements com.google.android.gms.internal.cast.j7 {
    private static final com.google.android.gms.internal.cast.Z4 zzg = null;
    private int zzb;
    private long zzd;
    private long zze;
    private com.google.android.gms.internal.cast.P6 zzf;

    static {
            com.google.android.gms.internal.cast.Z4 r0 = new com.google.android.gms.internal.cast.Z4
            r0.<init>()
            com.google.android.gms.internal.cast.Z4.zzg = r0
            java.lang.Class<com.google.android.gms.internal.cast.Z4> r1 = com.google.android.gms.internal.cast.Z4.class
            com.google.android.gms.internal.cast.K6.j(r1, r0)
            return
    }

    public Z4() {
            r1 = this;
            r1.<init>()
            com.google.android.gms.internal.cast.p7 r0 = com.google.android.gms.internal.cast.p7.f53245e
            r1.zzf = r0
            return
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final java.lang.Object l(int r3, com.google.android.gms.internal.cast.K6 r4) {
            r2 = this;
            int r3 = r3 + (-1)
            if (r3 == 0) goto L3b
            r2 = 2
            if (r3 == r2) goto L23
            r2 = 3
            if (r3 == r2) goto L1d
            r2 = 4
            if (r3 == r2) goto L15
            r2 = 5
            if (r3 != r2) goto L13
            com.google.android.gms.internal.cast.Z4 r2 = com.google.android.gms.internal.cast.Z4.zzg
            return r2
        L13:
            r2 = 0
            throw r2
        L15:
            com.google.android.gms.internal.cast.Y4 r2 = new com.google.android.gms.internal.cast.Y4
            com.google.android.gms.internal.cast.Z4 r3 = com.google.android.gms.internal.cast.Z4.zzg
            r2.<init>(r3)
            return r2
        L1d:
            com.google.android.gms.internal.cast.Z4 r2 = new com.google.android.gms.internal.cast.Z4
            r2.<init>()
            return r2
        L23:
            java.lang.String r2 = "zzd"
            java.lang.String r3 = "zze"
            java.lang.String r4 = "zzb"
            java.lang.String r0 = "zzf"
            java.lang.Class<com.google.android.gms.internal.cast.b5> r1 = com.google.android.gms.internal.cast.C4366b5.class
            java.lang.Object[] r2 = new java.lang.Object[]{r4, r2, r3, r0, r1}
            com.google.android.gms.internal.cast.Z4 r3 = com.google.android.gms.internal.cast.Z4.zzg
            com.google.android.gms.internal.cast.q7 r4 = new com.google.android.gms.internal.cast.q7
            java.lang.String r0 = "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003\u001b"
            r4.<init>(r3, r0, r2)
            return r4
        L3b:
            r2 = 1
            java.lang.Byte r2 = java.lang.Byte.valueOf(r2)
            return r2
    }
}
