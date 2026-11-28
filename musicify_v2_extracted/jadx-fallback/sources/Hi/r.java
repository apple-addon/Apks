package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements Ei.O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<Ei.J> f6532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f6533b;

    public r(java.util.List<? extends Ei.J> r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "debugName"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f6532a = r2
            r1.f6533b = r3
            r2.size()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Set r1 = p042bi.v.R0(r2)
            r1.size()
            return
    }

    @Override // Ei.O
    public final boolean a(p087dj.c r3) {
            r2 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.List<Ei.J> r2 = r2.f6532a
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            boolean r0 = r2 instanceof java.util.Collection
            r1 = 1
            if (r0 == 0) goto L18
            r0 = r2
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L18
            return r1
        L18:
            java.util.Iterator r2 = r2.iterator()
        L1c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L30
            java.lang.Object r0 = r2.next()
            Ei.J r0 = (Ei.J) r0
            boolean r0 = Ei.N.e(r0, r3)
            if (r0 != 0) goto L1c
            r2 = 0
            return r2
        L30:
            return r1
    }

    @Override // Ei.J
    @p020ai.InterfaceC2824d
    public final java.util.List<Ei.I> b(p087dj.c r3) {
            r2 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List<Ei.J> r2 = r2.f6532a
            java.util.Iterator r2 = r2.iterator()
        L10:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L20
            java.lang.Object r1 = r2.next()
            Ei.J r1 = (Ei.J) r1
            Ei.N.c(r1, r3, r0)
            goto L10
        L20:
            java.util.List r2 = p042bi.v.M0(r0)
            return r2
    }

    @Override // Ei.O
    public final void c(p087dj.c r2, java.util.ArrayList r3) {
            r1 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.List<Ei.J> r1 = r1.f6532a
            java.util.Iterator r1 = r1.iterator()
        Lb:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1b
            java.lang.Object r0 = r1.next()
            Ei.J r0 = (Ei.J) r0
            Ei.N.c(r0, r2, r3)
            goto Lb
        L1b:
            return
    }

    @Override // Ei.J
    public final java.util.Collection<p087dj.c> s(p087dj.c r3, p308oi.l<? super p087dj.f, java.lang.Boolean> r4) {
            r2 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.List<Ei.J> r2 = r2.f6532a
            java.util.Iterator r2 = r2.iterator()
        L10:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L24
            java.lang.Object r1 = r2.next()
            Ei.J r1 = (Ei.J) r1
            java.util.Collection r1 = r1.s(r3, r4)
            r0.addAll(r1)
            goto L10
        L24:
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f6533b
            return r0
    }
}
