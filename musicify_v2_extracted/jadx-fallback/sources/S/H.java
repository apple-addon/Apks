package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H implements S.t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S.t1 f18581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S.t1 f18582b;

    public H(S.t1 r1, S.t1 r2) {
            r0 = this;
            r0.<init>()
            r0.f18581a = r1
            r0.f18582b = r2
            return
    }

    @Override // S.t1
    public final int a(O1.c r2) {
            r1 = this;
            S.t1 r0 = r1.f18581a
            int r0 = r0.a(r2)
            S.t1 r1 = r1.f18582b
            int r1 = r1.a(r2)
            int r0 = r0 - r1
            if (r0 >= 0) goto L11
            r1 = 0
            return r1
        L11:
            return r0
    }

    @Override // S.t1
    public final int b(O1.c r2, O1.n r3) {
            r1 = this;
            S.t1 r0 = r1.f18581a
            int r0 = r0.b(r2, r3)
            S.t1 r1 = r1.f18582b
            int r1 = r1.b(r2, r3)
            int r0 = r0 - r1
            if (r0 >= 0) goto L11
            r1 = 0
            return r1
        L11:
            return r0
    }

    @Override // S.t1
    public final int c(O1.c r2, O1.n r3) {
            r1 = this;
            S.t1 r0 = r1.f18581a
            int r0 = r0.c(r2, r3)
            S.t1 r1 = r1.f18582b
            int r1 = r1.c(r2, r3)
            int r0 = r0 - r1
            if (r0 >= 0) goto L11
            r1 = 0
            return r1
        L11:
            return r0
    }

    @Override // S.t1
    public final int d(O1.c r2) {
            r1 = this;
            S.t1 r0 = r1.f18581a
            int r0 = r0.d(r2)
            S.t1 r1 = r1.f18582b
            int r1 = r1.d(r2)
            int r0 = r0 - r1
            if (r0 >= 0) goto L11
            r1 = 0
            return r1
        L11:
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof S.H
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            S.H r5 = (S.H) r5
            S.t1 r1 = r5.f18581a
            S.t1 r3 = r4.f18581a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto L21
            S.t1 r5 = r5.f18582b
            S.t1 r4 = r4.f18582b
            boolean r4 = kotlin.jvm.internal.l.c(r5, r4)
            if (r4 == 0) goto L21
            return r0
        L21:
            return r2
    }

    public final int hashCode() {
            r1 = this;
            S.t1 r0 = r1.f18581a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            S.t1 r1 = r1.f18582b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "("
            r0.<init>(r1)
            S.t1 r1 = r2.f18581a
            r0.append(r1)
            java.lang.String r1 = " - "
            r0.append(r1)
            S.t1 r2 = r2.f18582b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
