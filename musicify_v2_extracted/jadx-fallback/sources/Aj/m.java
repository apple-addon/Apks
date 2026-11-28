package Aj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements Aj.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Aj.m f524a = null;

    static {
            Aj.m r0 = new Aj.m
            r0.<init>()
            Aj.m.f524a = r0
            return
    }

    @Override // Aj.f
    public final java.lang.String a(Pi.e r1) {
            r0 = this;
            java.lang.String r0 = Aj.f.a.a(r0, r1)
            return r0
    }

    @Override // Aj.f
    public final boolean b(Pi.e r5) {
            r4 = this;
            java.util.List r4 = r5.g()
            r5 = 1
            java.lang.Object r4 = r4.get(r5)
            Ei.n0 r4 = (Ei.n0) r4
            Bi.r$b r5 = Bi.r.f1472d
            kotlin.jvm.internal.l.d(r4)
            Ei.D r0 = p232kj.d.j(r4)
            r5.getClass()
            dj.b r5 = Bi.s.a.f1510R
            Ei.e r5 = Ei.C1087u.a(r0, r5)
            if (r5 != 0) goto L21
            r5 = 0
            goto L4d
        L21:
            uj.W$a r0 = p426uj.W.f77019b
            r0.getClass()
            uj.W r0 = p426uj.W.f77020c
            uj.O r1 = new uj.O
            uj.Y r2 = r5.i()
            java.util.List r2 = r2.getParameters()
            java.lang.String r3 = "getParameters(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.Object r2 = p042bi.v.z0(r2)
            java.lang.String r3 = "single(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            Ei.g0 r2 = (Ei.g0) r2
            r1.<init>(r2)
            java.util.List r1 = Bd.c.l(r1)
            uj.H r5 = p426uj.C.b(r0, r5, r1)
        L4d:
            r0 = 0
            if (r5 == 0) goto L62
            uj.z r4 = r4.getType()
            java.lang.String r1 = "getType(...)"
            kotlin.jvm.internal.l.f(r4, r1)
            uj.o0 r4 = p426uj.m0.g(r4, r0)
            boolean r4 = D1.c.r(r5, r4)
            return r4
        L62:
            return r0
    }

    @Override // Aj.f
    public final java.lang.String getDescription() {
            r0 = this;
            java.lang.String r0 = "second parameter must be of type KProperty<*> or its supertype"
            return r0
    }
}
