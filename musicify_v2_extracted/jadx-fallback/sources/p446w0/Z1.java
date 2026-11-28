package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p506z0.E1 f78833a = null;

    static {
            Sa.l r0 = new Sa.l
            r1 = 6
            r0.<init>(r1)
            p020ai.l.b(r0)
            Sa.m r0 = new Sa.m
            r1 = 3
            r0.<init>(r1)
            z0.E1 r1 = new z0.E1
            r1.<init>(r0)
            p446w0.Z1.f78833a = r1
            return
    }

    public static final void a(p446w0.C6464o0 r19, p446w0.T2 r20, p446w0.C6384c4 r21, p446w0.n6 r22, H0.h r23, p506z0.InterfaceC6988n r24, int r25) {
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r25
            r0 = 904511636(0x35e9c094, float:1.74159E-6)
            r7 = r24
            z0.q r0 = r7.i(r0)
            r7 = r6 & 6
            if (r7 != 0) goto L24
            boolean r7 = r0.O(r1)
            if (r7 == 0) goto L21
            r7 = 4
            goto L22
        L21:
            r7 = 2
        L22:
            r7 = r7 | r6
            goto L25
        L24:
            r7 = r6
        L25:
            r8 = r6 & 48
            if (r8 != 0) goto L35
            boolean r8 = r0.O(r2)
            if (r8 == 0) goto L32
            r8 = 32
            goto L34
        L32:
            r8 = 16
        L34:
            r7 = r7 | r8
        L35:
            r8 = r6 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L45
            boolean r8 = r0.O(r3)
            if (r8 == 0) goto L42
            r8 = 256(0x100, float:3.59E-43)
            goto L44
        L42:
            r8 = 128(0x80, float:1.8E-43)
        L44:
            r7 = r7 | r8
        L45:
            r8 = r6 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L55
            boolean r8 = r0.O(r4)
            if (r8 == 0) goto L52
            r8 = 2048(0x800, float:2.87E-42)
            goto L54
        L52:
            r8 = 1024(0x400, float:1.435E-42)
        L54:
            r7 = r7 | r8
        L55:
            r8 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r8 != 0) goto L65
            boolean r8 = r0.C(r5)
            if (r8 == 0) goto L62
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L64
        L62:
            r8 = 8192(0x2000, float:1.148E-41)
        L64:
            r7 = r7 | r8
        L65:
            r8 = r7 & 9363(0x2493, float:1.312E-41)
            r9 = 9362(0x2492, float:1.3119E-41)
            r10 = 0
            r11 = 1
            if (r8 == r9) goto L6f
            r8 = r11
            goto L70
        L6f:
            r8 = r10
        L70:
            r7 = r7 & r11
            boolean r7 = r0.s(r7, r8)
            if (r7 == 0) goto Lef
            r0.z0()
            r7 = r6 & 1
            if (r7 == 0) goto L88
            boolean r7 = r0.g0()
            if (r7 == 0) goto L85
            goto L88
        L85:
            r0.I()
        L88:
            r0.Z()
            r7 = 0
            r8 = 0
            r12 = 7
            w0.D3 r7 = p446w0.C3.a(r7, r12, r8, r10)
            long r8 = r1.f79511a
            boolean r10 = r0.f(r8)
            java.lang.Object r12 = r0.A()
            if (r10 != 0) goto La3
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r12 != r10) goto Lb2
        La3:
            p0.A0 r12 = new p0.A0
            r10 = 1053609165(0x3ecccccd, float:0.4)
            long r13 = V0.C2558y.b(r8, r10)
            r12.<init>(r8, r13)
            r0.t(r12)
        Lb2:
            p0.A0 r12 = (p311p0.A0) r12
            z0.E1 r8 = p446w0.C6478q0.f79637a
            z0.P0 r13 = r8.b(r1)
            z0.E1 r8 = p446w0.Z1.f78833a
            z0.P0 r14 = r8.b(r2)
            z0.T r8 = K.E0.f9438a
            z0.P0 r15 = r8.b(r7)
            z0.E1 r7 = p446w0.C6391d4.f79061a
            z0.P0 r16 = r7.b(r3)
            z0.T r7 = p311p0.B0.f67495a
            z0.P0 r17 = r7.b(r12)
            z0.E1 r7 = p446w0.o6.f79570a
            z0.P0 r18 = r7.b(r4)
            z0.P0[] r7 = new p506z0.P0[]{r13, r14, r15, r16, r17, r18}
            w0.Y1 r8 = new w0.Y1
            r9 = 0
            r8.<init>(r4, r9, r5)
            r9 = -1750539308(0xffffffff97a8e3d4, float:-1.0914257E-24)
            H0.h r8 = H0.i.c(r9, r11, r8, r0)
            r9 = 56
            p506z0.F.b(r7, r8, r0, r9)
            goto Lf2
        Lef:
            r0.I()
        Lf2:
            z0.S0 r7 = r0.a0()
            if (r7 == 0) goto Lff
            w0.X1 r0 = new w0.X1
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        Lff:
            return
    }

    public static final void b(p446w0.C6464o0 r8, p446w0.C6384c4 r9, p446w0.n6 r10, H0.h r11, p506z0.InterfaceC6988n r12, int r13) {
            r0 = -449719819(0xffffffffe531d1f5, float:-5.2483243E22)
            z0.q r6 = r12.i(r0)
            boolean r12 = r6.O(r8)
            if (r12 == 0) goto Lf
            r12 = 4
            goto L10
        Lf:
            r12 = 2
        L10:
            r12 = r12 | r13
            r12 = r12 | 144(0x90, float:2.02E-43)
            r0 = r12 & 1171(0x493, float:1.641E-42)
            r1 = 1170(0x492, float:1.64E-42)
            if (r0 == r1) goto L1b
            r0 = 1
            goto L1c
        L1b:
            r0 = 0
        L1c:
            r1 = r12 & 1
            boolean r0 = r6.s(r1, r0)
            if (r0 == 0) goto L64
            r6.z0()
            r0 = r13 & 1
            if (r0 == 0) goto L3a
            boolean r0 = r6.g0()
            if (r0 == 0) goto L32
            goto L3a
        L32:
            r6.I()
        L35:
            r12 = r12 & (-1009(0xfffffffffffffc0f, float:NaN))
            r3 = r9
            r4 = r10
            goto L4b
        L3a:
            z0.E1 r9 = p446w0.C6391d4.f79061a
            java.lang.Object r9 = r6.y(r9)
            w0.c4 r9 = (p446w0.C6384c4) r9
            z0.E1 r10 = p446w0.o6.f79570a
            java.lang.Object r10 = r6.y(r10)
            w0.n6 r10 = (p446w0.n6) r10
            goto L35
        L4b:
            r6.Z()
            z0.E1 r9 = p446w0.Z1.f78833a
            java.lang.Object r9 = r6.y(r9)
            r2 = r9
            w0.T2 r2 = (p446w0.T2) r2
            r9 = r12 & 14
            r7 = r9 | 24576(0x6000, float:3.4438E-41)
            r1 = r8
            r5 = r11
            a(r1, r2, r3, r4, r5, r6, r7)
            r12 = r5
            r10 = r3
            r11 = r4
            goto L6b
        L64:
            r1 = r8
            r12 = r11
            r6.I()
            r11 = r10
            r10 = r9
        L6b:
            z0.S0 r0 = r6.a0()
            if (r0 == 0) goto L79
            Wb.v r8 = new Wb.v
            r9 = r1
            r8.<init>(r9, r10, r11, r12, r13)
            r0.f85921d = r8
        L79:
            return
    }
}
