package p268mh;

/* JADX INFO: renamed from: mh.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5507d {
    public static final Y0.e a(X0.c r2, p268mh.C5514k r3, float r4, long r5, long r7) {
            java.lang.String r0 = "node"
            kotlin.jvm.internal.l.g(r3, r0)
            long r5 = U0.f.f(r5, r4)
            long r5 = O1.m.a(r5)
            r0 = 32
            long r0 = r5 >> r0
            int r0 = (int) r0
            if (r0 <= 0) goto L33
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r5
            int r0 = (int) r0
            if (r0 > 0) goto L1e
            goto L33
        L1e:
            z0.E1 r0 = p312p1.C5675o0.f67965g
            java.lang.Object r0 = p291o1.C5567i.a(r3, r0)
            V0.I r0 = (V0.I) r0
            Y0.e r0 = r0.c()
            mh.c r1 = new mh.c
            r1.<init>(r3, r4, r7)
            r2.h1(r5, r0, r1)
            return r0
        L33:
            r2 = 0
            return r2
    }

    public static final void b(X0.e r17, long r18, long r20, boolean r22, p308oi.l<? super X0.e, kotlin.Unit> r23) {
            r1 = r17
            r2 = r18
            r0 = r23
            java.lang.String r4 = "$this$drawScaledContent"
            kotlin.jvm.internal.l.g(r1, r4)
            long r4 = r1.c()
            r6 = 32
            long r4 = r4 >> r6
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            long r7 = r20 >> r6
            int r5 = (int) r7
            float r5 = java.lang.Float.intBitsToFloat(r5)
            float r4 = r4 / r5
            long r7 = r1.c()
            r9 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r9
            int r5 = (int) r7
            float r5 = java.lang.Float.intBitsToFloat(r5)
            long r7 = r20 & r9
            int r7 = (int) r7
            float r7 = java.lang.Float.intBitsToFloat(r7)
            float r5 = r5 / r7
            float r4 = java.lang.Math.max(r4, r5)
            long r7 = r1.c()
            long r7 = r7 >> r6
            int r5 = (int) r7
            float r14 = java.lang.Float.intBitsToFloat(r5)
            long r7 = r1.c()
            long r7 = r7 & r9
            int r5 = (int) r7
            float r15 = java.lang.Float.intBitsToFloat(r5)
            X0.a$b r5 = r1.E1()
            long r7 = r5.d()
            V0.x r11 = r5.a()
            r11.save()
            X0.b r11 = r5.f25374a     // Catch: java.lang.Throwable -> L69
            if (r22 == 0) goto L6c
            r13 = 0
            r16 = 1
            r12 = 0
            r11.g(r12, r13, r14, r15, r16)     // Catch: java.lang.Throwable -> L69
            goto L6c
        L69:
            r0 = move-exception
            goto L11a
        L6c:
            r11 = 9187343241974906880(0x7f8000007f800000, double:1.404448428688076E306)
            long r13 = r2 & r11
            long r11 = r11 ^ r13
            r13 = 4294967297(0x100000001, double:2.1219957915E-314)
            long r11 = r11 - r13
            r13 = -9223372034707292160(0x8000000080000000, double:-1.0609978955E-314)
            long r11 = r11 & r13
            r13 = 0
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 != 0) goto Le9
            boolean r11 = U0.c.b(r2, r13)     // Catch: java.lang.Throwable -> L69
            if (r11 != 0) goto Le9
            long r11 = r2 >> r6
            int r6 = (int) r11     // Catch: java.lang.Throwable -> L69
            float r6 = java.lang.Float.intBitsToFloat(r6)     // Catch: java.lang.Throwable -> L69
            long r2 = r2 & r9
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L69
            float r2 = java.lang.Float.intBitsToFloat(r2)     // Catch: java.lang.Throwable -> L69
            X0.a$b r3 = r1.E1()     // Catch: java.lang.Throwable -> L69
            X0.b r3 = r3.f25374a     // Catch: java.lang.Throwable -> L69
            r3.a(r6, r2)     // Catch: java.lang.Throwable -> L69
            X0.a$b r3 = r1.E1()     // Catch: java.lang.Throwable -> Lcf
            long r9 = r3.d()     // Catch: java.lang.Throwable -> Lcf
            V0.x r11 = r3.a()     // Catch: java.lang.Throwable -> Lcf
            r11.save()     // Catch: java.lang.Throwable -> Lcf
            X0.b r11 = r3.f25374a     // Catch: java.lang.Throwable -> Ld1
            r11.b(r4, r4, r13)     // Catch: java.lang.Throwable -> Ld1
            r0.invoke(r1)     // Catch: java.lang.Throwable -> Ld1
            V0.x r0 = r3.a()     // Catch: java.lang.Throwable -> Lcf
            r0.g()     // Catch: java.lang.Throwable -> Lcf
            r3.h(r9)     // Catch: java.lang.Throwable -> Lcf
            X0.a$b r0 = r1.E1()     // Catch: java.lang.Throwable -> L69
            X0.b r0 = r0.f25374a     // Catch: java.lang.Throwable -> L69
            float r1 = -r6
            float r2 = -r2
            r0.a(r1, r2)     // Catch: java.lang.Throwable -> L69
            goto L10a
        Lcf:
            r0 = move-exception
            goto Ldd
        Ld1:
            r0 = move-exception
            V0.x r4 = r3.a()     // Catch: java.lang.Throwable -> Lcf
            r4.g()     // Catch: java.lang.Throwable -> Lcf
            r3.h(r9)     // Catch: java.lang.Throwable -> Lcf
            throw r0     // Catch: java.lang.Throwable -> Lcf
        Ldd:
            X0.a$b r1 = r1.E1()     // Catch: java.lang.Throwable -> L69
            X0.b r1 = r1.f25374a     // Catch: java.lang.Throwable -> L69
            float r3 = -r6
            float r2 = -r2
            r1.a(r3, r2)     // Catch: java.lang.Throwable -> L69
            throw r0     // Catch: java.lang.Throwable -> L69
        Le9:
            X0.a$b r2 = r1.E1()     // Catch: java.lang.Throwable -> L69
            long r9 = r2.d()     // Catch: java.lang.Throwable -> L69
            V0.x r3 = r2.a()     // Catch: java.lang.Throwable -> L69
            r3.save()     // Catch: java.lang.Throwable -> L69
            X0.b r3 = r2.f25374a     // Catch: java.lang.Throwable -> L10e
            r3.b(r4, r4, r13)     // Catch: java.lang.Throwable -> L10e
            r0.invoke(r1)     // Catch: java.lang.Throwable -> L10e
            V0.x r0 = r2.a()     // Catch: java.lang.Throwable -> L69
            r0.g()     // Catch: java.lang.Throwable -> L69
            r2.h(r9)     // Catch: java.lang.Throwable -> L69
        L10a:
            H.C1151a.i(r5, r7)
            return
        L10e:
            r0 = move-exception
            V0.x r1 = r2.a()     // Catch: java.lang.Throwable -> L69
            r1.g()     // Catch: java.lang.Throwable -> L69
            r2.h(r9)     // Catch: java.lang.Throwable -> L69
            throw r0     // Catch: java.lang.Throwable -> L69
        L11a:
            H.C1151a.i(r5, r7)
            throw r0
    }

    public static final void c(X0.e r12, p268mh.z r13, p291o1.InterfaceC5565h r14, long r15, long r17, V0.AbstractC2555v r19) {
            java.lang.String r0 = "$this$drawScrim"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "tint"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "node"
            kotlin.jvm.internal.l.g(r14, r0)
            V0.v r2 = r13.f65623c
            if (r2 == 0) goto L34
            if (r19 == 0) goto L23
            mh.b r0 = new mh.b
            r1 = r12
            r4 = r13
            r2 = r15
            r5 = r19
            r0.<init>(r1, r2, r4, r5)
            p133g1.c.m(r14, r0)
            return
        L23:
            long r5 = r12.c()
            r9 = 0
            int r10 = r13.f65622b
            r7 = 0
            r8 = 0
            r11 = 56
            r1 = r12
            r3 = r15
            X0.e.J1(r1, r2, r3, r5, r7, r8, r9, r10, r11)
            return
        L34:
            if (r19 == 0) goto L4f
            long r5 = r12.c()
            V0.r r9 = new V0.r
            long r0 = r13.f65621a
            r2 = 5
            r9.<init>(r0, r2)
            r8 = 0
            r10 = 0
            r7 = 0
            r11 = 88
            r1 = r12
            r3 = r15
            r2 = r19
            X0.e.J1(r1, r2, r3, r5, r7, r8, r9, r10, r11)
            return
        L4f:
            r8 = 0
            int r9 = r13.f65622b
            long r2 = r13.f65621a
            r4 = 0
            r10 = 58
            r1 = r12
            r6 = r17
            X0.e.u1(r1, r2, r4, r6, r8, r9, r10)
            return
    }
}
