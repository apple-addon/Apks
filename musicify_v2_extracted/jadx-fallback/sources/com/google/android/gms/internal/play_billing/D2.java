package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D2 extends com.google.android.gms.internal.play_billing.AbstractC4802p1 implements com.google.android.gms.internal.play_billing.M1 {
    private static final com.google.android.gms.internal.play_billing.D2 zzb = null;

    static {
            com.google.android.gms.internal.play_billing.D2 r0 = new com.google.android.gms.internal.play_billing.D2
            r0.<init>()
            com.google.android.gms.internal.play_billing.D2.zzb = r0
            java.lang.Class<com.google.android.gms.internal.play_billing.D2> r1 = com.google.android.gms.internal.play_billing.D2.class
            com.google.android.gms.internal.play_billing.AbstractC4802p1.e(r1, r0)
            return
    }

    public D2() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.google.android.gms.internal.play_billing.D2 t() {
            com.google.android.gms.internal.play_billing.D2 r0 = com.google.android.gms.internal.play_billing.D2.zzb
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final java.lang.Object i(int r3) {
            r2 = this;
            int r3 = r3 + (-1)
            if (r3 == 0) goto L2d
            r2 = 2
            r0 = 0
            if (r3 == r2) goto L23
            r2 = 3
            if (r3 == r2) goto L1d
            r2 = 4
            if (r3 == r2) goto L15
            r2 = 5
            if (r3 != r2) goto L14
            com.google.android.gms.internal.play_billing.D2 r2 = com.google.android.gms.internal.play_billing.D2.zzb
            return r2
        L14:
            throw r0
        L15:
            com.google.android.gms.internal.play_billing.C2 r2 = new com.google.android.gms.internal.play_billing.C2
            com.google.android.gms.internal.play_billing.D2 r3 = com.google.android.gms.internal.play_billing.D2.zzb
            r2.<init>(r3)
            return r2
        L1d:
            com.google.android.gms.internal.play_billing.D2 r2 = new com.google.android.gms.internal.play_billing.D2
            r2.<init>()
            return r2
        L23:
            com.google.android.gms.internal.play_billing.D2 r2 = com.google.android.gms.internal.play_billing.D2.zzb
            com.google.android.gms.internal.play_billing.S1 r3 = new com.google.android.gms.internal.play_billing.S1
            java.lang.String r1 = "\u0004\u0000"
            r3.<init>(r2, r1, r0)
            return r3
        L2d:
            r2 = 1
            java.lang.Byte r2 = java.lang.Byte.valueOf(r2)
            return r2
    }
}
