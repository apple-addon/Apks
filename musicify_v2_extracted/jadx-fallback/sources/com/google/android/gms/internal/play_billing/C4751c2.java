package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.c2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4751c2 extends com.google.android.gms.internal.play_billing.AbstractC4802p1 implements com.google.android.gms.internal.play_billing.M1 {
    private static final com.google.android.gms.internal.play_billing.C4751c2 zzb = null;
    private com.google.android.gms.internal.play_billing.I1 zzd;

    static {
            com.google.android.gms.internal.play_billing.c2 r0 = new com.google.android.gms.internal.play_billing.c2
            r0.<init>()
            com.google.android.gms.internal.play_billing.C4751c2.zzb = r0
            java.lang.Class<com.google.android.gms.internal.play_billing.c2> r1 = com.google.android.gms.internal.play_billing.C4751c2.class
            com.google.android.gms.internal.play_billing.AbstractC4802p1.e(r1, r0)
            return
    }

    public C4751c2() {
            r1 = this;
            r1.<init>()
            com.google.android.gms.internal.play_billing.I1 r0 = com.google.android.gms.internal.play_billing.I1.f53963b
            r1.zzd = r0
            return
    }

    public static com.google.android.gms.internal.play_billing.C4743a2 t() {
            com.google.android.gms.internal.play_billing.c2 r0 = com.google.android.gms.internal.play_billing.C4751c2.zzb
            com.google.android.gms.internal.play_billing.l1 r0 = r0.j()
            com.google.android.gms.internal.play_billing.a2 r0 = (com.google.android.gms.internal.play_billing.C4743a2) r0
            return r0
    }

    public static com.google.android.gms.internal.play_billing.I1 u(com.google.android.gms.internal.play_billing.C4751c2 r2) {
            com.google.android.gms.internal.play_billing.I1 r0 = r2.zzd
            boolean r1 = r0.f53964a
            if (r1 != 0) goto Lc
            com.google.android.gms.internal.play_billing.I1 r0 = r0.a()
            r2.zzd = r0
        Lc:
            com.google.android.gms.internal.play_billing.I1 r2 = r2.zzd
            return r2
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
            com.google.android.gms.internal.play_billing.c2 r2 = com.google.android.gms.internal.play_billing.C4751c2.zzb
            return r2
        L13:
            r2 = 0
            throw r2
        L15:
            com.google.android.gms.internal.play_billing.a2 r2 = new com.google.android.gms.internal.play_billing.a2
            com.google.android.gms.internal.play_billing.c2 r3 = com.google.android.gms.internal.play_billing.C4751c2.zzb
            r2.<init>(r3)
            return r2
        L1d:
            com.google.android.gms.internal.play_billing.c2 r2 = new com.google.android.gms.internal.play_billing.c2
            r2.<init>()
            return r2
        L23:
            java.lang.String r2 = "zzd"
            com.google.android.gms.internal.play_billing.H1 r3 = com.google.android.gms.internal.play_billing.C4747b2.f54079a
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            com.google.android.gms.internal.play_billing.c2 r3 = com.google.android.gms.internal.play_billing.C4751c2.zzb
            com.google.android.gms.internal.play_billing.S1 r0 = new com.google.android.gms.internal.play_billing.S1
            java.lang.String r1 = "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012"
            r0.<init>(r3, r1, r2)
            return r0
        L35:
            r2 = 1
            java.lang.Byte r2 = java.lang.Byte.valueOf(r2)
            return r2
    }
}
