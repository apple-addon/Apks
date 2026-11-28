package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f3 extends com.google.android.gms.internal.play_billing.AbstractC4802p1 implements com.google.android.gms.internal.play_billing.M1 {
    private static final com.google.android.gms.internal.play_billing.f3 zzb = null;
    private int zzd;
    private com.google.android.gms.internal.play_billing.B2 zze;
    private long zzf;

    static {
            com.google.android.gms.internal.play_billing.f3 r0 = new com.google.android.gms.internal.play_billing.f3
            r0.<init>()
            com.google.android.gms.internal.play_billing.f3.zzb = r0
            java.lang.Class<com.google.android.gms.internal.play_billing.f3> r1 = com.google.android.gms.internal.play_billing.f3.class
            com.google.android.gms.internal.play_billing.AbstractC4802p1.e(r1, r0)
            return
    }

    public f3() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.google.android.gms.internal.play_billing.e3 t() {
            com.google.android.gms.internal.play_billing.f3 r0 = com.google.android.gms.internal.play_billing.f3.zzb
            com.google.android.gms.internal.play_billing.l1 r0 = r0.j()
            com.google.android.gms.internal.play_billing.e3 r0 = (com.google.android.gms.internal.play_billing.e3) r0
            return r0
    }

    public static /* synthetic */ void u(com.google.android.gms.internal.play_billing.f3 r0, com.google.android.gms.internal.play_billing.B2 r1) {
            r0.zze = r1
            int r1 = r0.zzd
            r1 = r1 | 1
            r0.zzd = r1
            return
    }

    public static /* synthetic */ void v(com.google.android.gms.internal.play_billing.f3 r1, long r2) {
            int r0 = r1.zzd
            r0 = r0 | 2
            r1.zzd = r0
            r1.zzf = r2
            return
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final java.lang.Object i(int r3) {
            r2 = this;
            int r3 = r3 + (-1)
            if (r3 == 0) goto L37
            r2 = 2
            if (r3 == r2) goto L23
            r2 = 3
            if (r3 == r2) goto L1d
            r2 = 4
            if (r3 == r2) goto L15
            r2 = 5
            if (r3 != r2) goto L13
            com.google.android.gms.internal.play_billing.f3 r2 = com.google.android.gms.internal.play_billing.f3.zzb
            return r2
        L13:
            r2 = 0
            throw r2
        L15:
            com.google.android.gms.internal.play_billing.e3 r2 = new com.google.android.gms.internal.play_billing.e3
            com.google.android.gms.internal.play_billing.f3 r3 = com.google.android.gms.internal.play_billing.f3.zzb
            r2.<init>(r3)
            return r2
        L1d:
            com.google.android.gms.internal.play_billing.f3 r2 = new com.google.android.gms.internal.play_billing.f3
            r2.<init>()
            return r2
        L23:
            java.lang.String r2 = "zzf"
            java.lang.String r3 = "zzd"
            java.lang.String r0 = "zze"
            java.lang.Object[] r2 = new java.lang.Object[]{r3, r0, r2}
            com.google.android.gms.internal.play_billing.f3 r3 = com.google.android.gms.internal.play_billing.f3.zzb
            com.google.android.gms.internal.play_billing.S1 r0 = new com.google.android.gms.internal.play_billing.S1
            java.lang.String r1 = "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001"
            r0.<init>(r3, r1, r2)
            return r0
        L37:
            r2 = 1
            java.lang.Byte r2 = java.lang.Byte.valueOf(r2)
            return r2
    }
}
