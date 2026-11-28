package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class U0 implements java.lang.Iterable, java.io.Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.internal.play_billing.T0 f54039b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f54040a;

    static {
            com.google.android.gms.internal.play_billing.T0 r0 = new com.google.android.gms.internal.play_billing.T0
            byte[] r1 = com.google.android.gms.internal.play_billing.C4825v1.f54174a
            r0.<init>(r1)
            com.google.android.gms.internal.play_billing.U0.f54039b = r0
            int r0 = com.google.android.gms.internal.play_billing.M0.f53976a
            return
    }

    public U0() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f54040a = r0
            return
    }

    public static int s(int r3, int r4, int r5) {
            r0 = r3 | r4
            int r1 = r4 - r3
            r0 = r0 | r1
            int r2 = r5 - r4
            r0 = r0 | r2
            if (r0 >= 0) goto L38
            if (r3 < 0) goto L2a
            if (r4 >= r3) goto L1c
            java.lang.IndexOutOfBoundsException r5 = new java.lang.IndexOutOfBoundsException
            java.lang.String r0 = "Beginning index larger than ending index: "
            java.lang.String r1 = ", "
            java.lang.String r3 = J3.r.d(r3, r4, r0, r1)
            r5.<init>(r3)
            throw r5
        L1c:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.String r0 = "End index: "
            java.lang.String r1 = " >= "
            java.lang.String r4 = J3.r.d(r4, r5, r0, r1)
            r3.<init>(r4)
            throw r3
        L2a:
            java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
            java.lang.String r5 = "Beginning index: "
            java.lang.String r0 = " < 0"
            java.lang.String r3 = J3.C1358q.d(r3, r5, r0)
            r4.<init>(r3)
            throw r4
        L38:
            return r1
    }

    public static com.google.android.gms.internal.play_billing.T0 u(byte[] r2, int r3, int r4) {
            int r0 = r3 + r4
            int r1 = r2.length     // Catch: com.google.android.gms.internal.play_billing.B1 -> L12
            s(r3, r0, r1)     // Catch: com.google.android.gms.internal.play_billing.B1 -> L12
            byte[] r0 = new byte[r4]     // Catch: com.google.android.gms.internal.play_billing.B1 -> L12
            r1 = 0
            java.lang.System.arraycopy(r2, r3, r0, r1, r4)     // Catch: com.google.android.gms.internal.play_billing.B1 -> L12
            com.google.android.gms.internal.play_billing.T0 r2 = new com.google.android.gms.internal.play_billing.T0     // Catch: com.google.android.gms.internal.play_billing.B1 -> L12
            r2.<init>(r0)     // Catch: com.google.android.gms.internal.play_billing.B1 -> L12
            return r2
        L12:
            r2 = move-exception
            java.lang.AssertionError r3 = new java.lang.AssertionError
            java.lang.String r4 = "Expected no InvalidProtocolBufferException as data UTF8 validity is not checked."
            r3.<init>(r4, r2)
            throw r3
    }

    public static /* bridge */ /* synthetic */ boolean y(int r2, byte[] r3, int r4, byte[] r5, int r6) {
            int r0 = r2 + r6
            int r1 = r3.length
            s(r2, r0, r1)
            int r6 = r6 + r4
            int r1 = r5.length
            s(r4, r6, r1)
        Lb:
            if (r2 >= r0) goto L1a
            r6 = r3[r2]
            r1 = r5[r4]
            if (r6 == r1) goto L15
            r2 = 0
            return r2
        L15:
            int r2 = r2 + 1
            int r4 = r4 + 1
            goto Lb
        L1a:
            r2 = 1
            return r2
    }

    public abstract byte d(int r1);

    public abstract int e(int r1, int r2);

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.google.android.gms.internal.play_billing.U0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.google.android.gms.internal.play_billing.U0 r5 = (com.google.android.gms.internal.play_billing.U0) r5
            int r1 = r4.f()
            int r3 = r5.f()
            if (r1 == r3) goto L17
            return r2
        L17:
            if (r1 == 0) goto L29
            int r0 = r4.f54040a
            int r1 = r5.f54040a
            if (r0 == 0) goto L24
            if (r1 == 0) goto L24
            if (r0 == r1) goto L24
            return r2
        L24:
            boolean r4 = r4.r(r5)
            return r4
        L29:
            return r0
    }

    public abstract int f();

    public abstract com.google.android.gms.internal.play_billing.S0 g(int r1, int r2);

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f54040a
            if (r0 != 0) goto L11
            int r0 = r1.f()
            int r0 = r1.e(r0, r0)
            if (r0 != 0) goto Lf
            r0 = 1
        Lf:
            r1.f54040a = r0
        L11:
            return r0
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ java.util.Iterator iterator() {
            r1 = this;
            com.google.android.gms.internal.play_billing.Q0 r0 = new com.google.android.gms.internal.play_billing.Q0
            r0.<init>(r1)
            return r0
    }

    public abstract void n(int r1, byte[] r2);

    public abstract void q(com.google.android.gms.internal.play_billing.W0 r1) throws java.io.IOException;

    public abstract boolean r(com.google.android.gms.internal.play_billing.U0 r1);

    public final java.lang.String toString() {
            r5 = this;
            java.util.Locale r0 = java.util.Locale.ROOT
            int r0 = java.lang.System.identityHashCode(r5)
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            int r1 = r5.f()
            int r2 = r5.f()
            r3 = 50
            if (r2 > r3) goto L2a
            int r2 = r5.f()
            if (r2 != 0) goto L1f
            byte[] r5 = com.google.android.gms.internal.play_billing.C4825v1.f54174a
            goto L25
        L1f:
            byte[] r3 = new byte[r2]
            r5.n(r2, r3)
            r5 = r3
        L25:
            java.lang.String r5 = Gj.p.j(r5)
            goto L4a
        L2a:
            r2 = 0
            r3 = 47
            com.google.android.gms.internal.play_billing.S0 r5 = r5.g(r2, r3)
            int r2 = r5.f()
            if (r2 != 0) goto L3a
            byte[] r5 = com.google.android.gms.internal.play_billing.C4825v1.f54174a
            goto L40
        L3a:
            byte[] r3 = new byte[r2]
            r5.n(r2, r3)
            r5 = r3
        L40:
            java.lang.String r5 = Gj.p.j(r5)
            java.lang.String r2 = "..."
            java.lang.String r5 = r5.concat(r2)
        L4a:
            java.lang.String r2 = "<ByteString@"
            java.lang.String r3 = " size="
            java.lang.String r4 = " contents=\""
            java.lang.StringBuilder r0 = J3.G.c(r2, r1, r0, r3, r4)
            java.lang.String r1 = "\">"
            java.lang.String r5 = J3.B.a(r0, r5, r1)
            return r5
    }
}
