package p288nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements p288nj.l {
    public a() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p288nj.l
    public final java.util.Set<p087dj.f> a() {
            r0 = this;
            nj.l r0 = r0.i()
            java.util.Set r0 = r0.a()
            return r0
    }

    @Override // p288nj.l
    public java.util.Collection b(p087dj.f r2, Mi.c r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r3, r0)
            nj.l r1 = r1.i()
            java.util.Collection r1 = r1.b(r2, r3)
            return r1
    }

    @Override // p288nj.l
    public final java.util.Set<p087dj.f> c() {
            r0 = this;
            nj.l r0 = r0.i()
            java.util.Set r0 = r0.c()
            return r0
    }

    @Override // p288nj.o
    public java.util.Collection<Ei.InterfaceC1078k> d(p288nj.d r2, p308oi.l<? super p087dj.f, java.lang.Boolean> r3) {
            r1 = this;
            java.lang.String r0 = "kindFilter"
            kotlin.jvm.internal.l.g(r2, r0)
            nj.l r1 = r1.i()
            java.util.Collection r1 = r1.d(r2, r3)
            return r1
    }

    @Override // p288nj.l
    public final java.util.Set<p087dj.f> e() {
            r0 = this;
            nj.l r0 = r0.i()
            java.util.Set r0 = r0.e()
            return r0
    }

    @Override // p288nj.l
    public java.util.Collection<Ei.a0> f(p087dj.f r2, Mi.a r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r3, r0)
            nj.l r1 = r1.i()
            java.util.Collection r1 = r1.f(r2, r3)
            return r1
    }

    @Override // p288nj.o
    public final Ei.InterfaceC1075h g(p087dj.f r2, Mi.a r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r3, r0)
            nj.l r1 = r1.i()
            Ei.h r1 = r1.g(r2, r3)
            return r1
    }

    public final p288nj.l h() {
            r1 = this;
            nj.l r0 = r1.i()
            boolean r0 = r0 instanceof p288nj.a
            if (r0 == 0) goto L18
            nj.l r1 = r1.i()
            java.lang.String r0 = "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.AbstractScopeAdapter"
            kotlin.jvm.internal.l.e(r1, r0)
            nj.a r1 = (p288nj.a) r1
            nj.l r1 = r1.h()
            return r1
        L18:
            nj.l r1 = r1.i()
            return r1
    }

    public abstract p288nj.l i();
}
