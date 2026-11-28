package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class R0 extends com.google.android.gms.internal.play_billing.S0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f54020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f54021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f54022e;

    public R0(byte[] r3, int r4, int r5) {
            r2 = this;
            r2.<init>()
            int r0 = r4 + r5
            int r1 = r3.length
            com.google.android.gms.internal.play_billing.U0.s(r4, r0, r1)
            r2.f54020c = r3
            r2.f54021d = r4
            r2.f54022e = r5
            return
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final byte d(int r2) {
            r1 = this;
            byte[] r0 = r1.f54020c
            int r1 = r1.f54021d
            int r1 = r1 + r2
            r1 = r0[r1]
            return r1
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final int e(int r2, int r3) {
            r1 = this;
            byte[] r0 = r1.f54020c
            int r1 = r1.f54021d
            int r1 = com.google.android.gms.internal.play_billing.C4825v1.a(r2, r1, r3, r0)
            return r1
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final int f() {
            r0 = this;
            int r0 = r0.f54022e
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final com.google.android.gms.internal.play_billing.S0 g(int r2, int r3) {
            r1 = this;
            int r0 = r1.f54022e
            int r3 = com.google.android.gms.internal.play_billing.U0.s(r2, r3, r0)
            if (r3 != 0) goto Lb
            com.google.android.gms.internal.play_billing.T0 r1 = com.google.android.gms.internal.play_billing.U0.f54039b
            return r1
        Lb:
            int r0 = r1.f54021d
            int r0 = r0 + r2
            com.google.android.gms.internal.play_billing.R0 r2 = new com.google.android.gms.internal.play_billing.R0
            byte[] r1 = r1.f54020c
            r2.<init>(r1, r0, r3)
            return r2
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final void n(int r3, byte[] r4) {
            r2 = this;
            r0 = 0
            byte[] r1 = r2.f54020c
            int r2 = r2.f54021d
            java.lang.System.arraycopy(r1, r2, r4, r0, r3)
            return
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final void q(com.google.android.gms.internal.play_billing.W0 r3) throws java.io.IOException {
            r2 = this;
            int r0 = r2.f54022e
            byte[] r1 = r2.f54020c
            int r2 = r2.f54021d
            r3.d(r1, r2, r0)
            return
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final boolean r(com.google.android.gms.internal.play_billing.U0 r6) {
            r5 = this;
            boolean r0 = r6 instanceof com.google.android.gms.internal.play_billing.T0
            if (r0 != 0) goto Le
            boolean r1 = r6 instanceof com.google.android.gms.internal.play_billing.R0
            if (r1 == 0) goto L9
            goto Le
        L9:
            boolean r5 = r6.r(r5)
            return r5
        Le:
            int r1 = r6.f()
            int r2 = r5.f54022e
            if (r2 > r1) goto L5b
            int r1 = r6.f()
            if (r2 > r1) goto L49
            r1 = 0
            byte[] r3 = r5.f54020c
            int r4 = r5.f54021d
            if (r0 == 0) goto L2c
            com.google.android.gms.internal.play_billing.T0 r6 = (com.google.android.gms.internal.play_billing.T0) r6
            byte[] r5 = r6.f54035c
            boolean r5 = com.google.android.gms.internal.play_billing.U0.y(r4, r3, r1, r5, r2)
            return r5
        L2c:
            boolean r0 = r6 instanceof com.google.android.gms.internal.play_billing.R0
            if (r0 == 0) goto L3b
            com.google.android.gms.internal.play_billing.R0 r6 = (com.google.android.gms.internal.play_billing.R0) r6
            byte[] r5 = r6.f54020c
            int r6 = r6.f54021d
            boolean r5 = com.google.android.gms.internal.play_billing.U0.y(r4, r3, r6, r5, r2)
            return r5
        L3b:
            com.google.android.gms.internal.play_billing.S0 r6 = r6.g(r1, r2)
            int r2 = r2 + r4
            com.google.android.gms.internal.play_billing.S0 r5 = r5.g(r4, r2)
            boolean r5 = r6.equals(r5)
            return r5
        L49:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            int r6 = r6.f()
            java.lang.String r0 = "Ran off end of other: 0, "
            java.lang.String r1 = ", "
            java.lang.String r6 = J3.r.d(r2, r6, r0, r1)
            r5.<init>(r6)
            throw r5
        L5b:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "Length too large: "
            r6.<init>(r0)
            r6.append(r2)
            r6.append(r2)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
    }
}
