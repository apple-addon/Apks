package Sb;

/* JADX INFO: renamed from: Sb.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2258p0 {
    public static final void a(U.InterfaceC2404d r16, Sb.S0 r17, int r18, O0.i r19, H0.h r20, p506z0.InterfaceC6988n r21, int r22) {
            r1 = r16
            r2 = r17
            r3 = r18
            r5 = r20
            r6 = r22
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "dragDropState"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 1417707581(0x5480803d, float:4.4152584E12)
            r4 = r21
            z0.q r0 = r4.i(r0)
            r4 = r6 & 6
            if (r4 != 0) goto L2c
            boolean r4 = r0.O(r1)
            if (r4 == 0) goto L29
            r4 = 4
            goto L2a
        L29:
            r4 = 2
        L2a:
            r4 = r4 | r6
            goto L2d
        L2c:
            r4 = r6
        L2d:
            r7 = r6 & 48
            if (r7 != 0) goto L3d
            boolean r7 = r0.C(r2)
            if (r7 == 0) goto L3a
            r7 = 32
            goto L3c
        L3a:
            r7 = 16
        L3c:
            r4 = r4 | r7
        L3d:
            r7 = r6 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L4d
            boolean r7 = r0.e(r3)
            if (r7 == 0) goto L4a
            r7 = 256(0x100, float:3.59E-43)
            goto L4c
        L4a:
            r7 = 128(0x80, float:1.8E-43)
        L4c:
            r4 = r4 | r7
        L4d:
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            r7 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L5f
            boolean r7 = r0.C(r5)
            if (r7 == 0) goto L5c
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L5e
        L5c:
            r7 = 8192(0x2000, float:1.148E-41)
        L5e:
            r4 = r4 | r7
        L5f:
            r7 = r4 & 9363(0x2493, float:1.312E-41)
            r8 = 9362(0x2492, float:1.3119E-41)
            if (r7 != r8) goto L73
            boolean r7 = r0.j()
            if (r7 != 0) goto L6c
            goto L73
        L6c:
            r0.I()
            r4 = r19
            goto L166
        L73:
            O0.i$a r7 = O0.i.a.f14365a
            java.lang.Integer r8 = r2.a()
            r9 = 1
            r10 = 0
            if (r8 != 0) goto L7e
            goto L86
        L7e:
            int r8 = r8.intValue()
            if (r3 != r8) goto L86
            r8 = r9
            goto L87
        L86:
            r8 = r10
        L87:
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 == 0) goto Lbd
            r12 = -361636079(0xffffffffea71df11, float:-7.310113E25)
            r0.P(r12)
            O0.i r12 = com.apple.android.music.library3.X0.j(r7)
            r13 = 1096715509(0x415e8cf5, float:13.909413)
            r0.P(r13)
            boolean r13 = r0.C(r2)
            java.lang.Object r14 = r0.A()
            if (r13 != 0) goto La7
            if (r14 != r11) goto Lb0
        La7:
            Sb.j0 r14 = new Sb.j0
            r11 = 0
            r14.<init>(r2, r11)
            r0.t(r14)
        Lb0:
            oi.l r14 = (p308oi.l) r14
            r0.Y(r10)
            O0.i r11 = V0.L.a(r12, r14)
            r0.Y(r10)
            goto L10d
        Lbd:
            z0.C0 r12 = r2.f19783j
            java.lang.Object r12 = r12.getValue()
            java.lang.Integer r12 = (java.lang.Integer) r12
            if (r12 != 0) goto Lc8
            goto L100
        Lc8:
            int r12 = r12.intValue()
            if (r3 != r12) goto L100
            r12 = -361397813(0xffffffffea7581cb, float:-7.419994E25)
            r0.P(r12)
            O0.i r12 = com.apple.android.music.library3.X0.j(r7)
            r13 = 1096723195(0x415eaafb, float:13.916743)
            r0.P(r13)
            boolean r13 = r0.C(r2)
            java.lang.Object r14 = r0.A()
            if (r13 != 0) goto Lea
            if (r14 != r11) goto Lf3
        Lea:
            Sb.k0 r14 = new Sb.k0
            r11 = 0
            r14.<init>(r2, r11)
            r0.t(r14)
        Lf3:
            oi.l r14 = (p308oi.l) r14
            r0.Y(r10)
            O0.i r11 = V0.L.a(r12, r14)
            r0.Y(r10)
            goto L10d
        L100:
            r11 = -361212650(0xffffffffea785516, float:-7.5053853E25)
            r0.P(r11)
            r0.Y(r10)
            O0.i r11 = U.InterfaceC2404d.b(r1, r7)
        L10d:
            O0.e r12 = O0.c.a.f14339a
            m1.a0 r10 = S.C2076l.d(r12, r10)
            long r12 = r0.f86140T
            int r12 = java.lang.Long.hashCode(r12)
            z0.J0 r13 = r0.T()
            O0.i r11 = O0.h.c(r11, r0)
            o1.g$a r14 = p291o1.InterfaceC5563g.f66765I
            r14.getClass()
            o1.E$a r14 = p291o1.InterfaceC5563g.a.f66767b
            r0.G()
            boolean r15 = r0.f86139S
            if (r15 == 0) goto L133
            r0.H(r14)
            goto L136
        L133:
            r0.r()
        L136:
            o1.g$a$c r14 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r10, r14, r0)
            o1.g$a$e r10 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r13, r10, r0)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r12)
            o1.g$a$b r12 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r0, r10, r12)
            o1.g$a$a r10 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r0, r10)
            o1.g$a$d r10 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r11, r10, r0)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            int r4 = r4 >> 9
            r4 = r4 & 112(0x70, float:1.57E-43)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r5.invoke(r8, r0, r4)
            r0.Y(r9)
            r4 = r7
        L166:
            z0.S0 r7 = r0.a0()
            if (r7 == 0) goto L173
            Sb.l0 r0 = new Sb.l0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L173:
            return
    }
}
