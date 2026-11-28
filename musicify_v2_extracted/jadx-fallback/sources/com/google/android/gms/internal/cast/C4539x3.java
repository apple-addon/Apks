package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.x3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4539x3 extends com.google.android.gms.internal.cast.K6 implements com.google.android.gms.internal.cast.j7 {
    private static final com.google.android.gms.internal.cast.C4539x3 zzf = null;
    private int zzb;
    private int zzd;
    private int zze;

    static {
            com.google.android.gms.internal.cast.x3 r0 = new com.google.android.gms.internal.cast.x3
            r0.<init>()
            com.google.android.gms.internal.cast.C4539x3.zzf = r0
            java.lang.Class<com.google.android.gms.internal.cast.x3> r1 = com.google.android.gms.internal.cast.C4539x3.class
            com.google.android.gms.internal.cast.K6.j(r1, r0)
            return
    }

    public C4539x3() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.google.android.gms.internal.cast.C4531w3 p() {
            com.google.android.gms.internal.cast.x3 r0 = com.google.android.gms.internal.cast.C4539x3.zzf
            com.google.android.gms.internal.cast.H6 r0 = r0.f()
            com.google.android.gms.internal.cast.w3 r0 = (com.google.android.gms.internal.cast.C4531w3) r0
            return r0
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
            com.google.android.gms.internal.cast.x3 r1 = com.google.android.gms.internal.cast.C4539x3.zzf
            return r1
        L13:
            r1 = 0
            throw r1
        L15:
            com.google.android.gms.internal.cast.w3 r1 = new com.google.android.gms.internal.cast.w3
            com.google.android.gms.internal.cast.x3 r2 = com.google.android.gms.internal.cast.C4539x3.zzf
            r1.<init>(r2)
            return r1
        L1d:
            com.google.android.gms.internal.cast.x3 r1 = new com.google.android.gms.internal.cast.x3
            r1.<init>()
            return r1
        L23:
            com.google.android.gms.internal.cast.F2 r1 = com.google.android.gms.internal.cast.F2.f52901a
            java.lang.String r2 = "zzb"
            java.lang.String r3 = "zzd"
            java.lang.String r0 = "zze"
            java.lang.Object[] r1 = new java.lang.Object[]{r2, r3, r1, r0}
            com.google.android.gms.internal.cast.x3 r2 = com.google.android.gms.internal.cast.C4539x3.zzf
            com.google.android.gms.internal.cast.q7 r3 = new com.google.android.gms.internal.cast.q7
            java.lang.String r0 = "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001"
            r3.<init>(r2, r0, r1)
            return r3
        L39:
            r1 = 1
            java.lang.Byte r1 = java.lang.Byte.valueOf(r1)
            return r1
    }

    public final /* synthetic */ void q(int r2) {
            r1 = this;
            int r0 = r1.zzb
            r0 = r0 | 2
            r1.zzb = r0
            r1.zze = r2
            return
    }

    public final /* synthetic */ void r(int r1) {
            r0 = this;
            int r1 = r1 + (-1)
            r0.zzd = r1
            int r1 = r0.zzb
            r1 = r1 | 1
            r0.zzb = r1
            return
    }
}
