package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.q3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4484q3 extends com.google.android.gms.internal.cast.K6 implements com.google.android.gms.internal.cast.j7 {
    private static final com.google.android.gms.internal.cast.C4484q3 zzi = null;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private long zzh;

    static {
            com.google.android.gms.internal.cast.q3 r0 = new com.google.android.gms.internal.cast.q3
            r0.<init>()
            com.google.android.gms.internal.cast.C4484q3.zzi = r0
            java.lang.Class<com.google.android.gms.internal.cast.q3> r1 = com.google.android.gms.internal.cast.C4484q3.class
            com.google.android.gms.internal.cast.K6.j(r1, r0)
            return
    }

    public C4484q3() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.google.android.gms.internal.cast.C4476p3 p() {
            com.google.android.gms.internal.cast.q3 r0 = com.google.android.gms.internal.cast.C4484q3.zzi
            com.google.android.gms.internal.cast.H6 r0 = r0.f()
            com.google.android.gms.internal.cast.p3 r0 = (com.google.android.gms.internal.cast.C4476p3) r0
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
            com.google.android.gms.internal.cast.q3 r7 = com.google.android.gms.internal.cast.C4484q3.zzi
            return r7
        L13:
            r7 = 0
            throw r7
        L15:
            com.google.android.gms.internal.cast.p3 r7 = new com.google.android.gms.internal.cast.p3
            com.google.android.gms.internal.cast.q3 r8 = com.google.android.gms.internal.cast.C4484q3.zzi
            r7.<init>(r8)
            return r7
        L1d:
            com.google.android.gms.internal.cast.q3 r7 = new com.google.android.gms.internal.cast.q3
            r7.<init>()
            return r7
        L23:
            com.google.android.gms.internal.cast.B2 r2 = com.google.android.gms.internal.cast.B2.f52870a
            java.lang.String r3 = "zze"
            java.lang.String r4 = "zzf"
            java.lang.String r0 = "zzb"
            java.lang.String r1 = "zzd"
            java.lang.String r5 = "zzg"
            java.lang.String r6 = "zzh"
            java.lang.Object[] r7 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6}
            com.google.android.gms.internal.cast.q3 r8 = com.google.android.gms.internal.cast.C4484q3.zzi
            com.google.android.gms.internal.cast.q7 r9 = new com.google.android.gms.internal.cast.q7
            java.lang.String r0 = "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003\u0006ဂ\u0004"
            r9.<init>(r8, r0, r7)
            return r9
        L3f:
            r7 = 1
            java.lang.Byte r7 = java.lang.Byte.valueOf(r7)
            return r7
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

    public final /* synthetic */ void s(boolean r2) {
            r1 = this;
            int r0 = r1.zzb
            r0 = r0 | 8
            r1.zzb = r0
            r1.zzg = r2
            return
    }

    public final /* synthetic */ void t(long r2) {
            r1 = this;
            int r0 = r1.zzb
            r0 = r0 | 16
            r1.zzb = r0
            r1.zzh = r2
            return
    }

    public final /* synthetic */ void u(int r1) {
            r0 = this;
            int r1 = r1 + (-1)
            r0.zzd = r1
            int r1 = r0.zzb
            r1 = r1 | 1
            r0.zzb = r1
            return
    }
}
