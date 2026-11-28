package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T0 extends com.google.android.gms.internal.play_billing.S0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f54035c;

    public T0(byte[] r1) {
            r0 = this;
            r0.<init>()
            r0.f54035c = r1
            return
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final byte d(int r1) {
            r0 = this;
            byte[] r0 = r0.f54035c
            r0 = r0[r1]
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final int e(int r2, int r3) {
            r1 = this;
            byte[] r1 = r1.f54035c
            r0 = 0
            int r1 = com.google.android.gms.internal.play_billing.C4825v1.a(r2, r0, r3, r1)
            return r1
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final int f() {
            r0 = this;
            byte[] r0 = r0.f54035c
            int r0 = r0.length
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final com.google.android.gms.internal.play_billing.S0 g(int r2, int r3) {
            r1 = this;
            byte[] r1 = r1.f54035c
            int r2 = r1.length
            r0 = 0
            int r2 = com.google.android.gms.internal.play_billing.U0.s(r0, r3, r2)
            if (r2 != 0) goto Ld
            com.google.android.gms.internal.play_billing.T0 r1 = com.google.android.gms.internal.play_billing.U0.f54039b
            return r1
        Ld:
            com.google.android.gms.internal.play_billing.R0 r3 = new com.google.android.gms.internal.play_billing.R0
            r3.<init>(r1, r0, r2)
            return r3
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final void n(int r2, byte[] r3) {
            r1 = this;
            byte[] r1 = r1.f54035c
            r0 = 0
            java.lang.System.arraycopy(r1, r0, r3, r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final void q(com.google.android.gms.internal.play_billing.W0 r3) throws java.io.IOException {
            r2 = this;
            byte[] r2 = r2.f54035c
            int r0 = r2.length
            r1 = 0
            r3.d(r2, r1, r0)
            return
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final boolean r(com.google.android.gms.internal.play_billing.U0 r7) {
            r6 = this;
            boolean r0 = r7 instanceof com.google.android.gms.internal.play_billing.T0
            byte[] r1 = r6.f54035c
            if (r0 == 0) goto Lf
            com.google.android.gms.internal.play_billing.T0 r7 = (com.google.android.gms.internal.play_billing.T0) r7
            byte[] r6 = r7.f54035c
            boolean r6 = java.util.Arrays.equals(r1, r6)
            return r6
        Lf:
            boolean r2 = r7 instanceof com.google.android.gms.internal.play_billing.R0
            if (r2 == 0) goto L71
            r3 = r7
            com.google.android.gms.internal.play_billing.R0 r3 = (com.google.android.gms.internal.play_billing.R0) r3
            int r4 = r3.f54022e
            int r5 = r1.length
            if (r5 > r4) goto L5a
            if (r5 > r4) goto L43
            r3 = 0
            if (r0 == 0) goto L29
            com.google.android.gms.internal.play_billing.T0 r7 = (com.google.android.gms.internal.play_billing.T0) r7
            byte[] r6 = r7.f54035c
            boolean r6 = com.google.android.gms.internal.play_billing.U0.y(r3, r1, r3, r6, r5)
            return r6
        L29:
            if (r2 == 0) goto L36
            com.google.android.gms.internal.play_billing.R0 r7 = (com.google.android.gms.internal.play_billing.R0) r7
            byte[] r6 = r7.f54020c
            int r7 = r7.f54021d
            boolean r6 = com.google.android.gms.internal.play_billing.U0.y(r3, r1, r7, r6, r5)
            return r6
        L36:
            com.google.android.gms.internal.play_billing.S0 r7 = r7.g(r3, r5)
            com.google.android.gms.internal.play_billing.S0 r6 = r6.g(r3, r5)
            boolean r6 = r7.equals(r6)
            return r6
        L43:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Ran off end of other: 0, "
            java.lang.String r0 = ", "
            java.lang.StringBuilder r7 = J3.C1334e.c(r5, r7, r0)
            int r0 = r3.f54022e
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L5a:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Length too large: "
            r7.<init>(r0)
            r7.append(r5)
            r7.append(r5)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L71:
            boolean r6 = r7.r(r6)
            return r6
    }
}
