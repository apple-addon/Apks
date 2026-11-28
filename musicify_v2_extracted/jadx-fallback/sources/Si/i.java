package Si;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends p426uj.AbstractC6327t {
    public i(p426uj.H r2, p426uj.H r3) {
            r1 = this;
            java.lang.String r0 = "lowerBound"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "upperBound"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            vj.o r1 = vj.d.f77903a
            r1.d(r2, r3)
            return
    }

    public static final java.util.ArrayList R0(p130fj.q r2, p426uj.AbstractC6333z r3) {
            java.util.List r3 = r3.y()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r3, r1)
            r0.<init>(r1)
            java.util.Iterator r3 = r3.iterator()
        L15:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L29
            java.lang.Object r1 = r3.next()
            uj.d0 r1 = (p426uj.d0) r1
            java.lang.String r1 = r2.e0(r1)
            r0.add(r1)
            goto L15
        L29:
            return r0
    }

    public static final java.lang.String S0(java.lang.String r3, java.lang.String r4) {
            r0 = 60
            boolean r1 = Gj.A.G(r3, r0)
            if (r1 != 0) goto L9
            return r3
        L9:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = Gj.A.h0(r3, r0)
            r1.append(r2)
            r1.append(r0)
            r1.append(r4)
            r4 = 62
            r1.append(r4)
            java.lang.String r3 = Gj.A.f0(r4, r3, r3)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }

    @Override // p426uj.AbstractC6333z
    public final /* bridge */ /* synthetic */ p426uj.AbstractC6333z J0(vj.g r1) {
            r0 = this;
            uj.t r0 = r0.Q0(r1)
            return r0
    }

    @Override // p426uj.o0
    public final p426uj.o0 L0(boolean r3) {
            r2 = this;
            Si.i r0 = new Si.i
            uj.H r1 = r2.f77077b
            uj.H r1 = r1.O0(r3)
            uj.H r2 = r2.f77078c
            uj.H r2 = r2.O0(r3)
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p426uj.o0
    public final /* bridge */ /* synthetic */ p426uj.o0 M0(vj.g r1) {
            r0 = this;
            uj.t r0 = r0.Q0(r1)
            return r0
    }

    @Override // p426uj.o0
    public final p426uj.o0 N0(p426uj.W r3) {
            r2 = this;
            java.lang.String r0 = "newAttributes"
            kotlin.jvm.internal.l.g(r3, r0)
            Si.i r0 = new Si.i
            uj.H r1 = r2.f77077b
            uj.H r1 = r1.P0(r3)
            uj.H r2 = r2.f77078c
            uj.H r2 = r2.P0(r3)
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p426uj.AbstractC6327t
    public final p426uj.H O0() {
            r0 = this;
            uj.H r0 = r0.f77077b
            return r0
    }

    @Override // p426uj.AbstractC6327t
    public final java.lang.String P0(p130fj.q r11, p130fj.q r12) {
            r10 = this;
            uj.H r0 = r10.f77077b
            java.lang.String r1 = r11.Y(r0)
            uj.H r2 = r10.f77078c
            java.lang.String r3 = r11.Y(r2)
            fj.w r12 = r12.f58197d
            boolean r12 = r12.n()
            if (r12 == 0) goto L30
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "raw ("
            r10.<init>(r11)
            r10.append(r1)
            java.lang.String r11 = ".."
            r10.append(r11)
            r10.append(r3)
            r11 = 41
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            return r10
        L30:
            java.util.List r12 = r2.y()
            boolean r12 = r12.isEmpty()
            if (r12 == 0) goto L43
            Bi.m r10 = D1.c.m(r10)
            java.lang.String r10 = r11.F(r1, r3, r10)
            return r10
        L43:
            java.util.ArrayList r4 = R0(r11, r0)
            java.util.ArrayList r12 = R0(r11, r2)
            Si.h r8 = Si.h.f20676a
            r6 = 0
            r7 = 0
            java.lang.String r5 = ", "
            r9 = 30
            java.lang.String r0 = p042bi.v.j0(r4, r5, r6, r7, r8, r9)
            java.util.ArrayList r12 = p042bi.v.U0(r4, r12)
            boolean r2 = r12.isEmpty()
            if (r2 == 0) goto L62
            goto L93
        L62:
            java.util.Iterator r12 = r12.iterator()
        L66:
            boolean r2 = r12.hasNext()
            if (r2 == 0) goto L93
            java.lang.Object r2 = r12.next()
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r4 = r2.getFirst()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r2 = r2.getSecond()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r5 = "out "
            java.lang.String r5 = Gj.A.V(r2, r5)
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L66
            java.lang.String r4 = "*"
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L97
            goto L66
        L93:
            java.lang.String r3 = S0(r3, r0)
        L97:
            java.lang.String r12 = S0(r1, r0)
            boolean r0 = kotlin.jvm.internal.l.c(r12, r3)
            if (r0 == 0) goto La2
            return r12
        La2:
            Bi.m r10 = D1.c.m(r10)
            java.lang.String r10 = r11.F(r12, r3, r10)
            return r10
    }

    public final p426uj.AbstractC6327t Q0(vj.g r3) {
            r2 = this;
            java.lang.String r0 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r3, r0)
            Si.i r0 = new Si.i
            uj.H r1 = r2.f77077b
            uj.z r1 = r3.h(r1)
            uj.H r1 = (p426uj.H) r1
            uj.H r2 = r2.f77078c
            uj.z r2 = r3.h(r2)
            uj.H r2 = (p426uj.H) r2
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p426uj.AbstractC6327t, p426uj.AbstractC6333z
    public final p288nj.l l() {
            r3 = this;
            uj.Y r0 = r3.n0()
            Ei.h r0 = r0.d()
            boolean r1 = r0 instanceof Ei.InterfaceC1072e
            if (r1 == 0) goto Lf
            Ei.e r0 = (Ei.InterfaceC1072e) r0
            goto L10
        Lf:
            r0 = 0
        L10:
            if (r0 == 0) goto L21
            Si.g r3 = new Si.g
            r3.<init>()
            nj.l r3 = r0.K(r3)
            java.lang.String r0 = "getMemberScope(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            return r3
        L21:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Incorrect classifier: "
            r1.<init>(r2)
            uj.Y r3 = r3.n0()
            Ei.h r3 = r3.d()
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }
}
