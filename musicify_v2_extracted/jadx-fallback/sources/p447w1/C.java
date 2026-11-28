package p447w1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final U0.d f80049a = null;

    static {
            U0.d r0 = new U0.d
            r1 = 0
            r2 = 1092616192(0x41200000, float:10.0)
            r0.<init>(r1, r1, r2, r2)
            p447w1.C.f80049a = r0
            return
    }

    public static final F.B a(p447w1.B r7, p308oi.l r8) {
            java.lang.String r0 = "getAllUncoveredSemanticsNodesToIntObjectMap"
            android.os.Trace.beginSection(r0)
            w1.y r2 = r7.a()     // Catch: java.lang.Throwable -> L48
            o1.E r7 = r2.f80188c
            boolean r0 = r7.h()     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L3d
            boolean r7 = r7.b()     // Catch: java.lang.Throwable -> L48
            if (r7 != 0) goto L18
            goto L3d
        L18:
            F.B r3 = new F.B     // Catch: java.lang.Throwable -> L48
            r7 = 48
            r3.<init>(r7)     // Catch: java.lang.Throwable -> L48
            w1.o r1 = new w1.o     // Catch: java.lang.Throwable -> L48
            r1.<init>()     // Catch: java.lang.Throwable -> L48
            U0.d r7 = r2.g()     // Catch: java.lang.Throwable -> L48
            O1.k r7 = C3.C0984b.l(r7)     // Catch: java.lang.Throwable -> L48
            r1.b(r7)     // Catch: java.lang.Throwable -> L48
            w1.o r6 = new w1.o     // Catch: java.lang.Throwable -> L48
            r6.<init>()     // Catch: java.lang.Throwable -> L48
            r5 = r2
            r4 = r8
            b(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L48
            android.os.Trace.endSection()
            return r3
        L3d:
            java.lang.String r7 = "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.emptyIntObjectMap>"
            F.B r8 = F.C1104l.f3644a     // Catch: java.lang.Throwable -> L48
            kotlin.jvm.internal.l.e(r8, r7)     // Catch: java.lang.Throwable -> L48
            android.os.Trace.endSection()
            return r8
        L48:
            r0 = move-exception
            r7 = r0
            android.os.Trace.endSection()
            throw r7
    }

    public static final void b(p447w1.C6560o r10, p447w1.y r11, F.B r12, p308oi.l r13, p447w1.y r14, p447w1.C6560o r15) {
            o1.E r0 = r14.f80188c
            boolean r0 = r0.h()
            r1 = 1
            r2 = 0
            o1.E r3 = r14.f80188c
            if (r0 == 0) goto L16
            boolean r0 = r3.b()
            if (r0 != 0) goto L13
            goto L16
        L13:
            r0 = r2
        L14:
            r4 = r10
            goto L18
        L16:
            r0 = r1
            goto L14
        L18:
            android.graphics.Region r10 = r4.f80149a
            boolean r5 = r10.isEmpty()
            int r6 = r11.f80192g
            int r7 = r14.f80192g
            if (r5 == 0) goto L26
            if (r7 != r6) goto L112
        L26:
            if (r0 == 0) goto L2e
            boolean r0 = r14.f80190e
            if (r0 != 0) goto L2e
            goto L112
        L2e:
            o1.G0 r0 = r14.f()
            if (r0 != 0) goto L3d
            o1.b0 r0 = r3.f66494i0
            o1.v r0 = r0.f66677c
            U0.d r0 = r0.a2()
            goto L6e
        L3d:
            O0.i$c r0 = r0.g()
            w1.K<w1.a<oi.a<java.lang.Boolean>>> r3 = p447w1.C6561p.f80154b
            w1.q r5 = r14.f80189d
            java.lang.Object r3 = p447w1.r.a(r5, r3)
            if (r3 == 0) goto L4c
            r2 = r1
        L4c:
            O0.i$c r3 = r0.f14367a
            boolean r3 = r3.f14366H
            if (r3 != 0) goto L55
            U0.d r0 = U0.d.f21744e
            goto L6e
        L55:
            r3 = 8
            if (r2 != 0) goto L66
            o1.d0 r0 = p291o1.C5571k.e(r0, r3)
            m1.A r2 = Gj.C1149a.m(r0)
            U0.d r0 = r2.N(r0, r1)
            goto L6e
        L66:
            o1.d0 r0 = p291o1.C5571k.e(r0, r3)
            U0.d r0 = r0.a2()
        L6e:
            O1.k r0 = C3.C0984b.l(r0)
            r15.b(r0)
            r2 = -1
            if (r7 != r6) goto L79
            r7 = r2
        L79:
            android.graphics.Region r3 = r15.f80149a
            android.graphics.Region$Op r5 = android.graphics.Region.Op.INTERSECT
            boolean r3 = r3.op(r10, r5)
            if (r3 == 0) goto Lda
            w1.A r3 = new w1.A
            O1.k r5 = r15.a()
            r3.<init>(r14, r5)
            r12.i(r7, r3)
            r3 = 4
            java.util.List r3 = p447w1.y.j(r3, r14)
            int r5 = r3.size()
            int r5 = r5 - r1
            r1 = r5
        L9a:
            if (r2 >= r1) goto Lc6
            java.lang.Object r5 = r3.get(r1)
            java.lang.Object r5 = r13.invoke(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto Lb1
            r5 = r11
            r6 = r12
            r7 = r13
            r9 = r15
            goto Lbf
        Lb1:
            java.lang.Object r5 = r3.get(r1)
            r8 = r5
            w1.y r8 = (p447w1.y) r8
            r5 = r11
            r6 = r12
            r7 = r13
            r9 = r15
            b(r4, r5, r6, r7, r8, r9)
        Lbf:
            int r1 = r1 + (-1)
            r11 = r5
            r12 = r6
            r13 = r7
            r15 = r9
            goto L9a
        Lc6:
            boolean r11 = d(r14)
            if (r11 == 0) goto L112
            android.graphics.Region$Op r15 = android.graphics.Region.Op.DIFFERENCE
            int r11 = r0.f14402a
            int r12 = r0.f14403b
            int r13 = r0.f14404c
            int r14 = r0.f14405d
            r10.op(r11, r12, r13, r14, r15)
            return
        Lda:
            r6 = r12
            r9 = r15
            boolean r10 = r14.f80190e
            if (r10 == 0) goto L104
            w1.y r10 = r14.l()
            if (r10 == 0) goto Lf5
            o1.E r11 = r10.f80188c
            if (r11 == 0) goto Lf5
            boolean r11 = r11.h()
            if (r11 != r1) goto Lf5
            U0.d r10 = r10.g()
            goto Lf7
        Lf5:
            U0.d r10 = p447w1.C.f80049a
        Lf7:
            w1.A r11 = new w1.A
            O1.k r10 = C3.C0984b.l(r10)
            r11.<init>(r14, r10)
            r6.i(r7, r11)
            return
        L104:
            if (r7 != r2) goto L112
            w1.A r10 = new w1.A
            O1.k r11 = r9.a()
            r10.<init>(r14, r11)
            r6.i(r7, r10)
        L112:
            return
    }

    public static final boolean c(p447w1.y r3) {
            o1.d0 r0 = r3.d()
            r1 = 0
            if (r0 == 0) goto Lc
            boolean r0 = r0.D1()
            goto Ld
        Lc:
            r0 = r1
        Ld:
            if (r0 != 0) goto L29
            w1.K<java.util.List<java.lang.String>> r0 = p447w1.D.f80066a
            w1.K<kotlin.Unit> r0 = p447w1.D.f80080p
            w1.q r3 = r3.f80189d
            F.K<w1.K<?>, java.lang.Object> r2 = r3.f80178a
            boolean r0 = r2.b(r0)
            if (r0 != 0) goto L29
            w1.K<kotlin.Unit> r0 = p447w1.D.f80079o
            F.K<w1.K<?>, java.lang.Object> r3 = r3.f80178a
            boolean r3 = r3.b(r0)
            if (r3 == 0) goto L28
            goto L29
        L28:
            return r1
        L29:
            r3 = 1
            return r3
    }

    public static final boolean d(p447w1.y r14) {
            boolean r0 = c(r14)
            r1 = 0
            if (r0 != 0) goto L5b
            w1.q r14 = r14.f80189d
            boolean r0 = r14.f80180c
            if (r0 != 0) goto L59
            F.K<w1.K<?>, java.lang.Object> r14 = r14.f80178a
            java.lang.Object[] r0 = r14.f3548b
            java.lang.Object[] r2 = r14.f3549c
            long[] r14 = r14.f3547a
            int r3 = r14.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L5b
            r4 = r1
        L1b:
            r5 = r14[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L54
            int r7 = r4 - r3
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r1
        L35:
            if (r9 >= r7) goto L52
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L4e
            int r10 = r4 << 3
            int r10 = r10 + r9
            r11 = r0[r10]
            r10 = r2[r10]
            w1.K r11 = (p447w1.K) r11
            boolean r10 = r11.f80116c
            if (r10 == 0) goto L4e
            goto L59
        L4e:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L35
        L52:
            if (r7 != r8) goto L5b
        L54:
            if (r4 == r3) goto L5b
            int r4 = r4 + 1
            goto L1b
        L59:
            r14 = 1
            return r14
        L5b:
            return r1
    }
}
