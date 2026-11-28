package p507z1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V {
    public static void a(V0.InterfaceC2557x r11, p507z1.Q r12) {
            boolean r0 = r12.d()
            z1.P r1 = r12.f86313a
            if (r0 == 0) goto L11
            r0 = 3
            int r2 = r1.f86308f
            if (r2 != r0) goto Le
            goto L11
        Le:
            r0 = 1
        Lf:
            r2 = r0
            goto L13
        L11:
            r0 = 0
            goto Lf
        L13:
            if (r2 == 0) goto L40
            long r3 = r12.f86315c
            r0 = 32
            long r5 = r3 >> r0
            int r5 = (int) r5
            float r5 = (float) r5
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r6
            int r3 = (int) r3
            float r3 = (float) r3
            int r4 = java.lang.Float.floatToRawIntBits(r5)
            long r4 = (long) r4
            int r3 = java.lang.Float.floatToRawIntBits(r3)
            long r8 = (long) r3
            long r3 = r4 << r0
            long r5 = r8 & r6
            long r3 = r3 | r5
            r5 = 0
            U0.d r0 = L0.a.e(r5, r3)
            r11.save()
            r11.r(r0)
        L40:
            z1.X r0 = r1.f86304b
            z1.L r0 = r0.f86331a
            K1.i r1 = r0.f86292m
            K1.k r3 = r0.f86281a
            if (r1 != 0) goto L4c
            K1.i r1 = K1.i.f9875b
        L4c:
            r9 = r1
            V0.e0 r1 = r0.f86293n
            if (r1 != 0) goto L53
            V0.e0 r1 = V0.e0.f23245d
        L53:
            r8 = r1
            X0.f r0 = r0.f86295p
            if (r0 != 0) goto L5a
            X0.i r0 = X0.i.f25382a
        L5a:
            r10 = r0
            V0.v r6 = r3.d()     // Catch: java.lang.Throwable -> L91
            K1.k$a r0 = K1.k.a.f9880a
            z1.s r4 = r12.f86314b
            if (r6 == 0) goto L7c
            if (r3 == r0) goto L72
            float r12 = r3.getAlpha()     // Catch: java.lang.Throwable -> L6e
        L6b:
            r5 = r11
            r7 = r12
            goto L75
        L6e:
            r0 = move-exception
            r12 = r0
            r5 = r11
            goto L94
        L72:
            r12 = 1065353216(0x3f800000, float:1.0)
            goto L6b
        L75:
            p507z1.C7030s.j(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L79
            goto L8b
        L79:
            r0 = move-exception
        L7a:
            r12 = r0
            goto L94
        L7c:
            r5 = r11
            if (r3 == r0) goto L85
            long r11 = r3.a()     // Catch: java.lang.Throwable -> L79
        L83:
            r6 = r11
            goto L88
        L85:
            long r11 = V0.C2558y.f23304b     // Catch: java.lang.Throwable -> L79
            goto L83
        L88:
            p507z1.C7030s.i(r4, r5, r6, r8, r9, r10)     // Catch: java.lang.Throwable -> L79
        L8b:
            if (r2 == 0) goto L90
            r5.g()
        L90:
            return
        L91:
            r0 = move-exception
            r5 = r11
            goto L7a
        L94:
            if (r2 == 0) goto L99
            r5.g()
        L99:
            throw r12
    }
}
