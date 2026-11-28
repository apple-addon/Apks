package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.v3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4523v3 extends com.google.android.gms.internal.cast.K6 implements com.google.android.gms.internal.cast.j7 {
    private static final com.google.android.gms.internal.cast.C4523v3 zzh = null;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
            com.google.android.gms.internal.cast.v3 r0 = new com.google.android.gms.internal.cast.v3
            r0.<init>()
            com.google.android.gms.internal.cast.C4523v3.zzh = r0
            java.lang.Class<com.google.android.gms.internal.cast.v3> r1 = com.google.android.gms.internal.cast.C4523v3.class
            com.google.android.gms.internal.cast.K6.j(r1, r0)
            return
    }

    public C4523v3() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.google.android.gms.internal.cast.C4515u3 p() {
            com.google.android.gms.internal.cast.v3 r0 = com.google.android.gms.internal.cast.C4523v3.zzh
            com.google.android.gms.internal.cast.H6 r0 = r0.f()
            com.google.android.gms.internal.cast.u3 r0 = (com.google.android.gms.internal.cast.C4515u3) r0
            return r0
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final java.lang.Object l(int r7, com.google.android.gms.internal.cast.K6 r8) {
            r6 = this;
            int r7 = r7 + (-1)
            if (r7 == 0) goto L3d
            r6 = 2
            if (r7 == r6) goto L23
            r6 = 3
            if (r7 == r6) goto L1d
            r6 = 4
            if (r7 == r6) goto L15
            r6 = 5
            if (r7 != r6) goto L13
            com.google.android.gms.internal.cast.v3 r6 = com.google.android.gms.internal.cast.C4523v3.zzh
            return r6
        L13:
            r6 = 0
            throw r6
        L15:
            com.google.android.gms.internal.cast.u3 r6 = new com.google.android.gms.internal.cast.u3
            com.google.android.gms.internal.cast.v3 r7 = com.google.android.gms.internal.cast.C4523v3.zzh
            r6.<init>(r7)
            return r6
        L1d:
            com.google.android.gms.internal.cast.v3 r6 = new com.google.android.gms.internal.cast.v3
            r6.<init>()
            return r6
        L23:
            com.google.android.gms.internal.cast.C2 r2 = com.google.android.gms.internal.cast.C2.f52876a
            java.lang.String r1 = "zzd"
            java.lang.String r3 = "zze"
            java.lang.String r0 = "zzb"
            java.lang.String r4 = "zzf"
            java.lang.String r5 = "zzg"
            java.lang.Object[] r6 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5}
            com.google.android.gms.internal.cast.v3 r7 = com.google.android.gms.internal.cast.C4523v3.zzh
            com.google.android.gms.internal.cast.q7 r8 = new com.google.android.gms.internal.cast.q7
            java.lang.String r0 = "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003"
            r8.<init>(r7, r0, r6)
            return r8
        L3d:
            r6 = 1
            java.lang.Byte r6 = java.lang.Byte.valueOf(r6)
            return r6
    }

    public final /* synthetic */ void q(int r2) {
            r1 = this;
            int r0 = r1.zzb
            r0 = r0 | 2
            r1.zzb = r0
            r1.zze = r2
            return
    }

    public final /* synthetic */ void r(int r2) {
            r1 = this;
            int r0 = r1.zzb
            r0 = r0 | 4
            r1.zzb = r0
            r1.zzf = r2
            return
    }

    public final /* synthetic */ void s(int r2) {
            r1 = this;
            int r0 = r1.zzb
            r0 = r0 | 8
            r1.zzb = r0
            r1.zzg = r2
            return
    }

    public final /* synthetic */ void t(int r1) {
            r0 = this;
            int r1 = r1 + (-1)
            r0.zzd = r1
            int r1 = r0.zzb
            r1 = r1 | 1
            r0.zzb = r1
            return
    }
}
