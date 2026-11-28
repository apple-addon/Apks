package p291o1;

/* JADX INFO: renamed from: o1.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5566h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F.G<java.lang.Object> f66780a = null;

    static {
            F.G r0 = F.O.a()
            p291o1.C5566h0.f66780a = r0
            return
    }

    public static final void a(O0.i.c r2, int r3, int r4) {
            boolean r0 = r2 instanceof p291o1.AbstractC5575m
            if (r0 == 0) goto L1c
            r0 = r2
            o1.m r0 = (p291o1.AbstractC5575m) r0
            int r1 = r0.f66781L
            r1 = r1 & r3
            b(r2, r1, r4)
            int r2 = r0.f66781L
            int r2 = ~r2
            r2 = r2 & r3
            O0.i$c r3 = r0.f66782M
        L13:
            if (r3 == 0) goto L1b
            a(r3, r2, r4)
            O0.i$c r3 = r3.f14372f
            goto L13
        L1b:
            return
        L1c:
            int r0 = r2.f14369c
            r3 = r3 & r0
            b(r2, r3, r4)
            return
    }

    public static final void b(O0.i.c r9, int r10, int r11) {
            r0 = 2
            r1 = 1
            if (r11 != 0) goto Lc
            boolean r2 = r9.g2()
            if (r2 != 0) goto Lc
            goto L187
        Lc:
            r2 = r10 & 2
            if (r2 == 0) goto L27
            boolean r2 = r9 instanceof p291o1.B
            if (r2 == 0) goto L27
            r2 = r9
            o1.B r2 = (p291o1.B) r2
            o1.E r2 = p291o1.C5571k.g(r2)
            r2.P()
            if (r11 != r0) goto L27
            o1.d0 r2 = p291o1.C5571k.e(r9, r0)
            r2.K1()
        L27:
            r2 = r10 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L34
            if (r11 == r0) goto L34
            o1.E r2 = p291o1.C5571k.g(r9)
            r2.P()
        L34:
            r2 = 4194304(0x400000, float:5.877472E-39)
            r2 = r2 & r10
            r3 = 0
            if (r2 == 0) goto L45
            if (r11 == r0) goto L45
            o1.E r2 = p291o1.C5571k.g(r9)
            o1.E$c r4 = p291o1.E.f66463u0
            r2.f0(r3)
        L45:
            r2 = r10 & 256(0x100, float:3.59E-43)
            if (r2 == 0) goto L8c
            boolean r2 = r9 instanceof p291o1.InterfaceC5584t
            if (r2 == 0) goto L8c
            if (r11 == r1) goto L5e
            if (r11 == r0) goto L52
            goto L68
        L52:
            o1.E r2 = p291o1.C5571k.g(r9)
            int r4 = r2.f66506s0
            int r4 = r4 + (-1)
            r2.l0(r4)
            goto L68
        L5e:
            o1.E r2 = p291o1.C5571k.g(r9)
            int r4 = r2.f66506s0
            int r4 = r4 + r1
            r2.l0(r4)
        L68:
            if (r11 == r0) goto L8c
            o1.E r11 = p291o1.C5571k.g(r9)
            int r0 = r11.f66506s0
            if (r0 == 0) goto L8c
            boolean r0 = r11.C()
            if (r0 != 0) goto L8c
            boolean r0 = r11.D()
            if (r0 != 0) goto L8c
            boolean r0 = r11.f66505r0
            if (r0 == 0) goto L83
            goto L8c
        L83:
            o1.q0 r0 = p291o1.I.a(r11)
            androidx.compose.ui.platform.a r0 = (androidx.compose.ui.platform.a) r0
            r0.J(r11)
        L8c:
            r11 = r10 & 4
            if (r11 == 0) goto L9a
            boolean r11 = r9 instanceof p291o1.r
            if (r11 == 0) goto L9a
            r11 = r9
            o1.r r11 = (p291o1.r) r11
            p291o1.C5583s.a(r11)
        L9a:
            r11 = r10 & 8
            if (r11 == 0) goto La8
            boolean r11 = r9 instanceof p291o1.G0
            if (r11 == 0) goto La8
            o1.E r11 = p291o1.C5571k.g(r9)
            r11.f66472U = r1
        La8:
            r11 = r10 & 64
            if (r11 == 0) goto Lc3
            boolean r11 = r9 instanceof p291o1.B0
            if (r11 == 0) goto Lc3
            r11 = r9
            o1.B0 r11 = (p291o1.B0) r11
            o1.E r11 = p291o1.C5571k.g(r11)
            o1.J r11 = r11.f66496j0
            o1.T r0 = r11.f66543p
            r0.f66625T = r1
            o1.O r11 = r11.f66544q
            if (r11 == 0) goto Lc3
            r11.f66587Z = r1
        Lc3:
            r11 = r10 & 2048(0x800, float:2.87E-42)
            if (r11 == 0) goto L172
            boolean r11 = r9 instanceof T0.z
            if (r11 == 0) goto L172
            r11 = r9
            T0.z r11 = (T0.z) r11
            o1.f r0 = p291o1.C5561f.f66755a
            r2 = 0
            p291o1.C5561f.f66756b = r2
            r11.x1(r0)
            java.lang.Boolean r0 = p291o1.C5561f.f66756b
            if (r0 == 0) goto L172
            O0.i$c r0 = r11.g()
            boolean r0 = r0.f14366H
            if (r0 != 0) goto Le7
            java.lang.String r0 = "visitChildren called on an unattached node"
            p234l1.a.b(r0)
        Le7:
            B0.c r0 = new B0.c
            r4 = 16
            O0.i$c[] r5 = new O0.i.c[r4]
            r0.<init>(r3, r5)
            O0.i$c r5 = r11.g()
            O0.i$c r5 = r5.f14372f
            if (r5 != 0) goto L100
            O0.i$c r11 = r11.g()
            p291o1.C5571k.a(r0, r11)
            goto L103
        L100:
            r0.e(r5)
        L103:
            int r11 = r0.f757c
            if (r11 == 0) goto L172
            int r11 = r11 - r1
            java.lang.Object r11 = r0.t(r11)
            O0.i$c r11 = (O0.i.c) r11
            int r5 = r11.f14370d
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 != 0) goto L118
            p291o1.C5571k.a(r0, r11)
            goto L103
        L118:
            if (r11 == 0) goto L103
            int r5 = r11.f14369c
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L16f
            r5 = r2
        L121:
            if (r11 == 0) goto L103
            boolean r6 = r11 instanceof T0.J
            if (r6 == 0) goto L135
            T0.J r11 = (T0.J) r11
            o1.q0 r6 = p291o1.C5571k.h(r11)
            T0.r r6 = r6.getFocusOwner()
            r6.g(r11)
            goto L16a
        L135:
            int r6 = r11.f14369c
            r6 = r6 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L16a
            boolean r6 = r11 instanceof p291o1.AbstractC5575m
            if (r6 == 0) goto L16a
            r6 = r11
            o1.m r6 = (p291o1.AbstractC5575m) r6
            O0.i$c r6 = r6.f66782M
            r7 = r3
        L145:
            if (r6 == 0) goto L167
            int r8 = r6.f14369c
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto L164
            int r7 = r7 + r1
            if (r7 != r1) goto L152
            r11 = r6
            goto L164
        L152:
            if (r5 != 0) goto L15b
            B0.c r5 = new B0.c
            O0.i$c[] r8 = new O0.i.c[r4]
            r5.<init>(r3, r8)
        L15b:
            if (r11 == 0) goto L161
            r5.e(r11)
            r11 = r2
        L161:
            r5.e(r6)
        L164:
            O0.i$c r6 = r6.f14372f
            goto L145
        L167:
            if (r7 != r1) goto L16a
            goto L121
        L16a:
            O0.i$c r11 = p291o1.C5571k.b(r5)
            goto L121
        L16f:
            O0.i$c r11 = r11.f14372f
            goto L118
        L172:
            r10 = r10 & 4096(0x1000, float:5.74E-42)
            if (r10 == 0) goto L187
            boolean r10 = r9 instanceof T0.InterfaceC2342j
            if (r10 == 0) goto L187
            T0.j r9 = (T0.InterfaceC2342j) r9
            o1.q0 r10 = p291o1.C5571k.h(r9)
            T0.r r10 = r10.getFocusOwner()
            r10.v(r9)
        L187:
            return
    }

    public static final void c(O0.i.c r2) {
            boolean r0 = r2.f14366H
            if (r0 != 0) goto L9
            java.lang.String r0 = "autoInvalidateUpdatedNode called on unattached node"
            p234l1.a.b(r0)
        L9:
            r0 = -1
            r1 = 0
            a(r2, r0, r1)
            return
    }

    public static final int d(O0.i.b r2) {
            boolean r0 = r2 instanceof p252m1.M
            if (r0 == 0) goto L6
            r0 = 3
            goto L7
        L6:
            r0 = 1
        L7:
            boolean r1 = r2 instanceof S0.k
            if (r1 == 0) goto Ld
            r0 = r0 | 4
        Ld:
            boolean r1 = r2 instanceof p447w1.u
            if (r1 == 0) goto L13
            r0 = r0 | 8
        L13:
            boolean r1 = r2 instanceof p173i1.C
            if (r1 == 0) goto L19
            r0 = r0 | 16
        L19:
            boolean r1 = r2 instanceof p271n1.d
            if (r1 != 0) goto L21
            boolean r1 = r2 instanceof p271n1.g
            if (r1 == 0) goto L23
        L21:
            r0 = r0 | 32
        L23:
            boolean r1 = r2 instanceof T0.InterfaceC2341i
            if (r1 == 0) goto L29
            r0 = r0 | 4096(0x1000, float:5.74E-42)
        L29:
            boolean r1 = r2 instanceof T0.InterfaceC2348p
            if (r1 == 0) goto L2f
            r0 = r0 | 2048(0x800, float:2.87E-42)
        L2f:
            boolean r1 = r2 instanceof p252m1.InterfaceC5458m0
            if (r1 == 0) goto L35
            r0 = r0 | 256(0x100, float:3.59E-43)
        L35:
            boolean r1 = r2 instanceof p252m1.InterfaceC5475v0
            if (r1 == 0) goto L3b
            r0 = r0 | 64
        L3b:
            boolean r1 = r2 instanceof p252m1.InterfaceC5464p0
            if (r1 == 0) goto L42
            r1 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 | r1
        L42:
            boolean r1 = r2 instanceof p252m1.InterfaceC5466q0
            if (r1 == 0) goto L48
            r0 = r0 | 128(0x80, float:1.8E-43)
        L48:
            boolean r2 = r2 instanceof p391t1.a
            if (r2 == 0) goto L50
            r2 = 524288(0x80000, float:7.34684E-40)
            r2 = r2 | r0
            return r2
        L50:
            return r0
    }

    public static final int e(O0.i.c r4) {
            int r0 = r4.f14369c
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.Class r0 = r4.getClass()
            F.G<java.lang.Object> r1 = p291o1.C5566h0.f66780a
            int r2 = r1.a(r0)
            if (r2 < 0) goto L16
            int[] r4 = r1.f3522c
            r4 = r4[r2]
            return r4
        L16:
            boolean r2 = r4 instanceof p291o1.B
            if (r2 == 0) goto L1c
            r2 = 3
            goto L1d
        L1c:
            r2 = 1
        L1d:
            boolean r3 = r4 instanceof p291o1.r
            if (r3 == 0) goto L23
            r2 = r2 | 4
        L23:
            boolean r3 = r4 instanceof p291o1.G0
            if (r3 == 0) goto L29
            r2 = r2 | 8
        L29:
            boolean r3 = r4 instanceof p291o1.D0
            if (r3 == 0) goto L2f
            r2 = r2 | 16
        L2f:
            boolean r3 = r4 instanceof p271n1.f
            if (r3 == 0) goto L35
            r2 = r2 | 32
        L35:
            boolean r3 = r4 instanceof p291o1.B0
            if (r3 == 0) goto L3b
            r2 = r2 | 64
        L3b:
            boolean r3 = r4 instanceof p252m1.C5471t0
            if (r3 == 0) goto L42
            r2 = r2 | 128(0x80, float:1.8E-43)
            goto L4a
        L42:
            boolean r3 = r4 instanceof p291o1.A
            if (r3 == 0) goto L4a
            r3 = 4194432(0x400080, float:5.877651E-39)
            r2 = r2 | r3
        L4a:
            boolean r3 = r4 instanceof p291o1.InterfaceC5584t
            if (r3 == 0) goto L50
            r2 = r2 | 256(0x100, float:3.59E-43)
        L50:
            boolean r3 = r4 instanceof p252m1.InterfaceC5439d
            if (r3 == 0) goto L56
            r2 = r2 | 512(0x200, float:7.17E-43)
        L56:
            boolean r3 = r4 instanceof T0.J
            if (r3 == 0) goto L5c
            r2 = r2 | 1024(0x400, float:1.435E-42)
        L5c:
            boolean r3 = r4 instanceof T0.z
            if (r3 == 0) goto L62
            r2 = r2 | 2048(0x800, float:2.87E-42)
        L62:
            boolean r3 = r4 instanceof T0.InterfaceC2342j
            if (r3 == 0) goto L68
            r2 = r2 | 4096(0x1000, float:5.74E-42)
        L68:
            boolean r3 = r4 instanceof p133g1.f
            if (r3 == 0) goto L6e
            r2 = r2 | 8192(0x2000, float:1.148E-41)
        L6e:
            boolean r3 = r4 instanceof p214k1.a
            if (r3 == 0) goto L74
            r2 = r2 | 16384(0x4000, float:2.2959E-41)
        L74:
            boolean r3 = r4 instanceof p291o1.InterfaceC5565h
            if (r3 == 0) goto L7c
            r3 = 32768(0x8000, float:4.5918E-41)
            r2 = r2 | r3
        L7c:
            boolean r3 = r4 instanceof p133g1.h
            if (r3 == 0) goto L83
            r3 = 131072(0x20000, float:1.83671E-40)
            r2 = r2 | r3
        L83:
            boolean r3 = r4 instanceof p291o1.L0
            if (r3 == 0) goto L8a
            r3 = 262144(0x40000, float:3.67342E-40)
            r2 = r2 | r3
        L8a:
            boolean r3 = r4 instanceof p391t1.a
            if (r3 == 0) goto L91
            r3 = 524288(0x80000, float:7.34684E-40)
            r2 = r2 | r3
        L91:
            boolean r3 = r4 instanceof p291o1.N0
            if (r3 == 0) goto L98
            r3 = 1048576(0x100000, float:1.469368E-39)
            r2 = r2 | r3
        L98:
            boolean r3 = r4 instanceof p112f1.d
            if (r3 == 0) goto L9f
            r3 = 2097152(0x200000, float:2.938736E-39)
            r2 = r2 | r3
        L9f:
            boolean r4 = r4 instanceof p252m1.InterfaceC5449i
            if (r4 == 0) goto La6
            r4 = 8388608(0x800000, float:1.1754944E-38)
            r2 = r2 | r4
        La6:
            r1.h(r2, r0)
            return r2
    }

    public static final int f(O0.i.c r2) {
            boolean r0 = r2 instanceof p291o1.AbstractC5575m
            if (r0 == 0) goto L15
            o1.m r2 = (p291o1.AbstractC5575m) r2
            int r0 = r2.f66781L
            O0.i$c r2 = r2.f66782M
        La:
            if (r2 == 0) goto L14
            int r1 = f(r2)
            r0 = r0 | r1
            O0.i$c r2 = r2.f14372f
            goto La
        L14:
            return r0
        L15:
            int r2 = e(r2)
            return r2
    }

    public static final boolean g(int r4) {
            r0 = r4 & 128(0x80, float:1.8E-43)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            r3 = 4194304(0x400000, float:5.877472E-39)
            r4 = r4 & r3
            if (r4 == 0) goto Lf
            r1 = r2
        Lf:
            r4 = r0 | r1
            return r4
    }
}
