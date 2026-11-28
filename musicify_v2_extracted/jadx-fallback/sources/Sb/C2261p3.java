package Sb;

/* JADX INFO: renamed from: Sb.p3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2261p3 {
    public static final void a(O0.i r30, java.lang.String r31, p003a0.g r32, long r33, long r35, p506z0.InterfaceC6988n r37, int r38) {
            r0 = r31
            java.lang.String r1 = "text"
            kotlin.jvm.internal.l.g(r0, r1)
            r1 = 476775627(0x1c6b04cb, float:7.776117E-22)
            r2 = r37
            z0.q r1 = r2.i(r1)
            r2 = r38 | 6
            boolean r3 = r1.O(r0)
            if (r3 == 0) goto L1b
            r3 = 32
            goto L1d
        L1b:
            r3 = 16
        L1d:
            r2 = r2 | r3
            r2 = r2 | 9344(0x2480, float:1.3094E-41)
            r3 = r2 & 9363(0x2493, float:1.312E-41)
            r4 = 9362(0x2492, float:1.3119E-41)
            if (r3 != r4) goto L3c
            boolean r3 = r1.j()
            if (r3 != 0) goto L2d
            goto L3c
        L2d:
            r1.I()
            r3 = r32
            r4 = r33
            r6 = r35
            r21 = r1
            r1 = r30
            goto Ld6
        L3c:
            r1.z0()
            r3 = r38 & 1
            r4 = -65409(0xffffffffffff007f, float:NaN)
            if (r3 == 0) goto L5b
            boolean r3 = r1.g0()
            if (r3 == 0) goto L4d
            goto L5b
        L4d:
            r1.I()
            r2 = r2 & r4
            r3 = r32
            r4 = r33
            r9 = r35
            r6 = r2
            r2 = r30
            goto L7e
        L5b:
            O0.i$a r3 = O0.i.a.f14365a
            z0.E1 r5 = Rb.n.f17011f
            java.lang.Object r5 = r1.y(r5)
            bc.f r5 = (p036bc.f) r5
            a0.g r5 = r5.f35686k
            z0.E1 r6 = Rb.n.f17009d
            java.lang.Object r7 = r1.y(r6)
            bc.a r7 = (p036bc.a) r7
            long r7 = r7.f35623J
            java.lang.Object r6 = r1.y(r6)
            bc.a r6 = (p036bc.a) r6
            long r9 = r6.l
            r2 = r2 & r4
            r6 = r2
            r2 = r3
            r3 = r5
            r4 = r7
        L7e:
            r1.Z()
            O0.i r7 = K.C1565w.b(r2, r4, r3)
            float r8 = Sb.C2268q3.f20408a
            r11 = 0
            r12 = 2
            O0.i r7 = S.O0.h(r7, r8, r11, r12)
            z0.E1 r8 = Rb.n.f17010e
            java.lang.Object r8 = r1.y(r8)
            bc.g r8 = (p036bc.g) r8
            g8.a r8 = r8.f35690C
            z1.X r20 = r8.d(r1)
            int r6 = r6 >> 3
            r22 = r6 & 14
            r18 = 0
            r19 = 0
            r11 = r4
            r4 = 0
            r6 = 0
            r21 = r1
            r1 = r7
            r7 = 0
            r8 = 0
            r13 = r2
            r14 = r3
            r2 = r9
            r9 = 0
            r15 = r11
            r11 = 0
            r12 = 0
            r17 = r13
            r23 = r14
            r13 = 0
            r24 = r15
            r15 = 0
            r16 = 0
            r26 = r17
            r17 = 1
            r27 = r23
            r23 = 24576(0x6000, float:3.4438E-41)
            r28 = r24
            r24 = 114680(0x1bff8, float:1.60701E-40)
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r6 = r2
            r1 = r26
            r3 = r27
            r4 = r28
        Ld6:
            z0.S0 r9 = r21.a0()
            if (r9 == 0) goto Le7
            Sb.o3 r0 = new Sb.o3
            r2 = r31
            r8 = r38
            r0.<init>(r1, r2, r3, r4, r6, r8)
            r9.f85921d = r0
        Le7:
            return
    }
}
