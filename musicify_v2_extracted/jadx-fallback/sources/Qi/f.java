package Qi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements Fi.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qi.i f15899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ui.d f15900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p408tj.h<Ui.InterfaceC2500a, Fi.b> f15902d;

    public f(Qi.i r2, Ui.d r3, boolean r4) {
            r1 = this;
            java.lang.String r0 = "c"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "annotationOwner"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f15899a = r2
            r1.f15900b = r3
            r1.f15901c = r4
            Qi.c r2 = r2.f15907a
            tj.c r2 = r2.f15874a
            Qi.e r3 = new Qi.e
            r4 = 0
            r3.<init>(r1, r4)
            tj.c$j r2 = r2.f(r3)
            r1.f15902d = r2
            return
    }

    @Override // Fi.g
    public final boolean c0(p087dj.c r1) {
            r0 = this;
            boolean r0 = Fi.g.b.b(r0, r1)
            return r0
    }

    @Override // Fi.g
    public final boolean isEmpty() {
            r0 = this;
            Ui.d r0 = r0.f15900b
            java.util.Collection r0 = r0.getAnnotations()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Le
            r0 = 1
            return r0
        Le:
            r0 = 0
            return r0
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<Fi.b> iterator() {
            r3 = this;
            Ui.d r0 = r3.f15900b
            java.util.Collection r1 = r0.getAnnotations()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            bi.u r1 = p042bi.v.Q(r1)
            tj.h<Ui.a, Fi.b> r2 = r3.f15902d
            Fj.x r1 = Fj.t.H(r1, r2)
            dj.f r2 = Oi.d.f15170a
            dj.c r2 = Bi.s.a.f1534m
            Qi.i r3 = r3.f15899a
            Pi.g r3 = Oi.d.a(r2, r0, r3)
            Fj.f r3 = Fj.t.K(r1, r3)
            Fj.q r0 = new Fj.q
            r1 = 0
            r0.<init>(r1)
            Fj.e r3 = Fj.t.C(r3, r0)
            Fj.e$a r0 = new Fj.e$a
            r0.<init>(r3)
            return r0
    }

    @Override // Fi.g
    public final Fi.b x(p087dj.c r4) {
            r3 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r4, r0)
            Ui.d r0 = r3.f15900b
            Ui.a r1 = r0.x(r4)
            if (r1 == 0) goto L19
            tj.h<Ui.a, Fi.b> r2 = r3.f15902d
            java.lang.Object r1 = r2.invoke(r1)
            Fi.b r1 = (Fi.b) r1
            if (r1 != 0) goto L18
            goto L19
        L18:
            return r1
        L19:
            dj.f r1 = Oi.d.f15170a
            Qi.i r3 = r3.f15899a
            Pi.g r3 = Oi.d.a(r4, r0, r3)
            return r3
    }
}
