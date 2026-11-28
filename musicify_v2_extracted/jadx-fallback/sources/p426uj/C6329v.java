package p426uj;

/* JADX INFO: renamed from: uj.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6329v extends p426uj.AbstractC6327t implements p426uj.n0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p426uj.AbstractC6327t f77079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p426uj.AbstractC6333z f77080e;

    public C6329v(p426uj.AbstractC6327t r3, p426uj.AbstractC6333z r4) {
            r2 = this;
            java.lang.String r0 = "origin"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "enhancement"
            kotlin.jvm.internal.l.g(r4, r0)
            uj.H r0 = r3.f77077b
            uj.H r1 = r3.f77078c
            r2.<init>(r0, r1)
            r2.f77079d = r3
            r2.f77080e = r4
            return
    }

    @Override // p426uj.AbstractC6333z
    public final p426uj.AbstractC6333z J0(vj.g r3) {
            r2 = this;
            java.lang.String r0 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r3, r0)
            uj.v r0 = new uj.v
            uj.t r1 = r2.f77079d
            uj.z r1 = r3.h(r1)
            uj.t r1 = (p426uj.AbstractC6327t) r1
            uj.z r2 = r2.f77080e
            uj.z r2 = r3.h(r2)
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p426uj.o0
    public final p426uj.o0 L0(boolean r2) {
            r1 = this;
            uj.t r0 = r1.f77079d
            uj.o0 r0 = r0.L0(r2)
            uj.z r1 = r1.f77080e
            uj.o0 r1 = r1.K0()
            uj.o0 r1 = r1.L0(r2)
            uj.o0 r1 = P0.o.p(r0, r1)
            return r1
    }

    @Override // p426uj.o0
    public final p426uj.o0 M0(vj.g r3) {
            r2 = this;
            java.lang.String r0 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r3, r0)
            uj.v r0 = new uj.v
            uj.t r1 = r2.f77079d
            uj.z r1 = r3.h(r1)
            uj.t r1 = (p426uj.AbstractC6327t) r1
            uj.z r2 = r2.f77080e
            uj.z r2 = r3.h(r2)
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p426uj.o0
    public final p426uj.o0 N0(p426uj.W r2) {
            r1 = this;
            java.lang.String r0 = "newAttributes"
            kotlin.jvm.internal.l.g(r2, r0)
            uj.t r0 = r1.f77079d
            uj.o0 r2 = r0.N0(r2)
            uj.z r1 = r1.f77080e
            uj.o0 r1 = P0.o.p(r2, r1)
            return r1
    }

    @Override // p426uj.AbstractC6327t
    public final p426uj.H O0() {
            r0 = this;
            uj.t r0 = r0.f77079d
            uj.H r0 = r0.O0()
            return r0
    }

    @Override // p426uj.AbstractC6327t
    public final java.lang.String P0(p130fj.q r4, p130fj.q r5) {
            r3 = this;
            fj.w r0 = r5.f58197d
            r0.getClass()
            vi.l<java.lang.Object>[] r1 = p130fj.w.f58206Y
            r2 = 11
            r1 = r1[r2]
            fj.v r2 = r0.f58242m
            java.lang.Object r0 = r2.c(r0, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L20
            uj.z r3 = r3.f77080e
            java.lang.String r3 = r4.Y(r3)
            return r3
        L20:
            uj.t r3 = r3.f77079d
            java.lang.String r3 = r3.P0(r4, r5)
            return r3
    }

    @Override // p426uj.n0
    public final p426uj.o0 getOrigin() {
            r0 = this;
            uj.t r0 = r0.f77079d
            return r0
    }

    @Override // p426uj.n0
    public final p426uj.AbstractC6333z t() {
            r0 = this;
            uj.z r0 = r0.f77080e
            return r0
    }

    @Override // p426uj.AbstractC6327t
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[@EnhancedForWarnings("
            r0.<init>(r1)
            uj.z r1 = r2.f77080e
            r0.append(r1)
            java.lang.String r1 = ")] "
            r0.append(r1)
            uj.t r2 = r2.f77079d
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
