package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I extends p426uj.H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p426uj.Y f77002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.List<p426uj.d0> f77003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f77004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p288nj.l f77005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p308oi.l<vj.g, p426uj.H> f77006f;

    public I(p426uj.Y r2, java.util.List<? extends p426uj.d0> r3, boolean r4, p288nj.l r5, p308oi.l<? super vj.g, ? extends p426uj.H> r6) {
            r1 = this;
            java.lang.String r0 = "constructor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "arguments"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "memberScope"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.f77002b = r2
            r1.f77003c = r3
            r1.f77004d = r4
            r1.f77005e = r5
            r1.f77006f = r6
            boolean r1 = r5 instanceof wj.g
            if (r1 == 0) goto L41
            boolean r1 = r5 instanceof wj.m
            if (r1 == 0) goto L25
            return
        L25:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "SimpleTypeImpl should not be created for error type: "
            r3.<init>(r4)
            r3.append(r5)
            r4 = 10
            r3.append(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r1.<init>(r2)
            throw r1
        L41:
            return
    }

    @Override // p426uj.AbstractC6333z
    public final boolean I0() {
            r0 = this;
            boolean r0 = r0.f77004d
            return r0
    }

    @Override // p426uj.AbstractC6333z
    public final p426uj.AbstractC6333z J0(vj.g r2) {
            r1 = this;
            java.lang.String r0 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r2, r0)
            oi.l<vj.g, uj.H> r0 = r1.f77006f
            java.lang.Object r2 = r0.invoke(r2)
            uj.H r2 = (p426uj.H) r2
            if (r2 != 0) goto L10
            return r1
        L10:
            return r2
    }

    @Override // p426uj.o0
    public final p426uj.o0 M0(vj.g r2) {
            r1 = this;
            java.lang.String r0 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r2, r0)
            oi.l<vj.g, uj.H> r0 = r1.f77006f
            java.lang.Object r2 = r0.invoke(r2)
            uj.H r2 = (p426uj.H) r2
            if (r2 != 0) goto L10
            return r1
        L10:
            return r2
    }

    @Override // p426uj.H
    public final p426uj.H O0(boolean r2) {
            r1 = this;
            boolean r0 = r1.f77004d
            if (r2 != r0) goto L5
            return r1
        L5:
            if (r2 == 0) goto Ld
            uj.G r2 = new uj.G
            r2.<init>(r1)
            return r2
        Ld:
            uj.F r2 = new uj.F
            r2.<init>(r1)
            return r2
    }

    @Override // p426uj.H
    public final p426uj.H P0(p426uj.W r2) {
            r1 = this;
            java.lang.String r0 = "newAttributes"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto Lc
            return r1
        Lc:
            uj.J r0 = new uj.J
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p426uj.AbstractC6333z
    public final p426uj.W U() {
            r0 = this;
            uj.W$a r0 = p426uj.W.f77019b
            r0.getClass()
            uj.W r0 = p426uj.W.f77020c
            return r0
    }

    @Override // p426uj.AbstractC6333z
    public final p288nj.l l() {
            r0 = this;
            nj.l r0 = r0.f77005e
            return r0
    }

    @Override // p426uj.AbstractC6333z
    public final p426uj.Y n0() {
            r0 = this;
            uj.Y r0 = r0.f77002b
            return r0
    }

    @Override // p426uj.AbstractC6333z
    public final java.util.List<p426uj.d0> y() {
            r0 = this;
            java.util.List<uj.d0> r0 = r0.f77003c
            return r0
    }
}
