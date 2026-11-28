package p426uj;

/* JADX INFO: renamed from: uj.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6328u extends p426uj.AbstractC6327t implements p426uj.InterfaceC6320l {
    public C6328u(p426uj.H r2, p426uj.H r3) {
            r1 = this;
            java.lang.String r0 = "lowerBound"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "upperBound"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            return
    }

    @Override // p426uj.AbstractC6333z
    public final /* bridge */ /* synthetic */ p426uj.AbstractC6333z J0(vj.g r1) {
            r0 = this;
            uj.t r0 = r0.Q0(r1)
            return r0
    }

    @Override // p426uj.o0
    public final p426uj.o0 L0(boolean r2) {
            r1 = this;
            uj.H r0 = r1.f77077b
            uj.H r0 = r0.O0(r2)
            uj.H r1 = r1.f77078c
            uj.H r1 = r1.O0(r2)
            uj.o0 r1 = p426uj.C.a(r0, r1)
            return r1
    }

    @Override // p426uj.o0
    public final /* bridge */ /* synthetic */ p426uj.o0 M0(vj.g r1) {
            r0 = this;
            uj.t r0 = r0.Q0(r1)
            return r0
    }

    @Override // p426uj.o0
    public final p426uj.o0 N0(p426uj.W r2) {
            r1 = this;
            java.lang.String r0 = "newAttributes"
            kotlin.jvm.internal.l.g(r2, r0)
            uj.H r0 = r1.f77077b
            uj.H r0 = r0.P0(r2)
            uj.H r1 = r1.f77078c
            uj.H r1 = r1.P0(r2)
            uj.o0 r1 = p426uj.C.a(r0, r1)
            return r1
    }

    @Override // p426uj.AbstractC6327t
    public final p426uj.H O0() {
            r0 = this;
            uj.H r0 = r0.f77077b
            return r0
    }

    @Override // p426uj.AbstractC6327t
    public final java.lang.String P0(p130fj.q r3, p130fj.q r4) {
            r2 = this;
            fj.w r4 = r4.f58197d
            boolean r4 = r4.n()
            uj.H r0 = r2.f77078c
            uj.H r1 = r2.f77077b
            if (r4 == 0) goto L30
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "("
            r2.<init>(r4)
            java.lang.String r4 = r3.Y(r1)
            r2.append(r4)
            java.lang.String r4 = ".."
            r2.append(r4)
            java.lang.String r3 = r3.Y(r0)
            r2.append(r3)
            r3 = 41
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            return r2
        L30:
            java.lang.String r4 = r3.Y(r1)
            java.lang.String r0 = r3.Y(r0)
            Bi.m r2 = D1.c.m(r2)
            java.lang.String r2 = r3.F(r4, r0, r2)
            return r2
    }

    public final p426uj.AbstractC6327t Q0(vj.g r3) {
            r2 = this;
            java.lang.String r0 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r3, r0)
            uj.u r0 = new uj.u
            uj.H r1 = r2.f77077b
            uj.z r1 = r3.h(r1)
            uj.H r1 = (p426uj.H) r1
            uj.H r2 = r2.f77078c
            uj.z r2 = r3.h(r2)
            uj.H r2 = (p426uj.H) r2
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p426uj.InterfaceC6320l
    public final p426uj.o0 o(p426uj.AbstractC6333z r2) {
            r1 = this;
            java.lang.String r1 = "replacement"
            kotlin.jvm.internal.l.g(r2, r1)
            uj.o0 r1 = r2.K0()
            boolean r2 = r1 instanceof p426uj.AbstractC6327t
            if (r2 == 0) goto Lf
            r2 = r1
            goto L1f
        Lf:
            boolean r2 = r1 instanceof p426uj.H
            if (r2 == 0) goto L24
            r2 = r1
            uj.H r2 = (p426uj.H) r2
            r0 = 1
            uj.H r0 = r2.O0(r0)
            uj.o0 r2 = p426uj.C.a(r2, r0)
        L1f:
            uj.o0 r1 = P0.o.m(r2, r1)
            return r1
        L24:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
    }

    @Override // p426uj.AbstractC6327t
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "("
            r0.<init>(r1)
            uj.H r1 = r2.f77077b
            r0.append(r1)
            java.lang.String r1 = ".."
            r0.append(r1)
            uj.H r2 = r2.f77078c
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // p426uj.InterfaceC6320l
    public final boolean u() {
            r2 = this;
            uj.H r0 = r2.f77077b
            uj.Y r1 = r0.n0()
            Ei.h r1 = r1.d()
            boolean r1 = r1 instanceof Ei.g0
            if (r1 == 0) goto L20
            uj.Y r0 = r0.n0()
            uj.H r2 = r2.f77078c
            uj.Y r2 = r2.n0()
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto L20
            r2 = 1
            return r2
        L20:
            r2 = 0
            return r2
    }
}
