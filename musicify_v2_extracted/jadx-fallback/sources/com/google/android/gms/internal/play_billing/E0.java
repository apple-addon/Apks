package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E0 extends com.google.android.gms.internal.play_billing.AbstractC4802p1 implements com.google.android.gms.internal.play_billing.M1 {
    private static final com.google.android.gms.internal.play_billing.E0 zzb = null;
    private int zzd;
    private int zze;
    private int zzf;
    private java.lang.String zzg;
    private java.lang.String zzh;
    private java.lang.String zzi;
    private java.lang.String zzj;

    static {
            com.google.android.gms.internal.play_billing.E0 r0 = new com.google.android.gms.internal.play_billing.E0
            r0.<init>()
            com.google.android.gms.internal.play_billing.E0.zzb = r0
            java.lang.Class<com.google.android.gms.internal.play_billing.E0> r1 = com.google.android.gms.internal.play_billing.E0.class
            com.google.android.gms.internal.play_billing.AbstractC4802p1.e(r1, r0)
            return
    }

    public E0() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = ""
            r1.zzg = r0
            r1.zzh = r0
            r1.zzi = r0
            r1.zzj = r0
            return
    }

    public static com.google.android.gms.internal.play_billing.D0 t() {
            com.google.android.gms.internal.play_billing.E0 r0 = com.google.android.gms.internal.play_billing.E0.zzb
            com.google.android.gms.internal.play_billing.l1 r0 = r0.j()
            com.google.android.gms.internal.play_billing.D0 r0 = (com.google.android.gms.internal.play_billing.D0) r0
            return r0
    }

    public static /* synthetic */ void u(com.google.android.gms.internal.play_billing.E0 r1, java.lang.String r2) {
            int r0 = r1.zzd
            r0 = r0 | 4
            r1.zzd = r0
            r1.zzg = r2
            return
    }

    public static /* synthetic */ void v(com.google.android.gms.internal.play_billing.E0 r1, java.lang.String r2) {
            r2.getClass()
            int r0 = r1.zzd
            r0 = r0 | 16
            r1.zzd = r0
            r1.zzi = r2
            return
    }

    public static /* synthetic */ void w(com.google.android.gms.internal.play_billing.E0 r1, java.lang.String r2) {
            r2.getClass()
            int r0 = r1.zzd
            r0 = r0 | 32
            r1.zzd = r0
            r1.zzj = r2
            return
    }

    public static /* synthetic */ void x(com.google.android.gms.internal.play_billing.E0 r1) {
            int r0 = r1.zzd
            r0 = r0 | 8
            r1.zzd = r0
            java.lang.String r0 = "9.1.0"
            r1.zzh = r0
            return
    }

    public static /* synthetic */ void y(com.google.android.gms.internal.play_billing.E0 r1) {
            int r0 = r1.zzd
            r0 = r0 | 1
            r1.zzd = r0
            r0 = 24
            r1.zze = r0
            return
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final java.lang.Object i(int r8) {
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
            com.google.android.gms.internal.play_billing.E0 r7 = com.google.android.gms.internal.play_billing.E0.zzb
            return r7
        L13:
            r7 = 0
            throw r7
        L15:
            com.google.android.gms.internal.play_billing.D0 r7 = new com.google.android.gms.internal.play_billing.D0
            com.google.android.gms.internal.play_billing.E0 r8 = com.google.android.gms.internal.play_billing.E0.zzb
            r7.<init>(r8)
            return r7
        L1d:
            com.google.android.gms.internal.play_billing.E0 r7 = new com.google.android.gms.internal.play_billing.E0
            r7.<init>()
            return r7
        L23:
            java.lang.String r3 = "zzg"
            java.lang.String r4 = "zzh"
            java.lang.String r0 = "zzd"
            java.lang.String r1 = "zze"
            java.lang.String r2 = "zzf"
            java.lang.String r5 = "zzi"
            java.lang.String r6 = "zzj"
            java.lang.Object[] r7 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6}
            com.google.android.gms.internal.play_billing.E0 r8 = com.google.android.gms.internal.play_billing.E0.zzb
            com.google.android.gms.internal.play_billing.S1 r0 = new com.google.android.gms.internal.play_billing.S1
            java.lang.String r1 = "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005"
            r0.<init>(r8, r1, r7)
            return r0
        L3f:
            r7 = 1
            java.lang.Byte r7 = java.lang.Byte.valueOf(r7)
            return r7
    }
}
