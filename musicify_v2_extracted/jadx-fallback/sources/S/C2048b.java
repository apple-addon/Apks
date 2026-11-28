package S;

/* JADX INFO: renamed from: S.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2048b implements S.t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f18722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.C0 f18723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C0 f18724d;

    public C2048b(int r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f18721a = r1
            r0.f18722b = r2
            n2.b r1 = p272n2.b.f65669e
            z0.C0 r1 = C4.f.h(r1)
            r0.f18723c = r1
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            z0.C0 r1 = C4.f.h(r1)
            r0.f18724d = r1
            return
    }

    @Override // S.t1
    public final int a(O1.c r1) {
            r0 = this;
            n2.b r0 = r0.e()
            int r0 = r0.f65673d
            return r0
    }

    @Override // S.t1
    public final int b(O1.c r1, O1.n r2) {
            r0 = this;
            n2.b r0 = r0.e()
            int r0 = r0.f65672c
            return r0
    }

    @Override // S.t1
    public final int c(O1.c r1, O1.n r2) {
            r0 = this;
            n2.b r0 = r0.e()
            int r0 = r0.f65670a
            return r0
    }

    @Override // S.t1
    public final int d(O1.c r1) {
            r0 = this;
            n2.b r0 = r0.e()
            int r0 = r0.f65671b
            return r0
    }

    public final p272n2.b e() {
            r0 = this;
            z0.C0 r0 = r0.f18723c
            java.lang.Object r0 = r0.getValue()
            n2.b r0 = (p272n2.b) r0
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L3
            goto L10
        L3:
            boolean r0 = r2 instanceof S.C2048b
            if (r0 != 0) goto L8
            goto L12
        L8:
            S.b r2 = (S.C2048b) r2
            int r2 = r2.f18721a
            int r1 = r1.f18721a
            if (r1 != r2) goto L12
        L10:
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final void f(boolean r1) {
            r0 = this;
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            z0.C0 r0 = r0.f18724d
            r0.setValue(r1)
            return
    }

    public final void g(p468x2.V r3, int r4) {
            r2 = this;
            int r0 = r2.f18721a
            if (r4 == 0) goto L9
            r4 = r4 & r0
            if (r4 == 0) goto L8
            goto L9
        L8:
            return
        L9:
            x2.V$k r4 = r3.f82818a
            n2.b r4 = r4.g(r0)
            z0.C0 r1 = r2.f18723c
            r1.setValue(r4)
            x2.V$k r3 = r3.f82818a
            boolean r3 = r3.q(r0)
            r2.f(r3)
            return
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f18721a
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r3.f18722b
            r0.append(r1)
            r1 = 40
            r0.append(r1)
            n2.b r1 = r3.e()
            int r1 = r1.f65670a
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            n2.b r2 = r3.e()
            int r2 = r2.f65671b
            r0.append(r2)
            r0.append(r1)
            n2.b r2 = r3.e()
            int r2 = r2.f65672c
            r0.append(r2)
            r0.append(r1)
            n2.b r3 = r3.e()
            int r3 = r3.f65673d
            r1 = 41
            java.lang.String r3 = J3.C1366x.d(r0, r3, r1)
            return r3
    }
}
