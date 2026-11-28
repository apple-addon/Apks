package p524zj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f87584a = null;

        static {
                uj.p0[] r0 = p426uj.p0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                uj.p0 r1 = p426uj.p0.INVARIANT     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                uj.p0 r1 = p426uj.p0.IN_VARIANCE     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                uj.p0 r1 = p426uj.p0.OUT_VARIANCE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                zj.c.a.f87584a = r0
                return
        }
    }

    public static final p524zj.a<p426uj.AbstractC6333z> a(p426uj.AbstractC6333z r12) {
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r12, r0)
            boolean r0 = L0.a.n(r12)
            if (r0 == 0) goto L51
            uj.H r0 = L0.a.r(r12)
            zj.a r0 = a(r0)
            uj.H r1 = L0.a.x(r12)
            zj.a r1 = a(r1)
            zj.a r2 = new zj.a
            T r3 = r0.f87581a
            uj.z r3 = (p426uj.AbstractC6333z) r3
            uj.H r3 = L0.a.r(r3)
            T r4 = r1.f87581a
            uj.z r4 = (p426uj.AbstractC6333z) r4
            uj.H r4 = L0.a.x(r4)
            uj.o0 r3 = p426uj.C.a(r3, r4)
            uj.o0 r3 = P0.o.m(r3, r12)
            T r0 = r0.f87582b
            uj.z r0 = (p426uj.AbstractC6333z) r0
            uj.H r0 = L0.a.r(r0)
            T r1 = r1.f87582b
            uj.z r1 = (p426uj.AbstractC6333z) r1
            uj.H r1 = L0.a.x(r1)
            uj.o0 r0 = p426uj.C.a(r0, r1)
            uj.o0 r12 = P0.o.m(r0, r12)
            r2.<init>(r3, r12)
            return r2
        L51:
            uj.Y r0 = r12.n0()
            uj.Y r1 = r12.n0()
            boolean r1 = r1 instanceof p170hj.b
            r2 = 3
            r3 = 2
            java.lang.String r4 = "getType(...)"
            if (r1 == 0) goto Lcb
            java.lang.String r1 = "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor"
            kotlin.jvm.internal.l.e(r0, r1)
            hj.b r0 = (p170hj.b) r0
            uj.d0 r0 = r0.c()
            uj.z r1 = r0.getType()
            kotlin.jvm.internal.l.f(r1, r4)
            boolean r4 = r12.I0()
            uj.z r1 = p426uj.m0.h(r1, r4)
            java.lang.String r4 = "makeNullableIfNeeded(...)"
            kotlin.jvm.internal.l.f(r1, r4)
            uj.p0 r5 = r0.c()
            int[] r6 = zj.c.a.f87584a
            int r5 = r5.ordinal()
            r5 = r6[r5]
            if (r5 == r3) goto Lbd
            if (r5 != r2) goto La9
            zj.a r0 = new zj.a
            Bi.m r2 = D1.c.m(r12)
            uj.H r2 = r2.o()
            boolean r12 = r12.I0()
            uj.z r12 = p426uj.m0.h(r2, r12)
            kotlin.jvm.internal.l.f(r12, r4)
            r0.<init>(r12, r1)
            return r0
        La9:
            java.lang.AssertionError r12 = new java.lang.AssertionError
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Only nontrivial projections should have been captured, not: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r12.<init>(r0)
            throw r12
        Lbd:
            zj.a r0 = new zj.a
            Bi.m r12 = D1.c.m(r12)
            uj.H r12 = r12.p()
            r0.<init>(r1, r12)
            return r0
        Lcb:
            java.util.List r1 = r12.y()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L22d
            java.util.List r1 = r12.y()
            int r1 = r1.size()
            java.util.List r5 = r0.getParameters()
            int r5 = r5.size()
            if (r1 == r5) goto Le9
            goto L22d
        Le9:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.List r6 = r12.y()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.List r0 = r0.getParameters()
            java.lang.String r7 = "getParameters(...)"
            kotlin.jvm.internal.l.f(r0, r7)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r0 = p042bi.v.U0(r6, r0)
            java.util.Iterator r0 = r0.iterator()
        L10c:
            boolean r6 = r0.hasNext()
            r7 = 1
            if (r6 == 0) goto L1ec
            java.lang.Object r6 = r0.next()
            kotlin.Pair r6 = (kotlin.Pair) r6
            java.lang.Object r8 = r6.component1()
            uj.d0 r8 = (p426uj.d0) r8
            java.lang.Object r6 = r6.component2()
            Ei.g0 r6 = (Ei.g0) r6
            kotlin.jvm.internal.l.d(r6)
            uj.p0 r9 = r6.B()
            r10 = 0
            if (r9 == 0) goto L1e6
            if (r8 == 0) goto L1e0
            uj.k0 r11 = p426uj.k0.f77061b
            boolean r11 = r8.b()
            if (r11 == 0) goto L144
            uj.p0 r9 = p426uj.p0.OUT_VARIANCE
            if (r9 == 0) goto L13e
            goto L14c
        L13e:
            r12 = 37
            p426uj.k0.a(r12)
            throw r10
        L144:
            uj.p0 r10 = r8.c()
            uj.p0 r9 = p426uj.k0.b(r9, r10)
        L14c:
            int[] r10 = zj.c.a.f87584a
            int r9 = r9.ordinal()
            r9 = r10[r9]
            if (r9 == r7) goto L18f
            if (r9 == r3) goto L175
            if (r9 != r2) goto L16f
            zj.e r7 = new zj.e
            Bi.m r9 = p232kj.d.e(r6)
            uj.H r9 = r9.o()
            uj.z r10 = r8.getType()
            kotlin.jvm.internal.l.f(r10, r4)
            r7.<init>(r6, r9, r10)
            goto L1a2
        L16f:
            ai.n r12 = new ai.n
            r12.<init>()
            throw r12
        L175:
            zj.e r7 = new zj.e
            uj.z r9 = r8.getType()
            kotlin.jvm.internal.l.f(r9, r4)
            Bi.m r10 = p232kj.d.e(r6)
            uj.H r10 = r10.p()
            java.lang.String r11 = "getNullableAnyType(...)"
            kotlin.jvm.internal.l.f(r10, r11)
            r7.<init>(r6, r9, r10)
            goto L1a2
        L18f:
            zj.e r7 = new zj.e
            uj.z r9 = r8.getType()
            kotlin.jvm.internal.l.f(r9, r4)
            uj.z r10 = r8.getType()
            kotlin.jvm.internal.l.f(r10, r4)
            r7.<init>(r6, r9, r10)
        L1a2:
            boolean r6 = r8.b()
            if (r6 == 0) goto L1b0
            r1.add(r7)
            r5.add(r7)
            goto L10c
        L1b0:
            uj.z r6 = r7.f87586b
            zj.a r6 = a(r6)
            T r8 = r6.f87581a
            uj.z r8 = (p426uj.AbstractC6333z) r8
            T r6 = r6.f87582b
            uj.z r6 = (p426uj.AbstractC6333z) r6
            uj.z r9 = r7.f87587c
            zj.a r9 = a(r9)
            T r10 = r9.f87581a
            uj.z r10 = (p426uj.AbstractC6333z) r10
            T r9 = r9.f87582b
            uj.z r9 = (p426uj.AbstractC6333z) r9
            zj.e r11 = new zj.e
            Ei.g0 r7 = r7.f87585a
            r11.<init>(r7, r6, r10)
            zj.e r6 = new zj.e
            r6.<init>(r7, r8, r9)
            r1.add(r11)
            r5.add(r6)
            goto L10c
        L1e0:
            r12 = 36
            p426uj.k0.a(r12)
            throw r10
        L1e6:
            r12 = 35
            p426uj.k0.a(r12)
            throw r10
        L1ec:
            boolean r0 = r1.isEmpty()
            r2 = 0
            if (r0 == 0) goto L1f5
        L1f3:
            r7 = r2
            goto L214
        L1f5:
            java.util.Iterator r0 = r1.iterator()
        L1f9:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L1f3
            java.lang.Object r3 = r0.next()
            zj.e r3 = (p524zj.e) r3
            r3.getClass()
            vj.o r4 = vj.d.f77903a
            uj.z r6 = r3.f87587c
            uj.z r3 = r3.f87586b
            boolean r3 = r4.d(r3, r6)
            if (r3 != 0) goto L1f9
        L214:
            zj.a r0 = new zj.a
            if (r7 == 0) goto L221
            Bi.m r1 = D1.c.m(r12)
            uj.H r1 = r1.o()
            goto L225
        L221:
            uj.z r1 = b(r12, r1)
        L225:
            uj.z r12 = b(r12, r5)
            r0.<init>(r1, r12)
            return r0
        L22d:
            zj.a r0 = new zj.a
            r0.<init>(r12, r12)
            return r0
    }

    public static final p426uj.AbstractC6333z b(p426uj.AbstractC6333z r7, java.util.ArrayList r8) {
            java.util.List r0 = r7.y()
            r0.size()
            r8.size()
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r8, r1)
            r0.<init>(r1)
            java.util.Iterator r8 = r8.iterator()
        L19:
            boolean r1 = r8.hasNext()
            r2 = 0
            if (r1 == 0) goto L9b
            java.lang.Object r1 = r8.next()
            zj.e r1 = (p524zj.e) r1
            r1.getClass()
            vj.o r3 = vj.d.f77903a
            uj.z r4 = r1.f87586b
            uj.z r5 = r1.f87587c
            r3.d(r4, r5)
            boolean r3 = kotlin.jvm.internal.l.c(r4, r5)
            if (r3 != 0) goto L91
            Ei.g0 r1 = r1.f87585a
            uj.p0 r3 = r1.B()
            uj.p0 r6 = p426uj.p0.IN_VARIANCE
            if (r3 != r6) goto L43
            goto L91
        L43:
            boolean r3 = Bi.m.F(r4)
            if (r3 == 0) goto L5f
            uj.p0 r3 = r1.B()
            if (r3 == r6) goto L5f
            uj.f0 r2 = new uj.f0
            uj.p0 r3 = p426uj.p0.OUT_VARIANCE
            uj.p0 r1 = r1.B()
            if (r3 != r1) goto L5b
            uj.p0 r3 = p426uj.p0.INVARIANT
        L5b:
            r2.<init>(r5, r3)
            goto L96
        L5f:
            if (r5 == 0) goto L8b
            boolean r2 = Bi.m.y(r5)
            if (r2 == 0) goto L7b
            boolean r2 = r5.I0()
            if (r2 == 0) goto L7b
            uj.f0 r2 = new uj.f0
            uj.p0 r1 = r1.B()
            if (r6 != r1) goto L77
            uj.p0 r6 = p426uj.p0.INVARIANT
        L77:
            r2.<init>(r4, r6)
            goto L96
        L7b:
            uj.f0 r2 = new uj.f0
            uj.p0 r3 = p426uj.p0.OUT_VARIANCE
            uj.p0 r1 = r1.B()
            if (r3 != r1) goto L87
            uj.p0 r3 = p426uj.p0.INVARIANT
        L87:
            r2.<init>(r5, r3)
            goto L96
        L8b:
            r7 = 140(0x8c, float:1.96E-43)
            Bi.m.a(r7)
            throw r2
        L91:
            uj.f0 r2 = new uj.f0
            r2.<init>(r4)
        L96:
            r0.add(r2)
            goto L19
        L9b:
            r8 = 6
            uj.z r7 = p426uj.i0.c(r7, r0, r2, r8)
            return r7
    }
}
