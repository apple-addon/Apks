package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class I5 {
    public static final void a(O0.i r22, float r23, long r24, long r26, float r28, float r29, Sb.A5 r30, H0.h r31, H0.h r32, H0.h r33, p506z0.InterfaceC6988n r34, int r35) {
            r1 = r22
            r2 = r23
            r3 = r24
            r7 = r28
            r9 = r30
            r10 = r31
            r11 = r32
            r12 = r33
            r13 = r35
            r5 = -467430242(0xffffffffe423949e, float:-1.2070113E22)
            r6 = r34
            z0.q r5 = r6.i(r5)
            r6 = r13 & 6
            if (r6 != 0) goto L2a
            boolean r6 = r5.O(r1)
            if (r6 == 0) goto L27
            r6 = 4
            goto L28
        L27:
            r6 = 2
        L28:
            r6 = r6 | r13
            goto L2b
        L2a:
            r6 = r13
        L2b:
            r14 = r13 & 48
            if (r14 != 0) goto L3b
            boolean r14 = r5.d(r2)
            if (r14 == 0) goto L38
            r14 = 32
            goto L3a
        L38:
            r14 = 16
        L3a:
            r6 = r6 | r14
        L3b:
            r14 = r13 & 384(0x180, float:5.38E-43)
            if (r14 != 0) goto L4b
            boolean r14 = r5.f(r3)
            if (r14 == 0) goto L48
            r14 = 256(0x100, float:3.59E-43)
            goto L4a
        L48:
            r14 = 128(0x80, float:1.8E-43)
        L4a:
            r6 = r6 | r14
        L4b:
            r14 = r13 & 3072(0xc00, float:4.305E-42)
            r0 = r26
            r21 = 1
            if (r14 != 0) goto L5f
            boolean r14 = r5.f(r0)
            if (r14 == 0) goto L5c
            r14 = 2048(0x800, float:2.87E-42)
            goto L5e
        L5c:
            r14 = 1024(0x400, float:1.435E-42)
        L5e:
            r6 = r6 | r14
        L5f:
            r14 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r14 != 0) goto L6f
            boolean r14 = r5.d(r7)
            if (r14 == 0) goto L6c
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L6e
        L6c:
            r14 = 8192(0x2000, float:1.148E-41)
        L6e:
            r6 = r6 | r14
        L6f:
            r14 = 196608(0x30000, float:2.75506E-40)
            r6 = r6 | r14
            r14 = 1572864(0x180000, float:2.204052E-39)
            r14 = r14 & r13
            if (r14 != 0) goto L83
            boolean r14 = r5.O(r9)
            if (r14 == 0) goto L80
            r14 = 1048576(0x100000, float:1.469368E-39)
            goto L82
        L80:
            r14 = 524288(0x80000, float:7.34684E-40)
        L82:
            r6 = r6 | r14
        L83:
            r14 = 12582912(0xc00000, float:1.7632415E-38)
            r14 = r14 & r13
            if (r14 != 0) goto L94
            boolean r14 = r5.C(r10)
            if (r14 == 0) goto L91
            r14 = 8388608(0x800000, float:1.1754944E-38)
            goto L93
        L91:
            r14 = 4194304(0x400000, float:5.877472E-39)
        L93:
            r6 = r6 | r14
        L94:
            r14 = 100663296(0x6000000, float:2.4074124E-35)
            r14 = r14 & r13
            if (r14 != 0) goto La5
            boolean r14 = r5.C(r11)
            if (r14 == 0) goto La2
            r14 = 67108864(0x4000000, float:1.5046328E-36)
            goto La4
        La2:
            r14 = 33554432(0x2000000, float:9.403955E-38)
        La4:
            r6 = r6 | r14
        La5:
            r14 = 805306368(0x30000000, float:4.656613E-10)
            r14 = r14 & r13
            if (r14 != 0) goto Lb6
            boolean r14 = r5.C(r12)
            if (r14 == 0) goto Lb3
            r14 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lb5
        Lb3:
            r14 = 268435456(0x10000000, float:2.524355E-29)
        Lb5:
            r6 = r6 | r14
        Lb6:
            r14 = 306783379(0x12492493, float:6.34695E-28)
            r14 = r14 & r6
            r15 = 306783378(0x12492492, float:6.3469493E-28)
            if (r14 != r15) goto Lce
            boolean r14 = r5.j()
            if (r14 != 0) goto Lc6
            goto Lce
        Lc6:
            r5.I()
            r8 = r29
            r0 = r5
            goto L2e7
        Lce:
            r5.z0()
            r14 = r13 & 1
            if (r14 == 0) goto Le2
            boolean r14 = r5.g0()
            if (r14 == 0) goto Ldc
            goto Le2
        Ldc:
            r5.I()
            r15 = r29
            goto Le5
        Le2:
            float r14 = p493y7.G.f84915i
            r15 = r14
        Le5:
            r5.Z()
            z0.E1 r14 = Rb.n.f17008c
            java.lang.Object r14 = r5.y(r14)
            bc.l r14 = (p036bc.l) r14
            float r14 = r14.f35817b
            r8 = 1065353216(0x3f800000, float:1.0)
            r0 = r22
            O0.i r1 = S.C2062f1.e(r0, r8)
            r8 = 0
            r0 = 2
            O0.i r0 = S.C2062f1.h(r1, r2, r8, r0)
            r1 = 778323550(0x2e64465e, float:5.1903697E-11)
            r5.P(r1)
            r1 = r6 & 896(0x380, float:1.256E-42)
            r8 = 256(0x100, float:3.59E-43)
            if (r1 != r8) goto L10f
            r1 = r21
            goto L110
        L10f:
            r1 = 0
        L110:
            java.lang.Object r8 = r5.A()
            r34 = r1
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r34 != 0) goto L11c
            if (r8 != r1) goto L124
        L11c:
            Sb.C5 r8 = new Sb.C5
            r8.<init>(r3)
            r5.t(r8)
        L124:
            oi.l r8 = (p308oi.l) r8
            r2 = 0
            r5.Y(r2)
            O0.i r0 = S0.l.a(r0, r8)
            r2 = 778355401(0x2e64c2c9, float:5.2014202E-11)
            r5.P(r2)
            boolean r2 = r5.d(r14)
            r8 = 3670016(0x380000, float:5.142788E-39)
            r8 = r8 & r6
            r34 = r2
            r2 = 1048576(0x100000, float:1.469368E-39)
            if (r8 != r2) goto L144
            r2 = r21
            goto L145
        L144:
            r2 = 0
        L145:
            r2 = r34 | r2
            r8 = 458752(0x70000, float:6.42848E-40)
            r8 = r8 & r6
            r34 = r2
            r2 = 131072(0x20000, float:1.83671E-40)
            if (r8 != r2) goto L153
            r2 = r21
            goto L154
        L153:
            r2 = 0
        L154:
            r2 = r34 | r2
            java.lang.Object r8 = r5.A()
            if (r2 != 0) goto L15e
            if (r8 != r1) goto L166
        L15e:
            Sb.H5 r8 = new Sb.H5
            r8.<init>(r14, r9, r15)
            r5.t(r8)
        L166:
            m1.a0 r8 = (p252m1.InterfaceC5434a0) r8
            r2 = 0
            r5.Y(r2)
            long r1 = r5.f86140T
            int r1 = java.lang.Long.hashCode(r1)
            z0.J0 r2 = r5.T()
            O0.i r0 = O0.h.c(r0, r5)
            o1.g$a r14 = p291o1.InterfaceC5563g.f66765I
            r14.getClass()
            o1.E$a r14 = p291o1.InterfaceC5563g.a.f66767b
            r5.G()
            r34 = r1
            boolean r1 = r5.f86139S
            if (r1 == 0) goto L18e
            r5.H(r14)
            goto L191
        L18e:
            r5.r()
        L191:
            o1.g$a$c r1 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r1, r5)
            o1.g$a$e r8 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r8, r5)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r34)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r2, r3)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r2)
            o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r4, r5)
            O0.i$a r0 = O0.i.a.f14365a
            r34 = r6
            Sb.L5 r6 = Sb.L5.Leading
            O0.i r6 = p252m1.D.b(r0, r6)
            r13 = r21
            r9 = 0
            O0.i r6 = S.O0.h(r6, r9, r7, r13)
            O0.e r9 = O0.c.a.f14339a
            r16 = r15
            r13 = 0
            m1.a0 r15 = S.C2076l.d(r9, r13)
            long r12 = r5.f86140T
            int r12 = java.lang.Long.hashCode(r12)
            z0.J0 r13 = r5.T()
            O0.i r6 = O0.h.c(r6, r5)
            r5.G()
            boolean r11 = r5.f86139S
            if (r11 == 0) goto L1e1
            r5.H(r14)
            goto L1e4
        L1e1:
            r5.r()
        L1e4:
            p506z0.H1.c(r15, r1, r5)
            p506z0.H1.c(r13, r8, r5)
            J3.C1366x.f(r12, r5, r3, r5, r2)
            p506z0.H1.c(r6, r4, r5)
            r6 = 1307467143(0x4dee5d87, float:4.9988835E8)
            r5.P(r6)
            if (r10 != 0) goto L1fa
        L1f8:
            r13 = 0
            goto L208
        L1fa:
            int r6 = r34 >> 21
            r6 = r6 & 14
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r10.invoke(r5, r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            goto L1f8
        L208:
            r5.Y(r13)
            r6 = 1
            r5.Y(r6)
            Sb.L5 r11 = Sb.L5.Main
            O0.i r11 = p252m1.D.b(r0, r11)
            r12 = 0
            O0.i r11 = S.O0.h(r11, r12, r7, r6)
            m1.a0 r6 = S.C2076l.d(r9, r13)
            long r12 = r5.f86140T
            int r12 = java.lang.Long.hashCode(r12)
            z0.J0 r13 = r5.T()
            O0.i r11 = O0.h.c(r11, r5)
            r5.G()
            boolean r15 = r5.f86139S
            if (r15 == 0) goto L237
            r5.H(r14)
            goto L23a
        L237:
            r5.r()
        L23a:
            p506z0.H1.c(r6, r1, r5)
            p506z0.H1.c(r13, r8, r5)
            J3.C1366x.f(r12, r5, r3, r5, r2)
            p506z0.H1.c(r11, r4, r5)
            r6 = 1307471783(0x4dee6fa7, float:5.0003683E8)
            r5.P(r6)
            if (r32 != 0) goto L252
            r11 = r32
        L250:
            r13 = 0
            goto L262
        L252:
            int r6 = r34 >> 24
            r6 = r6 & 14
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r11 = r32
            r11.invoke(r5, r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            goto L250
        L262:
            r5.Y(r13)
            r6 = 1
            r5.Y(r6)
            Sb.L5 r12 = Sb.L5.Trailing
            O0.i r12 = p252m1.D.b(r0, r12)
            r15 = 0
            O0.i r12 = S.O0.h(r12, r15, r7, r6)
            m1.a0 r6 = S.C2076l.d(r9, r13)
            long r9 = r5.f86140T
            int r9 = java.lang.Long.hashCode(r9)
            z0.J0 r10 = r5.T()
            O0.i r12 = O0.h.c(r12, r5)
            r5.G()
            boolean r13 = r5.f86139S
            if (r13 == 0) goto L291
            r5.H(r14)
            goto L294
        L291:
            r5.r()
        L294:
            p506z0.H1.c(r6, r1, r5)
            p506z0.H1.c(r10, r8, r5)
            J3.C1366x.f(r9, r5, r3, r5, r2)
            p506z0.H1.c(r12, r4, r5)
            r1 = 1307476679(0x4dee82c7, float:5.001935E8)
            r5.P(r1)
            if (r33 != 0) goto L2ac
            r12 = r33
        L2aa:
            r13 = 0
            goto L2bc
        L2ac:
            int r1 = r34 >> 27
            r1 = r1 & 14
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r12 = r33
            r12.invoke(r5, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            goto L2aa
        L2bc:
            r5.Y(r13)
            r6 = 1
            r5.Y(r6)
            Sb.L5 r1 = Sb.L5.Divider
            O0.i r14 = p252m1.D.b(r0, r1)
            int r0 = r34 >> 12
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | 6
            int r1 = r34 >> 3
            r1 = r1 & 896(0x380, float:1.256E-42)
            r19 = r0 | r1
            r20 = 0
            r18 = r5
            r15 = r16
            r16 = r26
            p446w0.C1.a(r14, r15, r16, r18, r19, r20)
            r0 = r18
            r6 = 1
            r0.Y(r6)
            r8 = r15
        L2e7:
            z0.S0 r14 = r0.a0()
            if (r14 == 0) goto L302
            Sb.D5 r0 = new Sb.D5
            r1 = r22
            r2 = r23
            r3 = r24
            r5 = r26
            r9 = r30
            r10 = r31
            r13 = r35
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r11, r12, r13)
            r14.f85921d = r0
        L302:
            return
    }
}
