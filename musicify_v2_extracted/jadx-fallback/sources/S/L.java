package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L implements S.t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18610a;

    public L(int r1) {
            r0 = this;
            r0.<init>()
            r0.f18610a = r1
            return
    }

    @Override // S.t1
    public final int a(O1.c r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // S.t1
    public final int b(O1.c r1, O1.n r2) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // S.t1
    public final int c(O1.c r1, O1.n r2) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // S.t1
    public final int d(O1.c r1) {
            r0 = this;
            int r0 = r0.f18610a
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            r0 = 1
            if (r2 != r3) goto L4
            return r0
        L4:
            boolean r1 = r3 instanceof S.L
            if (r1 != 0) goto L9
            goto L15
        L9:
            S.L r3 = (S.L) r3
            r3.getClass()
            int r2 = r2.f18610a
            int r3 = r3.f18610a
            if (r2 != r3) goto L15
            return r0
        L15:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f18610a
            int r0 = r0 * 961
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Insets(left=0, top="
            r0.<init>(r1)
            int r2 = r2.f18610a
            java.lang.String r1 = ", right=0, bottom=0)"
            java.lang.String r2 = G8.m.b(r2, r1, r0)
            return r2
    }
}
