package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4828w0 extends com.google.android.gms.internal.play_billing.AbstractC4802p1 implements com.google.android.gms.internal.play_billing.M1 {
    private static final com.google.android.gms.internal.play_billing.C4828w0 zzb = null;
    private int zzd;
    private java.lang.String zze;

    static {
            com.google.android.gms.internal.play_billing.w0 r0 = new com.google.android.gms.internal.play_billing.w0
            r0.<init>()
            com.google.android.gms.internal.play_billing.C4828w0.zzb = r0
            java.lang.Class<com.google.android.gms.internal.play_billing.w0> r1 = com.google.android.gms.internal.play_billing.C4828w0.class
            com.google.android.gms.internal.play_billing.AbstractC4802p1.e(r1, r0)
            return
    }

    public C4828w0() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = ""
            r1.zze = r0
            return
    }

    public static com.google.android.gms.internal.play_billing.C4828w0 t(byte[] r1) throws com.google.android.gms.internal.play_billing.B1 {
            com.google.android.gms.internal.play_billing.w0 r0 = com.google.android.gms.internal.play_billing.C4828w0.zzb
            com.google.android.gms.internal.play_billing.p1 r1 = com.google.android.gms.internal.play_billing.AbstractC4802p1.q(r0, r1)
            com.google.android.gms.internal.play_billing.w0 r1 = (com.google.android.gms.internal.play_billing.C4828w0) r1
            return r1
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final java.lang.Object i(int r3) {
            r2 = this;
            int r3 = r3 + (-1)
            if (r3 == 0) goto L35
            r2 = 2
            if (r3 == r2) goto L23
            r2 = 3
            if (r3 == r2) goto L1d
            r2 = 4
            if (r3 == r2) goto L15
            r2 = 5
            if (r3 != r2) goto L13
            com.google.android.gms.internal.play_billing.w0 r2 = com.google.android.gms.internal.play_billing.C4828w0.zzb
            return r2
        L13:
            r2 = 0
            throw r2
        L15:
            com.google.android.gms.internal.play_billing.v0 r2 = new com.google.android.gms.internal.play_billing.v0
            com.google.android.gms.internal.play_billing.w0 r3 = com.google.android.gms.internal.play_billing.C4828w0.zzb
            r2.<init>(r3)
            return r2
        L1d:
            com.google.android.gms.internal.play_billing.w0 r2 = new com.google.android.gms.internal.play_billing.w0
            r2.<init>()
            return r2
        L23:
            java.lang.String r2 = "zzd"
            java.lang.String r3 = "zze"
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            com.google.android.gms.internal.play_billing.w0 r3 = com.google.android.gms.internal.play_billing.C4828w0.zzb
            com.google.android.gms.internal.play_billing.S1 r0 = new com.google.android.gms.internal.play_billing.S1
            java.lang.String r1 = "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000"
            r0.<init>(r3, r1, r2)
            return r0
        L35:
            r2 = 1
            java.lang.Byte r2 = java.lang.Byte.valueOf(r2)
            return r2
    }

    public final java.lang.String u() {
            r0 = this;
            java.lang.String r0 = r0.zze
            return r0
    }
}
