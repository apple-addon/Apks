package wj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends p426uj.H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p426uj.Y f82351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wj.g f82352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wj.k f82353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.List<p426uj.d0> f82354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f82355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String[] f82356g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f82357h;

    public i(p426uj.Y r2, wj.g r3, wj.k r4, java.util.List r5, boolean r6, java.lang.String... r7) {
            r1 = this;
            java.lang.String r0 = "constructor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "memberScope"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "arguments"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "formatParams"
            kotlin.jvm.internal.l.g(r7, r0)
            r1.<init>()
            r1.f82351b = r2
            r1.f82352c = r3
            r1.f82353d = r4
            r1.f82354e = r5
            r1.f82355f = r6
            r1.f82356g = r7
            java.lang.String r2 = r4.a()
            int r3 = r7.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r7, r3)
            int r4 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
            java.lang.String r2 = java.lang.String.format(r2, r3)
            r1.f82357h = r2
            return
    }

    @Override // p426uj.AbstractC6333z
    public final boolean I0() {
            r0 = this;
            boolean r0 = r0.f82355f
            return r0
    }

    @Override // p426uj.AbstractC6333z
    public final p426uj.AbstractC6333z J0(vj.g r2) {
            r1 = this;
            java.lang.String r0 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r2, r0)
            return r1
    }

    @Override // p426uj.o0
    public final p426uj.o0 M0(vj.g r2) {
            r1 = this;
            java.lang.String r0 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r2, r0)
            return r1
    }

    @Override // p426uj.H, p426uj.o0
    public final p426uj.o0 N0(p426uj.W r2) {
            r1 = this;
            java.lang.String r0 = "newAttributes"
            kotlin.jvm.internal.l.g(r2, r0)
            return r1
    }

    @Override // p426uj.H
    public final p426uj.H O0(boolean r8) {
            r7 = this;
            wj.i r0 = new wj.i
            java.lang.String[] r1 = r7.f82356g
            int r2 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            r6 = r1
            java.lang.String[] r6 = (java.lang.String[]) r6
            wj.g r2 = r7.f82352c
            wj.k r3 = r7.f82353d
            java.util.List<uj.d0> r4 = r7.f82354e
            uj.Y r1 = r7.f82351b
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p426uj.H
    public final p426uj.H P0(p426uj.W r2) {
            r1 = this;
            java.lang.String r0 = "newAttributes"
            kotlin.jvm.internal.l.g(r2, r0)
            return r1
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
            wj.g r0 = r0.f82352c
            return r0
    }

    @Override // p426uj.AbstractC6333z
    public final p426uj.Y n0() {
            r0 = this;
            uj.Y r0 = r0.f82351b
            return r0
    }

    @Override // p426uj.AbstractC6333z
    public final java.util.List<p426uj.d0> y() {
            r0 = this;
            java.util.List<uj.d0> r0 = r0.f82354e
            return r0
    }
}
