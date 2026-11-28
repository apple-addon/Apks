package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S2 {
    public static final void a(p308oi.a r20, long r21, p446w0.O2 r23, I.C1231c r24, H0.h r25, p506z0.InterfaceC6988n r26, int r27) {
            r9 = r24
            r11 = r25
            r12 = r27
            r13 = 1
            r0 = 48
            r1 = 766784632(0x2db43478, float:2.0486932E-11)
            r2 = r26
            z0.q r14 = r2.i(r1)
            r1 = r12 & 6
            if (r1 != 0) goto L23
            r1 = r20
            boolean r2 = r14.C(r1)
            if (r2 == 0) goto L20
            r2 = 4
            goto L21
        L20:
            r2 = 2
        L21:
            r2 = r2 | r12
            goto L26
        L23:
            r1 = r20
            r2 = r12
        L26:
            r3 = r12 & 48
            r6 = r21
            if (r3 != 0) goto L38
            boolean r3 = r14.f(r6)
            if (r3 == 0) goto L35
            r3 = 32
            goto L37
        L35:
            r3 = 16
        L37:
            r2 = r2 | r3
        L38:
            r3 = r12 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L4b
            r3 = r23
            boolean r8 = r14.O(r3)
            if (r8 == 0) goto L47
            r8 = 256(0x100, float:3.59E-43)
            goto L49
        L47:
            r8 = 128(0x80, float:1.8E-43)
        L49:
            r2 = r2 | r8
            goto L4d
        L4b:
            r3 = r23
        L4d:
            r8 = r12 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L66
            r8 = r12 & 4096(0x1000, float:5.74E-42)
            if (r8 != 0) goto L5a
            boolean r8 = r14.O(r9)
            goto L5e
        L5a:
            boolean r8 = r14.C(r9)
        L5e:
            if (r8 == 0) goto L63
            r8 = 2048(0x800, float:2.87E-42)
            goto L65
        L63:
            r8 = 1024(0x400, float:1.435E-42)
        L65:
            r2 = r2 | r8
        L66:
            r8 = r12 & 24576(0x6000, float:3.4438E-41)
            if (r8 != 0) goto L76
            boolean r8 = r14.C(r11)
            if (r8 == 0) goto L73
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L75
        L73:
            r8 = 8192(0x2000, float:1.148E-41)
        L75:
            r2 = r2 | r8
        L76:
            r8 = r2 & 9363(0x2493, float:1.312E-41)
            r10 = 9362(0x2492, float:1.3119E-41)
            r15 = 0
            if (r8 == r10) goto L7f
            r8 = r13
            goto L80
        L7f:
            r8 = r15
        L80:
            r10 = r2 & 1
            boolean r8 = r14.s(r10, r8)
            if (r8 == 0) goto L18f
            z0.E1 r8 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29976f
            java.lang.Object r8 = r14.y(r8)
            android.view.View r8 = (android.view.View) r8
            z0.E1 r10 = p312p1.C5675o0.f67966h
            java.lang.Object r10 = r14.y(r10)
            O1.c r10 = (O1.c) r10
            z0.E1 r4 = p312p1.C5675o0.f67971n
            java.lang.Object r4 = r14.y(r4)
            O1.n r4 = (O1.n) r4
            z0.q$b r13 = r14.L()
            z0.t0 r0 = C4.f.j(r11, r14)
            java.lang.Object[] r5 = new java.lang.Object[r15]
            java.lang.Object r15 = r14.A()
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r15 != r11) goto Lbf
            Sa.G r15 = new Sa.G
            r17 = r0
            r0 = 10
            r15.<init>(r0)
            r14.t(r15)
            goto Lc1
        Lbf:
            r17 = r0
        Lc1:
            oi.a r15 = (p308oi.a) r15
            r0 = 48
            java.lang.Object r0 = L0.d.d(r5, r15, r14, r0)
            java.util.UUID r0 = (java.util.UUID) r0
            java.lang.Object r5 = r14.A()
            if (r5 != r11) goto Ldb
            z0.S r5 = p506z0.V.f85954a
            ei.e r5 = r14.p()
            z0.e1 r5 = I.B0.f(r5, r14)
        Ldb:
            Nj.G r5 = (Nj.G) r5
            boolean r15 = r14.O(r8)
            boolean r16 = r14.O(r10)
            r15 = r15 | r16
            r16 = r0
            java.lang.Object r0 = r14.A()
            if (r15 != 0) goto Lf6
            if (r0 != r11) goto Lf2
            goto Lf6
        Lf2:
            r15 = r2
            r8 = r4
            r4 = 1
            goto L12a
        Lf6:
            w0.p2 r0 = new w0.p2
            r15 = r2
            r2 = r3
            r12 = r17
            r18 = r6
            r6 = r4
            r3 = r18
            r7 = r10
            r10 = r5
            r5 = r8
            r8 = r16
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10)
            r8 = r6
            w0.R2 r1 = new w0.R2
            r1.<init>(r12)
            H0.h r2 = new H0.h
            r3 = -1051373467(0xffffffffc1555065, float:-13.332128)
            r4 = 1
            r2.<init>(r3, r1, r4)
            w0.o2 r1 = r0.f79593h
            r1.setParentCompositionContext(r13)
            z0.C0 r3 = r1.l
            r3.setValue(r2)
            r1.f79550x = r4
            r1.c()
            r14.t(r0)
        L12a:
            r3 = r0
            w0.p2 r3 = (p446w0.DialogC6473p2) r3
            boolean r0 = r14.C(r3)
            java.lang.Object r1 = r14.A()
            if (r0 != 0) goto L139
            if (r1 != r11) goto L143
        L139:
            Sb.F5 r1 = new Sb.F5
            r0 = 12
            r1.<init>(r3, r0)
            r14.t(r1)
        L143:
            oi.l r1 = (p308oi.l) r1
            p506z0.V.c(r3, r1, r14)
            boolean r0 = r14.C(r3)
            r1 = r15 & 14
            r2 = 4
            if (r1 != r2) goto L153
            r1 = r4
            goto L154
        L153:
            r1 = 0
        L154:
            r0 = r0 | r1
            r1 = r15 & 896(0x380, float:1.256E-42)
            r2 = 256(0x100, float:3.59E-43)
            if (r1 != r2) goto L15d
            r1 = r4
            goto L15e
        L15d:
            r1 = 0
        L15e:
            r0 = r0 | r1
            r1 = r15 & 112(0x70, float:1.57E-43)
            r2 = 32
            if (r1 != r2) goto L167
            r13 = r4
            goto L168
        L167:
            r13 = 0
        L168:
            r0 = r0 | r13
            int r1 = r8.ordinal()
            boolean r1 = r14.e(r1)
            r0 = r0 | r1
            java.lang.Object r1 = r14.A()
            if (r0 != 0) goto L17a
            if (r1 != r11) goto L189
        L17a:
            w0.P2 r2 = new w0.P2
            r4 = r20
            r6 = r21
            r5 = r23
            r2.<init>(r3, r4, r5, r6, r8)
            r14.t(r2)
            r1 = r2
        L189:
            oi.a r1 = (p308oi.a) r1
            r14.D(r1)
            goto L192
        L18f:
            r14.I()
        L192:
            z0.S0 r8 = r14.a0()
            if (r8 == 0) goto L1ab
            w0.Q2 r0 = new w0.Q2
            r1 = r20
            r2 = r21
            r4 = r23
            r5 = r24
            r6 = r25
            r7 = r27
            r0.<init>(r1, r2, r4, r5, r6, r7)
            r8.f85921d = r0
        L1ab:
            return
    }
}
