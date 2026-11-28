package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V2 extends com.google.android.gms.internal.play_billing.AbstractC4802p1 implements com.google.android.gms.internal.play_billing.M1 {
    private static final com.google.android.gms.internal.play_billing.V2 zzb = null;
    private int zzd;
    private com.google.android.gms.internal.play_billing.InterfaceC4821u1 zze;
    private java.lang.String zzf;
    private boolean zzg;

    static {
            com.google.android.gms.internal.play_billing.V2 r0 = new com.google.android.gms.internal.play_billing.V2
            r0.<init>()
            com.google.android.gms.internal.play_billing.V2.zzb = r0
            java.lang.Class<com.google.android.gms.internal.play_billing.V2> r1 = com.google.android.gms.internal.play_billing.V2.class
            com.google.android.gms.internal.play_billing.AbstractC4802p1.e(r1, r0)
            return
    }

    public V2() {
            r1 = this;
            r1.<init>()
            com.google.android.gms.internal.play_billing.R1 r0 = com.google.android.gms.internal.play_billing.R1.f54024e
            r1.zze = r0
            java.lang.String r0 = ""
            r1.zzf = r0
            return
    }

    public static com.google.android.gms.internal.play_billing.V2 t() {
            com.google.android.gms.internal.play_billing.V2 r0 = com.google.android.gms.internal.play_billing.V2.zzb
            return r0
    }

    public static /* synthetic */ void u(com.google.android.gms.internal.play_billing.V2 r1, boolean r2) {
            int r0 = r1.zzd
            r0 = r0 | 2
            r1.zzd = r0
            r1.zzg = r2
            return
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final java.lang.Object i(int r4) {
            r3 = this;
            int r4 = r4 + (-1)
            if (r4 == 0) goto L3b
            r3 = 2
            if (r4 == r3) goto L23
            r3 = 3
            if (r4 == r3) goto L1d
            r3 = 4
            if (r4 == r3) goto L15
            r3 = 5
            if (r4 != r3) goto L13
            com.google.android.gms.internal.play_billing.V2 r3 = com.google.android.gms.internal.play_billing.V2.zzb
            return r3
        L13:
            r3 = 0
            throw r3
        L15:
            com.google.android.gms.internal.play_billing.R2 r3 = new com.google.android.gms.internal.play_billing.R2
            com.google.android.gms.internal.play_billing.V2 r4 = com.google.android.gms.internal.play_billing.V2.zzb
            r3.<init>(r4)
            return r3
        L1d:
            com.google.android.gms.internal.play_billing.V2 r3 = new com.google.android.gms.internal.play_billing.V2
            r3.<init>()
            return r3
        L23:
            java.lang.String r3 = "zze"
            java.lang.Class<com.google.android.gms.internal.play_billing.U2> r4 = com.google.android.gms.internal.play_billing.U2.class
            java.lang.String r0 = "zzd"
            java.lang.String r1 = "zzf"
            java.lang.String r2 = "zzg"
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r3, r4, r1, r2}
            com.google.android.gms.internal.play_billing.V2 r4 = com.google.android.gms.internal.play_billing.V2.zzb
            com.google.android.gms.internal.play_billing.S1 r0 = new com.google.android.gms.internal.play_billing.S1
            java.lang.String r1 = "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001"
            r0.<init>(r4, r1, r3)
            return r0
        L3b:
            r3 = 1
            java.lang.Byte r3 = java.lang.Byte.valueOf(r3)
            return r3
    }
}
