package vj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements vj.n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final vj.g.a f77925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final vj.e f77926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p151gj.l f77927e;

    public o(vj.g.a r4) {
            r3 = this;
            vj.e$a r0 = vj.e.a.f77904b
            java.lang.String r1 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r4, r1)
            java.lang.String r1 = "kotlinTypePreparator"
            kotlin.jvm.internal.l.g(r0, r1)
            r3.<init>()
            r3.f77925c = r4
            r3.f77926d = r0
            gj.l r1 = new gj.l
            gj.l$a r2 = p151gj.l.f58878f
            r1.<init>(r2, r4, r0)
            r3.f77927e = r1
            return
    }

    @Override // vj.n
    public final p151gj.l a() {
            r0 = this;
            gj.l r0 = r0.f77927e
            return r0
    }

    @Override // vj.n
    public final vj.g b() {
            r0 = this;
            vj.g$a r0 = r0.f77925c
            return r0
    }

    public final boolean c(p426uj.AbstractC6333z r4, p426uj.AbstractC6333z r5) {
            r3 = this;
            java.lang.String r0 = "a"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "b"
            kotlin.jvm.internal.l.g(r5, r0)
            vj.e r0 = r3.f77926d
            vj.g$a r3 = r3.f77925c
            r1 = 0
            r2 = 6
            uj.X r3 = vj.a.a(r1, r0, r3, r2)
            uj.o0 r4 = r4.K0()
            uj.o0 r5 = r5.K0()
            boolean r3 = p426uj.C6313e.e(r3, r4, r5)
            return r3
    }

    public final boolean d(p426uj.AbstractC6333z r4, p426uj.AbstractC6333z r5) {
            r3 = this;
            java.lang.String r0 = "subtype"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "supertype"
            kotlin.jvm.internal.l.g(r5, r0)
            vj.e r0 = r3.f77926d
            vj.g$a r3 = r3.f77925c
            r1 = 1
            r2 = 6
            uj.X r3 = vj.a.a(r1, r0, r3, r2)
            uj.o0 r4 = r4.K0()
            uj.o0 r5 = r5.K0()
            uj.e r0 = p426uj.C6313e.f77044a
            boolean r3 = p426uj.C6313e.i(r0, r3, r4, r5)
            return r3
    }
}
