package Si;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends p426uj.g0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Si.a f20672d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Si.a f20673e = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Si.f f20674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p426uj.c0 f20675c;

    static {
            uj.l0 r0 = p426uj.l0.COMMON
            r1 = 0
            r2 = 0
            r3 = 5
            Si.a r4 = com.apple.android.music.library3.X0.h(r0, r1, r2, r3)
            Si.b r5 = Si.b.FLEXIBLE_LOWER_BOUND
            Si.a r4 = r4.c(r5)
            Si.g.f20672d = r4
            Si.a r0 = com.apple.android.music.library3.X0.h(r0, r1, r2, r3)
            Si.b r1 = Si.b.FLEXIBLE_UPPER_BOUND
            Si.a r0 = r0.c(r1)
            Si.g.f20673e = r0
            return
    }

    public g() {
            r2 = this;
            r2.<init>()
            Si.f r0 = new Si.f
            r0.<init>()
            r2.f20674b = r0
            uj.c0 r1 = new uj.c0
            r1.<init>(r0)
            r2.f20675c = r1
            return
    }

    @Override // p426uj.g0
    public final p426uj.d0 d(p426uj.AbstractC6333z r8) {
            r7 = this;
            uj.f0 r0 = new uj.f0
            Si.a r1 = new Si.a
            uj.l0 r2 = p426uj.l0.COMMON
            r4 = 0
            r5 = 0
            r3 = 0
            r6 = 62
            r1.<init>(r2, r3, r4, r5, r6)
            uj.z r7 = r7.h(r8, r1)
            r0.<init>(r7)
            return r0
    }

    public final kotlin.Pair<p426uj.H, java.lang.Boolean> g(p426uj.H r10, Ei.InterfaceC1072e r11, Si.a r12) {
            r9 = this;
            uj.Y r0 = r10.n0()
            java.util.List r0 = r0.getParameters()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L16
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            kotlin.Pair r11 = new kotlin.Pair
            r11.<init>(r10, r9)
            return r11
        L16:
            boolean r0 = Bi.m.z(r10)
            if (r0 == 0) goto L5a
            java.util.List r11 = r10.y()
            r0 = 0
            java.lang.Object r11 = r11.get(r0)
            uj.d0 r11 = (p426uj.d0) r11
            uj.f0 r0 = new uj.f0
            uj.p0 r1 = r11.c()
            uj.z r11 = r11.getType()
            java.lang.String r2 = "getType(...)"
            kotlin.jvm.internal.l.f(r11, r2)
            uj.z r9 = r9.h(r11, r12)
            r0.<init>(r9, r1)
            java.util.List r9 = Bd.c.l(r0)
            uj.W r11 = r10.U()
            uj.Y r12 = r10.n0()
            boolean r10 = r10.I0()
            r0 = 0
            uj.H r9 = p426uj.C.c(r11, r12, r9, r10, r0)
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            kotlin.Pair r11 = new kotlin.Pair
            r11.<init>(r9, r10)
            return r11
        L5a:
            boolean r0 = p133g1.c.l(r10)
            if (r0 == 0) goto L7a
            wj.k r9 = wj.k.ERROR_RAW_TYPE
            uj.Y r10 = r10.n0()
            java.lang.String r10 = r10.toString()
            java.lang.String[] r10 = new java.lang.String[]{r10}
            wj.i r9 = wj.l.c(r9, r10)
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            kotlin.Pair r11 = new kotlin.Pair
            r11.<init>(r9, r10)
            return r11
        L7a:
            nj.l r4 = r11.K(r9)
            java.lang.String r0 = "getMemberScope(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            uj.W r0 = r10.U()
            uj.Y r1 = r11.i()
            java.lang.String r2 = "getTypeConstructor(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            uj.Y r2 = r11.i()
            java.util.List r2 = r2.getParameters()
            java.lang.String r3 = "getParameters(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r3 = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r5 = 10
            int r5 = p042bi.p.A(r3, r5)
            r2.<init>(r5)
            java.util.Iterator r3 = r3.iterator()
        Laf:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto Lce
            java.lang.Object r5 = r3.next()
            Ei.g0 r5 = (Ei.g0) r5
            kotlin.jvm.internal.l.d(r5)
            uj.c0 r6 = r9.f20675c
            uj.z r7 = r6.b(r5, r12)
            Si.f r8 = r9.f20674b
            uj.d0 r5 = r8.d(r5, r12, r6, r7)
            r2.add(r5)
            goto Laf
        Lce:
            boolean r3 = r10.I0()
            Ri.F r5 = new Ri.F
            r5.<init>(r11, r9, r10, r12)
            uj.H r9 = p426uj.C.e(r0, r1, r2, r3, r4, r5)
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            kotlin.Pair r11 = new kotlin.Pair
            r11.<init>(r9, r10)
            return r11
    }

    public final p426uj.AbstractC6333z h(p426uj.AbstractC6333z r8, Si.a r9) {
            r7 = this;
            uj.Y r0 = r8.n0()
            Ei.h r0 = r0.d()
            boolean r1 = r0 instanceof Ei.g0
            if (r1 == 0) goto L27
            Ei.g0 r0 = (Ei.g0) r0
            r9.getClass()
            r2 = 0
            r6 = 59
            r3 = 1
            r4 = 0
            r5 = 0
            r1 = r9
            Si.a r8 = Si.a.a(r1, r2, r3, r4, r5, r6)
            uj.c0 r9 = r7.f20675c
            uj.z r8 = r9.b(r0, r8)
            uj.z r7 = r7.h(r8, r1)
            return r7
        L27:
            boolean r9 = r0 instanceof Ei.InterfaceC1072e
            if (r9 == 0) goto La8
            uj.H r9 = L0.a.x(r8)
            uj.Y r9 = r9.n0()
            Ei.h r9 = r9.d()
            boolean r1 = r9 instanceof Ei.InterfaceC1072e
            if (r1 == 0) goto L83
            uj.H r1 = L0.a.r(r8)
            Ei.e r0 = (Ei.InterfaceC1072e) r0
            Si.a r2 = Si.g.f20672d
            kotlin.Pair r0 = r7.g(r1, r0, r2)
            java.lang.Object r1 = r0.component1()
            uj.H r1 = (p426uj.H) r1
            java.lang.Object r0 = r0.component2()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            uj.H r8 = L0.a.x(r8)
            Ei.e r9 = (Ei.InterfaceC1072e) r9
            Si.a r2 = Si.g.f20673e
            kotlin.Pair r7 = r7.g(r8, r9, r2)
            java.lang.Object r8 = r7.component1()
            uj.H r8 = (p426uj.H) r8
            java.lang.Object r7 = r7.component2()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r0 != 0) goto L7d
            if (r7 == 0) goto L78
            goto L7d
        L78:
            uj.o0 r7 = p426uj.C.a(r1, r8)
            return r7
        L7d:
            Si.i r7 = new Si.i
            r7.<init>(r1, r8)
            return r7
        L83:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "For some reason declaration for upper bound is not a class but \""
            r7.<init>(r8)
            r7.append(r9)
            java.lang.String r8 = "\" while for lower it's \""
            r7.append(r8)
            r7.append(r0)
            r8 = 34
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
        La8:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Unexpected declaration kind: "
            r8.<init>(r9)
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
    }
}
