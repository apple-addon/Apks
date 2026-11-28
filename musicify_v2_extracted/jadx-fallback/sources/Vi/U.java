package Vi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f24278b;

    public /* synthetic */ U(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f24277a = r2
            r0.f24278b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r11) {
            r10 = this;
            java.lang.Object r0 = r10.f24278b
            int r10 = r10.f24277a
            switch(r10) {
                case 0: goto Le6;
                default: goto L7;
            }
        L7:
            uj.c0$a r11 = (uj.c0.a) r11
            Ei.g0 r10 = r11.f77041a
            uj.c0 r0 = (p426uj.c0) r0
            r0.getClass()
            Si.a r1 = r11.f77042b
            java.util.Set r11 = r1.b()
            if (r11 == 0) goto L28
            Ei.g0 r2 = r10.a()
            boolean r2 = r11.contains(r2)
            if (r2 == 0) goto L28
            uj.o0 r10 = r0.a(r1)
            goto Le5
        L28:
            uj.H r2 = r10.m()
            java.lang.String r3 = "getDefaultType(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            D1.c.l(r2, r2, r3, r11)
            r2 = 10
            int r2 = p042bi.p.A(r3, r2)
            int r2 = p042bi.G.n(r2)
            r4 = 16
            if (r2 >= r4) goto L48
            r2 = r4
        L48:
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>(r2)
            java.util.Iterator r8 = r3.iterator()
        L51:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto Lab
            java.lang.Object r2 = r8.next()
            r9 = r2
            Ei.g0 r9 = (Ei.g0) r9
            if (r11 == 0) goto L6c
            boolean r2 = r11.contains(r9)
            if (r2 != 0) goto L67
            goto L6c
        L67:
            uj.e0 r2 = p426uj.m0.k(r9, r1)
            goto L96
        L6c:
            r1.getClass()
            java.lang.String r2 = "typeParameter"
            kotlin.jvm.internal.l.g(r10, r2)
            java.util.Set<Ei.g0> r2 = r1.f20659f
            if (r2 == 0) goto L7e
            java.util.LinkedHashSet r2 = p042bi.L.v(r2, r10)
        L7c:
            r4 = r2
            goto L83
        L7e:
            java.util.Set r2 = G.b.m(r10)
            goto L7c
        L83:
            r3 = 0
            r6 = 47
            r2 = 0
            r5 = 0
            Si.a r2 = Si.a.a(r1, r2, r3, r4, r5, r6)
            uj.z r2 = r0.b(r9, r2)
            Si.f r3 = r0.f77038a
            uj.d0 r2 = r3.d(r9, r1, r0, r2)
        L96:
            uj.Y r3 = r9.i()
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r3, r2)
            java.lang.Object r2 = r4.getFirst()
            java.lang.Object r3 = r4.getSecond()
            r7.put(r2, r3)
            goto L51
        Lab:
            uj.a0$a r11 = p426uj.a0.f77035b
            uj.Z r11 = new uj.Z
            r11.<init>(r7)
            uj.k0 r11 = p426uj.k0.e(r11)
            java.util.List r10 = r10.getUpperBounds()
            java.lang.String r2 = "getUpperBounds(...)"
            kotlin.jvm.internal.l.f(r10, r2)
            ci.i r10 = r0.c(r11, r10, r1)
            ci.c<E, ?> r11 = r10.f37345a
            boolean r11 = r11.isEmpty()
            if (r11 != 0) goto Le1
            ci.c<E, ?> r11 = r10.f37345a
            int r11 = r11.f37327j
            r0 = 1
            if (r11 != r0) goto Ld9
            java.lang.Object r10 = p042bi.v.y0(r10)
            uj.z r10 = (p426uj.AbstractC6333z) r10
            goto Le5
        Ld9:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "Should only be one computed upper bound if no need to intersect all bounds"
            r10.<init>(r11)
            throw r10
        Le1:
            uj.o0 r10 = r0.a(r1)
        Le5:
            return r10
        Le6:
            Ei.b r11 = (Ei.InterfaceC1069b) r11
            java.lang.String r10 = "it"
            kotlin.jvm.internal.l.g(r11, r10)
            java.util.List r10 = r11.g()
            Ei.n0 r0 = (Ei.n0) r0
            int r11 = r0.getIndex()
            java.lang.Object r10 = r10.get(r11)
            Ei.n0 r10 = (Ei.n0) r10
            uj.z r10 = r10.getType()
            java.lang.String r11 = "getType(...)"
            kotlin.jvm.internal.l.f(r10, r11)
            return r10
    }
}
