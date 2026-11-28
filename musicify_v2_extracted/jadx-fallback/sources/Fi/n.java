package Fi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements Fi.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<Fi.g> f4460a;

    public n(java.util.List<? extends Fi.g> r1) {
            r0 = this;
            r0.<init>()
            r0.f4460a = r1
            return
    }

    public n(Fi.g... r1) {
            r0 = this;
            java.util.List r1 = p042bi.n.m0(r1)
            r0.<init>()
            r0.f4460a = r1
            return
    }

    @Override // Fi.g
    public final boolean c0(p087dj.c r2) {
            r1 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.List<Fi.g> r1 = r1.f4460a
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            bi.u r1 = p042bi.v.Q(r1)
            java.lang.Iterable r1 = r1.f36256b
            java.util.Iterator r1 = r1.iterator()
        L13:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L27
            java.lang.Object r0 = r1.next()
            Fi.g r0 = (Fi.g) r0
            boolean r0 = r0.c0(r2)
            if (r0 == 0) goto L13
            r1 = 1
            return r1
        L27:
            r1 = 0
            return r1
    }

    @Override // Fi.g
    public final boolean isEmpty() {
            r2 = this;
            java.util.List<Fi.g> r2 = r2.f4460a
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            boolean r0 = r2 instanceof java.util.Collection
            r1 = 1
            if (r0 == 0) goto L13
            r0 = r2
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L13
            return r1
        L13:
            java.util.Iterator r2 = r2.iterator()
        L17:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2b
            java.lang.Object r0 = r2.next()
            Fi.g r0 = (Fi.g) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L17
            r2 = 0
            return r2
        L2b:
            return r1
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<Fi.b> iterator() {
            r3 = this;
            java.util.List<Fi.g> r3 = r3.f4460a
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            bi.u r3 = p042bi.v.Q(r3)
            Fi.m r0 = Fi.m.f4459a
            Fj.f r1 = new Fj.f
            Fj.s r2 = Fj.s.f4504a
            r1.<init>(r3, r0, r2)
            Fj.f$a r3 = new Fj.f$a
            r3.<init>(r1)
            return r3
    }

    @Override // Fi.g
    public final Fi.b x(p087dj.c r3) {
            r2 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.List<Fi.g> r2 = r2.f4460a
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            bi.u r2 = p042bi.v.Q(r2)
            Fi.l r0 = new Fi.l
            r1 = 0
            r0.<init>(r3, r1)
            Fj.e r2 = Fj.t.I(r2, r0)
            java.lang.Object r2 = Fj.t.E(r2)
            Fi.b r2 = (Fi.b) r2
            return r2
    }
}
