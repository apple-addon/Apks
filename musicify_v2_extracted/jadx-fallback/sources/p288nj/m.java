package p288nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class m implements p288nj.l {
    public m() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p288nj.l
    public java.util.Set<p087dj.f> a() {
            r3 = this;
            nj.d r0 = p288nj.d.f66112p
            Dj.b r1 = Dj.b.f2976a
            java.util.Collection r3 = r3.d(r0, r1)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.util.Iterator r3 = r3.iterator()
        L13:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L30
            java.lang.Object r1 = r3.next()
            boolean r2 = r1 instanceof Ei.a0
            if (r2 == 0) goto L13
            Ei.a0 r1 = (Ei.a0) r1
            dj.f r1 = r1.getName()
            java.lang.String r2 = "getName(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.add(r1)
            goto L13
        L30:
            return r0
    }

    @Override // p288nj.l
    public java.util.Collection b(p087dj.f r1, Mi.c r2) {
            r0 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r2, r0)
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    @Override // p288nj.l
    public java.util.Set<p087dj.f> c() {
            r3 = this;
            nj.d r0 = p288nj.d.f66113q
            Dj.b r1 = Dj.b.f2976a
            java.util.Collection r3 = r3.d(r0, r1)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.util.Iterator r3 = r3.iterator()
        L13:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L30
            java.lang.Object r1 = r3.next()
            boolean r2 = r1 instanceof Ei.a0
            if (r2 == 0) goto L13
            Ei.a0 r1 = (Ei.a0) r1
            dj.f r1 = r1.getName()
            java.lang.String r2 = "getName(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.add(r1)
            goto L13
        L30:
            return r0
    }

    @Override // p288nj.o
    public java.util.Collection<Ei.InterfaceC1078k> d(p288nj.d r1, p308oi.l<? super p087dj.f, java.lang.Boolean> r2) {
            r0 = this;
            java.lang.String r0 = "kindFilter"
            kotlin.jvm.internal.l.g(r1, r0)
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    @Override // p288nj.l
    public java.util.Set<p087dj.f> e() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p288nj.l
    public java.util.Collection<? extends Ei.a0> f(p087dj.f r1, Mi.a r2) {
            r0 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r2, r0)
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    @Override // p288nj.o
    public Ei.InterfaceC1075h g(p087dj.f r1, Mi.a r2) {
            r0 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            return r0
    }
}
