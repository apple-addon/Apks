package p170hj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements p170hj.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p426uj.d0 f59258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public vj.m f59259b;

    public c(p426uj.d0 r2) {
            r1 = this;
            java.lang.String r0 = "projection"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f59258a = r2
            r2.c()
            uj.p0 r1 = p426uj.p0.INVARIANT
            return
    }

    @Override // p426uj.Y
    public final java.util.Collection<p426uj.AbstractC6333z> b() {
            r3 = this;
            uj.d0 r0 = r3.f59258a
            uj.p0 r1 = r0.c()
            uj.p0 r2 = p426uj.p0.OUT_VARIANCE
            if (r1 != r2) goto Lf
            uj.z r3 = r0.getType()
            goto L17
        Lf:
            Bi.m r3 = r3.j()
            uj.H r3 = r3.p()
        L17:
            kotlin.jvm.internal.l.d(r3)
            java.util.List r3 = Bd.c.l(r3)
            java.util.Collection r3 = (java.util.Collection) r3
            return r3
    }

    @Override // p170hj.b
    public final p426uj.d0 c() {
            r0 = this;
            uj.d0 r0 = r0.f59258a
            return r0
    }

    @Override // p426uj.Y
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1075h d() {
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

    @Override // p426uj.Y
    public final java.util.List<Ei.g0> getParameters() {
            r0 = this;
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    @Override // p426uj.Y
    public final Bi.m j() {
            r1 = this;
            uj.d0 r1 = r1.f59258a
            uj.z r1 = r1.getType()
            uj.Y r1 = r1.n0()
            Bi.m r1 = r1.j()
            java.lang.String r0 = "getBuiltIns(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CapturedTypeConstructor("
            r0.<init>(r1)
            uj.d0 r2 = r2.f59258a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
