package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z2 extends com.google.android.gms.internal.play_billing.AbstractC4802p1 implements com.google.android.gms.internal.play_billing.M1 {
    private static final com.google.android.gms.internal.play_billing.Z2 zzb = null;
    private int zzd;
    private com.google.android.gms.internal.play_billing.InterfaceC4821u1 zze;
    private int zzf;
    private java.lang.String zzg;

    static {
            com.google.android.gms.internal.play_billing.Z2 r0 = new com.google.android.gms.internal.play_billing.Z2
            r0.<init>()
            com.google.android.gms.internal.play_billing.Z2.zzb = r0
            java.lang.Class<com.google.android.gms.internal.play_billing.Z2> r1 = com.google.android.gms.internal.play_billing.Z2.class
            com.google.android.gms.internal.play_billing.AbstractC4802p1.e(r1, r0)
            return
    }

    public Z2() {
            r1 = this;
            r1.<init>()
            com.google.android.gms.internal.play_billing.R1 r0 = com.google.android.gms.internal.play_billing.R1.f54024e
            r1.zze = r0
            java.lang.String r0 = ""
            r1.zzg = r0
            return
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final java.lang.Object i(int r3) {
            r2 = this;
            int r3 = r3 + (-1)
            if (r3 == 0) goto L39
            r2 = 2
            if (r3 == r2) goto L23
            r2 = 3
            if (r3 == r2) goto L1d
            r2 = 4
            if (r3 == r2) goto L15
            r2 = 5
            if (r3 != r2) goto L13
            com.google.android.gms.internal.play_billing.Z2 r2 = com.google.android.gms.internal.play_billing.Z2.zzb
            return r2
        L13:
            r2 = 0
            throw r2
        L15:
            com.google.android.gms.internal.play_billing.Y2 r2 = new com.google.android.gms.internal.play_billing.Y2
            com.google.android.gms.internal.play_billing.Z2 r3 = com.google.android.gms.internal.play_billing.Z2.zzb
            r2.<init>(r3)
            return r2
        L1d:
            com.google.android.gms.internal.play_billing.Z2 r2 = new com.google.android.gms.internal.play_billing.Z2
            r2.<init>()
            return r2
        L23:
            java.lang.String r2 = "zzd"
            java.lang.String r3 = "zze"
            java.lang.String r0 = "zzf"
            java.lang.String r1 = "zzg"
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r0, r1}
            com.google.android.gms.internal.play_billing.Z2 r3 = com.google.android.gms.internal.play_billing.Z2.zzb
            com.google.android.gms.internal.play_billing.S1 r0 = new com.google.android.gms.internal.play_billing.S1
            java.lang.String r1 = "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001a\u0002င\u0000\u0003ဈ\u0001"
            r0.<init>(r3, r1, r2)
            return r0
        L39:
            r2 = 1
            java.lang.Byte r2 = java.lang.Byte.valueOf(r2)
            return r2
    }
}
