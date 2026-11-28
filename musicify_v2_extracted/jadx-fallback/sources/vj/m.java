package vj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements p170hj.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p426uj.d0 f77917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p308oi.a<? extends java.util.List<? extends p426uj.o0>> f77918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final vj.m f77919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ei.g0 f77920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Object f77921e;

    public m() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public m(p426uj.d0 r2, p308oi.a<? extends java.util.List<? extends p426uj.o0>> r3, vj.m r4, Ei.g0 r5) {
            r1 = this;
            java.lang.String r0 = "projection"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f77917a = r2
            r1.f77918b = r3
            r1.f77919c = r4
            r1.f77920d = r5
            ai.m r2 = p020ai.m.PUBLICATION
            vj.j r3 = new vj.j
            r3.<init>(r1)
            ai.k r2 = p020ai.l.a(r2, r3)
            r1.f77921e = r2
            return
    }

    public /* synthetic */ m(p426uj.d0 r3, vj.k r4, Ei.g0 r5, int r6) {
            r2 = this;
            r0 = r6 & 2
            r1 = 0
            if (r0 == 0) goto L6
            r4 = r1
        L6:
            r6 = r6 & 8
            if (r6 == 0) goto Lb
            r5 = r1
        Lb:
            r2.<init>(r3, r4, r1, r5)
            return
    }

    @Override // p426uj.Y
    public final java.util.Collection b() {
            r0 = this;
            java.lang.Object r0 = r0.f77921e
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto Lc
            bi.x r0 = p042bi.x.f36258a
        Lc:
            java.util.Collection r0 = (java.util.Collection) r0
            return r0
    }

    @Override // p170hj.b
    public final p426uj.d0 c() {
            r0 = this;
            uj.d0 r0 = r0.f77917a
            return r0
    }

    @Override // p426uj.Y
    public final Ei.InterfaceC1075h d() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p426uj.Y
    public final boolean e() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            if (r5 == 0) goto Lb
            java.lang.Class r1 = r5.getClass()
            goto Lc
        Lb:
            r1 = 0
        Lc:
            java.lang.Class<vj.m> r2 = vj.m.class
            boolean r1 = r2.equals(r1)
            r2 = 0
            if (r1 != 0) goto L16
            return r2
        L16:
            java.lang.String r1 = "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor"
            kotlin.jvm.internal.l.e(r5, r1)
            r1 = r5
            vj.m r1 = (vj.m) r1
            vj.m r3 = r4.f77919c
            if (r3 != 0) goto L23
            goto L24
        L23:
            r4 = r3
        L24:
            vj.m r1 = r1.f77919c
            if (r1 != 0) goto L29
            goto L2a
        L29:
            r5 = r1
        L2a:
            if (r4 != r5) goto L2d
            return r0
        L2d:
            return r2
    }

    @Override // p426uj.Y
    public final java.util.List<Ei.g0> getParameters() {
            r0 = this;
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    public final int hashCode() {
            r1 = this;
            vj.m r0 = r1.f77919c
            if (r0 == 0) goto L9
            int r1 = r0.hashCode()
            return r1
        L9:
            int r1 = super.hashCode()
            return r1
    }

    @Override // p426uj.Y
    public final Bi.m j() {
            r1 = this;
            uj.d0 r1 = r1.f77917a
            uj.z r1 = r1.getType()
            java.lang.String r0 = "getType(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            Bi.m r1 = D1.c.m(r1)
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CapturedType("
            r0.<init>(r1)
            uj.d0 r2 = r2.f77917a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
