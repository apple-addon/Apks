package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K extends p426uj.AbstractC6323o implements p426uj.n0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p426uj.H f77008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p426uj.AbstractC6333z f77009c;

    public K(p426uj.H r2, p426uj.AbstractC6333z r3) {
            r1 = this;
            java.lang.String r0 = "delegate"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "enhancement"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f77008b = r2
            r1.f77009c = r3
            return
    }

    @Override // p426uj.AbstractC6323o, p426uj.AbstractC6333z
    public final /* bridge */ /* synthetic */ p426uj.AbstractC6333z J0(vj.g r1) {
            r0 = this;
            uj.K r0 = r0.T0(r1)
            return r0
    }

    @Override // p426uj.AbstractC6323o, p426uj.o0
    public final /* bridge */ /* synthetic */ p426uj.o0 M0(vj.g r1) {
            r0 = this;
            uj.K r0 = r0.T0(r1)
            return r0
    }

    @Override // p426uj.H
    public final p426uj.H O0(boolean r2) {
            r1 = this;
            uj.H r0 = r1.f77008b
            uj.H r0 = r0.O0(r2)
            uj.z r1 = r1.f77009c
            uj.o0 r1 = r1.K0()
            uj.o0 r1 = r1.L0(r2)
            uj.o0 r1 = P0.o.p(r0, r1)
            java.lang.String r2 = "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType"
            kotlin.jvm.internal.l.e(r1, r2)
            uj.H r1 = (p426uj.H) r1
            return r1
    }

    @Override // p426uj.H
    public final p426uj.H P0(p426uj.W r2) {
            r1 = this;
            java.lang.String r0 = "newAttributes"
            kotlin.jvm.internal.l.g(r2, r0)
            uj.H r0 = r1.f77008b
            uj.H r2 = r0.P0(r2)
            uj.z r1 = r1.f77009c
            uj.o0 r1 = P0.o.p(r2, r1)
            java.lang.String r2 = "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType"
            kotlin.jvm.internal.l.e(r1, r2)
            uj.H r1 = (p426uj.H) r1
            return r1
    }

    @Override // p426uj.AbstractC6323o
    public final p426uj.H Q0() {
            r0 = this;
            uj.H r0 = r0.f77008b
            return r0
    }

    @Override // p426uj.AbstractC6323o
    public final /* bridge */ /* synthetic */ p426uj.H R0(vj.g r1) {
            r0 = this;
            uj.K r0 = r0.T0(r1)
            return r0
    }

    @Override // p426uj.AbstractC6323o
    public final p426uj.AbstractC6323o S0(p426uj.H r2) {
            r1 = this;
            uj.K r0 = new uj.K
            uj.z r1 = r1.f77009c
            r0.<init>(r2, r1)
            return r0
    }

    public final p426uj.K T0(vj.g r3) {
            r2 = this;
            java.lang.String r0 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r3, r0)
            uj.K r0 = new uj.K
            uj.H r1 = r2.f77008b
            uj.z r1 = r3.h(r1)
            uj.H r1 = (p426uj.H) r1
            uj.z r2 = r2.f77009c
            uj.z r2 = r3.h(r2)
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p426uj.n0
    public final p426uj.o0 getOrigin() {
            r0 = this;
            uj.H r0 = r0.f77008b
            return r0
    }

    @Override // p426uj.n0
    public final p426uj.AbstractC6333z t() {
            r0 = this;
            uj.z r0 = r0.f77009c
            return r0
    }

    @Override // p426uj.H
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[@EnhancedForWarnings("
            r0.<init>(r1)
            uj.z r1 = r2.f77009c
            r0.append(r1)
            java.lang.String r1 = ")] "
            r0.append(r1)
            uj.H r2 = r2.f77008b
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
