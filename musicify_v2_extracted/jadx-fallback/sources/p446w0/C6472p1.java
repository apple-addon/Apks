package p446w0;

/* JADX INFO: renamed from: w0.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6472p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p425ui.f f79581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Locale f79582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p466x0.N f79583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C0 f79584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.C0 f79585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p506z0.C0 f79586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p506z0.C0 f79587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p506z0.C0 f79588h;

    public C6472p1(java.lang.Long r4, java.lang.Long r5, java.lang.Long r6, p425ui.f r7, int r8, p446w0.Z3 r9, java.util.Locale r10) {
            r3 = this;
            r3.<init>()
            r3.f79581a = r7
            r3.f79582b = r10
            x0.N r0 = new x0.N
            r0.<init>(r10)
            r3.f79583c = r0
            z0.C0 r9 = C4.f.h(r9)
            r3.f79584d = r9
            r9 = 1
            if (r6 == 0) goto L38
            long r1 = r6.longValue()
            x0.P r6 = r0.f(r1)
            int r10 = r6.f82552a
            boolean r7 = r7.g(r10)
            if (r7 != 0) goto L48
            x0.L r6 = r0.g()
            int r7 = r6.f82543b
            int r6 = r6.f82542a
            java.time.LocalDate r6 = java.time.LocalDate.of(r6, r7, r9)
            x0.P r6 = r0.k(r6)
            goto L48
        L38:
            x0.L r6 = r0.g()
            int r7 = r6.f82543b
            int r6 = r6.f82542a
            java.time.LocalDate r6 = java.time.LocalDate.of(r6, r7, r9)
            x0.P r6 = r0.k(r6)
        L48:
            z0.C0 r6 = C4.f.h(r6)
            r3.f79585e = r6
            r6 = 0
            z0.C0 r7 = C4.f.h(r6)
            r3.f79586f = r7
            z0.C0 r6 = C4.f.h(r6)
            r3.f79587g = r6
            r3.f(r4, r5)
            w0.y1 r4 = new w0.y1
            r4.<init>(r8)
            z0.C0 r4 = C4.f.h(r4)
            r3.f79588h = r4
            return
    }

    public final int a() {
            r0 = this;
            z0.C0 r0 = r0.f79588h
            java.lang.Object r0 = r0.getValue()
            w0.y1 r0 = (p446w0.C6534y1) r0
            int r0 = r0.f79991a
            return r0
    }

    public final long b() {
            r2 = this;
            z0.C0 r2 = r2.f79585e
            java.lang.Object r2 = r2.getValue()
            x0.P r2 = (p466x0.P) r2
            long r0 = r2.f82556e
            return r0
    }

    public final java.lang.Long c() {
            r2 = this;
            z0.C0 r2 = r2.f79587g
            java.lang.Object r2 = r2.getValue()
            x0.L r2 = (p466x0.L) r2
            if (r2 == 0) goto L11
            long r0 = r2.f82545d
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
        L11:
            r2 = 0
            return r2
    }

    public final java.lang.Long d() {
            r2 = this;
            z0.C0 r2 = r2.f79586f
            java.lang.Object r2 = r2.getValue()
            x0.L r2 = (p466x0.L) r2
            if (r2 == 0) goto L11
            long r0 = r2.f82545d
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
        L11:
            r2 = 0
            return r2
    }

    public final void e(long r2) {
            r1 = this;
            x0.N r0 = r1.f79583c
            x0.P r2 = r0.f(r2)
            ui.f r3 = r1.f79581a
            int r0 = r2.f82552a
            boolean r3 = r3.g(r0)
            if (r3 == 0) goto L15
            z0.C0 r1 = r1.f79585e
            r1.setValue(r2)
        L15:
            return
    }

    public final void f(java.lang.Long r8, java.lang.Long r9) {
            r7 = this;
            ui.f r0 = r7.f79581a
            x0.N r1 = r7.f79583c
            r2 = 0
            if (r8 == 0) goto L18
            long r3 = r8.longValue()
            x0.L r8 = r1.b(r3)
            int r3 = r8.f82542a
            boolean r3 = r0.g(r3)
            if (r3 == 0) goto L18
            goto L19
        L18:
            r8 = r2
        L19:
            if (r9 == 0) goto L2c
            long r3 = r9.longValue()
            x0.L r9 = r1.b(r3)
            int r1 = r9.f82542a
            boolean r0 = r0.g(r1)
            if (r0 == 0) goto L2c
            goto L2d
        L2c:
            r9 = r2
        L2d:
            z0.C0 r0 = r7.f79587g
            z0.C0 r7 = r7.f79586f
            if (r8 == 0) goto L44
            if (r9 == 0) goto L3d
            long r3 = r8.f82545d
            long r5 = r9.f82545d
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 > 0) goto L44
        L3d:
            r7.setValue(r8)
            r0.setValue(r9)
            return
        L44:
            r7.setValue(r2)
            r0.setValue(r2)
            return
    }
}
