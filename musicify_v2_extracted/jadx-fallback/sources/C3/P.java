package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P extends java.lang.IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1686b;

    public P(int r3, int r4) {
            r2 = this;
            java.lang.String r0 = " ms"
            if (r3 == 0) goto L32
            r1 = 1
            if (r3 == r1) goto L2b
            r1 = 2
            if (r3 == r1) goto L24
            r1 = 3
            if (r3 == r1) goto L1d
            r1 = 4
            if (r3 != r1) goto L17
            java.lang.String r1 = "Player stuck suppressed for "
            java.lang.String r0 = J3.C1358q.d(r4, r1, r0)
            goto L38
        L17:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            r2.<init>()
            throw r2
        L1d:
            java.lang.String r1 = "Player stuck playing without ending for "
            java.lang.String r0 = J3.C1358q.d(r4, r1, r0)
            goto L38
        L24:
            java.lang.String r1 = "Player stuck playing with no progress for "
            java.lang.String r0 = J3.C1358q.d(r4, r1, r0)
            goto L38
        L2b:
            java.lang.String r1 = "Player stuck buffering with no progress for "
            java.lang.String r0 = J3.C1358q.d(r4, r1, r0)
            goto L38
        L32:
            java.lang.String r1 = "Player stuck buffering and not loading for "
            java.lang.String r0 = J3.C1358q.d(r4, r1, r0)
        L38:
            r2.<init>(r0)
            r2.f1685a = r3
            r2.f1686b = r4
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L1c
        L3:
            if (r3 == 0) goto L1e
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<C3.P> r1 = C3.P.class
            if (r1 == r0) goto Le
            goto L1e
        Le:
            C3.P r3 = (C3.P) r3
            int r0 = r2.f1685a
            int r1 = r3.f1685a
            if (r0 != r1) goto L1e
            int r2 = r2.f1686b
            int r3 = r3.f1686b
            if (r2 != r3) goto L1e
        L1c:
            r2 = 1
            return r2
        L1e:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r2 = this;
            r0 = 527(0x20f, float:7.38E-43)
            int r1 = r2.f1685a
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r2 = r2.f1686b
            int r0 = r0 + r2
            return r0
    }
}
