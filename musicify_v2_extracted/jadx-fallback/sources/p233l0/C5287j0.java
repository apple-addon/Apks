package p233l0;

/* JADX INFO: renamed from: l0.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5287j0 {
    public static int a(p233l0.m1 r5, android.view.inputmethod.HandwritingGesture r6) {
            k0.e r0 = r5.f63325a
            b0.b1 r1 = r5.f63326b
            n0.c r2 = p270n0.c.MergeIfPossible
            k0.a r3 = r0.f61749b
            l0.n r3 = r3.a()
            r3.b()
            k0.a r3 = r0.f61749b
            r4 = 0
            r3.f61735g = r4
            r5.l(r3)
            r3 = 1
            p213k0.e.a(r0, r1, r3, r2)
            java.lang.String r6 = p233l0.O.a(r6)
            if (r6 != 0) goto L23
            r5 = 3
            return r5
        L23:
            r0 = 12
            r1 = 0
            p233l0.m1.h(r5, r6, r4, r1, r0)
            r5 = 5
            return r5
    }

    public static int b(android.view.inputmethod.HandwritingGesture r2, Ba.c0 r3) {
            java.lang.String r2 = p233l0.O.a(r2)
            if (r2 != 0) goto L8
            r2 = 3
            return r2
        L8:
            E1.b r0 = new E1.b
            r1 = 1
            r0.<init>(r2, r1)
            r3.invoke(r0)
            r2 = 5
            return r2
    }

    public static void c(p233l0.m1 r8, long r9, int r11) {
            boolean r0 = p507z1.W.d(r9)
            r1 = 1
            if (r0 == 0) goto L22
            k0.e r9 = r8.f63325a
            b0.b1 r10 = r8.f63326b
            n0.c r11 = p270n0.c.MergeIfPossible
            k0.a r0 = r9.f61749b
            l0.n r0 = r0.a()
            r0.b()
            k0.a r0 = r9.f61749b
            r2 = 0
            r0.f61735g = r2
            r8.l(r0)
            p213k0.e.a(r9, r10, r1, r11)
            return
        L22:
            long r9 = r8.e(r9)
            b0.b1 r0 = r8.f63326b
            n0.c r2 = p270n0.c.MergeIfPossible
            k0.e r8 = r8.f63325a
            k0.a r3 = r8.f61749b
            l0.n r3 = r3.a()
            r3.b()
            k0.a r3 = r8.f61749b
            r4 = 32
            long r4 = r9 >> r4
            int r4 = (int) r4
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r9 = r9 & r5
            int r9 = (int) r9
            if (r4 >= r9) goto L71
            l0.E0 r10 = r3.f61730b
            int r5 = r10.length()
            r6 = 0
            int r4 = p425ui.j.h(r4, r6, r5)
            int r10 = r10.length()
            int r9 = p425ui.j.h(r9, r6, r10)
            kotlin.Pair r10 = new kotlin.Pair
            k0.g r5 = new k0.g
            r5.<init>(r11)
            long r6 = Nj.C1727u0.d(r4, r9)
            z1.W r9 = new z1.W
            r9.<init>(r6)
            r10.<init>(r5, r9)
            r3.f61735g = r10
            p213k0.e.a(r8, r0, r1, r2)
            return
        L71:
            r3.getClass()
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Do not set reversed or empty range: "
            java.lang.String r11 = " > "
            java.lang.String r9 = J3.r.d(r4, r9, r10, r11)
            r8.<init>(r9)
            throw r8
    }

    public static void d(long r3, p507z1.C7015c r5, boolean r6, Ba.c0 r7) {
            r0 = 0
            if (r6 == 0) goto L7
            long r3 = p233l0.C5291l0.a(r3, r5)
        L7:
            E1.I r5 = new E1.I
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r6 = (int) r1
            r5.<init>(r6, r6)
            int r3 = p507z1.W.e(r3)
            E1.h r4 = new E1.h
            r4.<init>(r3, r0)
            r3 = 2
            E1.j[] r3 = new E1.InterfaceC1051j[r3]
            r3[r0] = r5
            r5 = 1
            r3[r5] = r4
            l0.k0 r4 = new l0.k0
            r4.<init>(r3)
            r7.invoke(r4)
            return
    }
}
