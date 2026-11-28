package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q1 implements S.t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f18837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.C0 f18838b;

    public q1(S.C2081n0 r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f18837a = r2
            z0.C0 r1 = C4.f.h(r1)
            r0.f18838b = r1
            return
    }

    @Override // S.t1
    public final int a(O1.c r1) {
            r0 = this;
            S.n0 r0 = r0.e()
            int r0 = r0.f18823d
            return r0
    }

    @Override // S.t1
    public final int b(O1.c r1, O1.n r2) {
            r0 = this;
            S.n0 r0 = r0.e()
            int r0 = r0.f18822c
            return r0
    }

    @Override // S.t1
    public final int c(O1.c r1, O1.n r2) {
            r0 = this;
            S.n0 r0 = r0.e()
            int r0 = r0.f18820a
            return r0
    }

    @Override // S.t1
    public final int d(O1.c r1) {
            r0 = this;
            S.n0 r0 = r0.e()
            int r0 = r0.f18821b
            return r0
    }

    public final S.C2081n0 e() {
            r0 = this;
            z0.C0 r0 = r0.f18838b
            java.lang.Object r0 = r0.getValue()
            S.n0 r0 = (S.C2081n0) r0
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r2 != r1) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof S.q1
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            S.n0 r1 = r1.e()
            S.q1 r2 = (S.q1) r2
            S.n0 r2 = r2.e()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            return r1
    }

    public final void f(S.C2081n0 r1) {
            r0 = this;
            z0.C0 r0 = r0.f18838b
            r0.setValue(r1)
            return
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f18837a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.f18837a
            r0.append(r1)
            java.lang.String r1 = "(left="
            r0.append(r1)
            S.n0 r1 = r2.e()
            int r1 = r1.f18820a
            r0.append(r1)
            java.lang.String r1 = ", top="
            r0.append(r1)
            S.n0 r1 = r2.e()
            int r1 = r1.f18821b
            r0.append(r1)
            java.lang.String r1 = ", right="
            r0.append(r1)
            S.n0 r1 = r2.e()
            int r1 = r1.f18822c
            r0.append(r1)
            java.lang.String r1 = ", bottom="
            r0.append(r1)
            S.n0 r2 = r2.e()
            int r2 = r2.f18823d
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
