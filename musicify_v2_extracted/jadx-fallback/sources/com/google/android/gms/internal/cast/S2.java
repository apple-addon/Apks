package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S2 extends com.google.android.gms.internal.cast.K6 implements com.google.android.gms.internal.cast.j7 {
    private static final com.google.android.gms.internal.cast.S2 zzh = null;
    private int zzb;
    private com.google.android.gms.internal.cast.Z2 zzd;
    private com.google.android.gms.internal.cast.C4445l4 zze;
    private com.google.android.gms.internal.cast.P6 zzf;
    private com.google.android.gms.internal.cast.N6 zzg;

    static {
            com.google.android.gms.internal.cast.S2 r0 = new com.google.android.gms.internal.cast.S2
            r0.<init>()
            com.google.android.gms.internal.cast.S2.zzh = r0
            java.lang.Class<com.google.android.gms.internal.cast.S2> r1 = com.google.android.gms.internal.cast.S2.class
            com.google.android.gms.internal.cast.K6.j(r1, r0)
            return
    }

    public S2() {
            r1 = this;
            r1.<init>()
            com.google.android.gms.internal.cast.p7 r0 = com.google.android.gms.internal.cast.p7.f53245e
            r1.zzf = r0
            com.google.android.gms.internal.cast.L6 r0 = com.google.android.gms.internal.cast.L6.f52948e
            r1.zzg = r0
            return
    }

    public static com.google.android.gms.internal.cast.R2 p() {
            com.google.android.gms.internal.cast.S2 r0 = com.google.android.gms.internal.cast.S2.zzh
            com.google.android.gms.internal.cast.H6 r0 = r0.f()
            com.google.android.gms.internal.cast.R2 r0 = (com.google.android.gms.internal.cast.R2) r0
            return r0
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final java.lang.Object l(int r8, com.google.android.gms.internal.cast.K6 r9) {
            r7 = this;
            int r8 = r8 + (-1)
            if (r8 == 0) goto L3f
            r7 = 2
            if (r8 == r7) goto L23
            r7 = 3
            if (r8 == r7) goto L1d
            r7 = 4
            if (r8 == r7) goto L15
            r7 = 5
            if (r8 != r7) goto L13
            com.google.android.gms.internal.cast.S2 r7 = com.google.android.gms.internal.cast.S2.zzh
            return r7
        L13:
            r7 = 0
            throw r7
        L15:
            com.google.android.gms.internal.cast.R2 r7 = new com.google.android.gms.internal.cast.R2
            com.google.android.gms.internal.cast.S2 r8 = com.google.android.gms.internal.cast.S2.zzh
            r7.<init>(r8)
            return r7
        L1d:
            com.google.android.gms.internal.cast.S2 r7 = new com.google.android.gms.internal.cast.S2
            r7.<init>()
            return r7
        L23:
            com.google.android.gms.internal.cast.M2 r6 = com.google.android.gms.internal.cast.M2.f52952a
            java.lang.Class<com.google.android.gms.internal.cast.f4> r4 = com.google.android.gms.internal.cast.C4397f4.class
            java.lang.String r5 = "zzg"
            java.lang.String r0 = "zzb"
            java.lang.String r1 = "zzd"
            java.lang.String r2 = "zze"
            java.lang.String r3 = "zzf"
            java.lang.Object[] r7 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6}
            com.google.android.gms.internal.cast.S2 r8 = com.google.android.gms.internal.cast.S2.zzh
            com.google.android.gms.internal.cast.q7 r9 = new com.google.android.gms.internal.cast.q7
            java.lang.String r0 = "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ"
            r9.<init>(r8, r0, r7)
            return r9
        L3f:
            r7 = 1
            java.lang.Byte r7 = java.lang.Byte.valueOf(r7)
            return r7
    }

    public final /* synthetic */ void q(com.google.android.gms.internal.cast.Z2 r1) {
            r0 = this;
            r0.zzd = r1
            int r1 = r0.zzb
            r1 = r1 | 1
            r0.zzb = r1
            return
    }

    public final void r(java.util.ArrayList r3) {
            r2 = this;
            com.google.android.gms.internal.cast.N6 r0 = r2.zzg
            r1 = r0
            com.google.android.gms.internal.cast.l6 r1 = (com.google.android.gms.internal.cast.AbstractC4447l6) r1
            boolean r1 = r1.f53189a
            if (r1 != 0) goto L16
            int r1 = r0.size()
            int r1 = r1 + r1
            com.google.android.gms.internal.cast.L6 r0 = (com.google.android.gms.internal.cast.L6) r0
            com.google.android.gms.internal.cast.L6 r0 = r0.e(r1)
            r2.zzg = r0
        L16:
            java.util.Iterator r3 = r3.iterator()
        L1a:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L32
            java.lang.Object r0 = r3.next()
            com.google.android.gms.internal.cast.N2 r0 = (com.google.android.gms.internal.cast.N2) r0
            com.google.android.gms.internal.cast.N6 r1 = r2.zzg
            int r0 = r0.a()
            com.google.android.gms.internal.cast.L6 r1 = (com.google.android.gms.internal.cast.L6) r1
            r1.g(r0)
            goto L1a
        L32:
            return
    }
}
