package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3.L f1641c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1643b;

    static {
            C3.L r0 = new C3.L
            r1 = -1
            r0.<init>(r1, r1)
            C3.L.f1641c = r0
            C3.L r0 = new C3.L
            r1 = 0
            r0.<init>(r1, r1)
            r0 = 36
            java.lang.Integer.toString(r1, r0)
            r1 = 1
            java.lang.Integer.toString(r1, r0)
            return
    }

    public L(int r2, int r3) {
            r1 = this;
            r1.<init>()
            r0 = -1
            if (r2 == r0) goto L8
            if (r2 < 0) goto Ld
        L8:
            if (r3 == r0) goto Lf
            if (r3 < 0) goto Ld
            goto Lf
        Ld:
            r0 = 0
            goto L10
        Lf:
            r0 = 1
        L10:
            F3.m.n(r0)
            r1.f1642a = r2
            r1.f1643b = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            r1 = 1
            if (r4 != r5) goto L8
            return r1
        L8:
            boolean r2 = r5 instanceof C3.L
            if (r2 == 0) goto L1b
            C3.L r5 = (C3.L) r5
            int r2 = r4.f1642a
            int r3 = r5.f1642a
            if (r2 != r3) goto L1b
            int r4 = r4.f1643b
            int r5 = r5.f1643b
            if (r4 != r5) goto L1b
            return r1
        L1b:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f1642a
            int r1 = r0 << 16
            int r0 = r0 >>> 16
            r0 = r0 | r1
            int r2 = r2.f1643b
            r2 = r2 ^ r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r2.f1642a
            r0.append(r1)
            java.lang.String r1 = "x"
            r0.append(r1)
            int r2 = r2.f1643b
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
