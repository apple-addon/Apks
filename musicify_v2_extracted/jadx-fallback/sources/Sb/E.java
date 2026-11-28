package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class E {
    public static final void a(H0.h r21, java.util.List r22, boolean r23, p308oi.a r24, p308oi.l r25, p506z0.InterfaceC6988n r26, int r27, int r28) {
            r2 = r22
            r4 = r24
            r5 = r25
            r6 = r27
            r0 = 0
            r1 = 4
            java.lang.String r3 = "buttons"
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.String r3 = "getToolbarHeight"
            kotlin.jvm.internal.l.g(r5, r3)
            r3 = -805030472(0xffffffffd00435b8, float:-8.872452E9)
            r7 = r26
            z0.q r14 = r7.i(r3)
            r3 = r6 & 6
            r7 = r21
            if (r3 != 0) goto L2e
            boolean r3 = r14.C(r7)
            if (r3 == 0) goto L2b
            r3 = r1
            goto L2c
        L2b:
            r3 = 2
        L2c:
            r3 = r3 | r6
            goto L2f
        L2e:
            r3 = r6
        L2f:
            r8 = r6 & 48
            r9 = 16
            if (r8 != 0) goto L40
            boolean r8 = r14.C(r2)
            if (r8 == 0) goto L3e
            r8 = 32
            goto L3f
        L3e:
            r8 = r9
        L3f:
            r3 = r3 | r8
        L40:
            r1 = r28 & 4
            if (r1 == 0) goto L49
            r3 = r3 | 384(0x180, float:5.38E-43)
        L46:
            r8 = r23
            goto L5b
        L49:
            r8 = r6 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L46
            r8 = r23
            boolean r10 = r14.c(r8)
            if (r10 == 0) goto L58
            r10 = 256(0x100, float:3.59E-43)
            goto L5a
        L58:
            r10 = 128(0x80, float:1.8E-43)
        L5a:
            r3 = r3 | r10
        L5b:
            r10 = r6 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L6b
            boolean r10 = r14.C(r4)
            if (r10 == 0) goto L68
            r10 = 2048(0x800, float:2.87E-42)
            goto L6a
        L68:
            r10 = 1024(0x400, float:1.435E-42)
        L6a:
            r3 = r3 | r10
        L6b:
            r10 = r6 & 24576(0x6000, float:3.4438E-41)
            r11 = 16384(0x4000, float:2.2959E-41)
            if (r10 != 0) goto L7c
            boolean r10 = r14.C(r5)
            if (r10 == 0) goto L79
            r10 = r11
            goto L7b
        L79:
            r10 = 8192(0x2000, float:1.148E-41)
        L7b:
            r3 = r3 | r10
        L7c:
            r10 = r3 & 9363(0x2493, float:1.312E-41)
            r12 = 9362(0x2492, float:1.3119E-41)
            if (r10 != r12) goto L8f
            boolean r10 = r14.j()
            if (r10 != 0) goto L89
            goto L8f
        L89:
            r14.I()
            r3 = r8
            goto L120
        L8f:
            if (r1 == 0) goto L93
            r1 = r0
            goto L94
        L93:
            r1 = r8
        L94:
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            z0.E1 r10 = Rb.n.f17008c
            java.lang.Object r10 = r14.y(r10)
            bc.l r10 = (p036bc.l) r10
            float r10 = r10.f35835u
            O0.i$a r15 = O0.i.a.f14365a
            r17 = 0
            r19 = 0
            r20 = 10
            r18 = r10
            r16 = r10
            O0.i r10 = S.O0.j(r15, r16, r17, r18, r19, r20)
            r12 = -1578316575(0xffffffffa1eccce1, float:-1.6046213E-18)
            r14.P(r12)
            r12 = 57344(0xe000, float:8.0356E-41)
            r12 = r12 & r3
            r13 = 1
            if (r12 != r11) goto Lbf
            r11 = r13
            goto Lc0
        Lbf:
            r11 = r0
        Lc0:
            java.lang.Object r12 = r14.A()
            if (r11 != 0) goto Lc8
            if (r12 != r8) goto Ld0
        Lc8:
            Sb.w r12 = new Sb.w
            r12.<init>(r5, r0)
            r14.t(r12)
        Ld0:
            oi.l r12 = (p308oi.l) r12
            r14.Y(r0)
            O0.i r8 = p252m1.C5467r0.a(r10, r12)
            float r0 = p446w0.k6.f79333a
            java.util.WeakHashMap<android.view.View, S.w1> r0 = S.w1.f18866x
            S.w1 r0 = S.w1.a.c(r14)
            S.w1 r10 = S.w1.a.c(r14)
            S.k1 r11 = new S.k1
            S.b r10 = r10.f18868b
            S.b r0 = r0.f18873g
            r11.<init>(r0, r10)
            int r0 = S.B1.f18556e
            r0 = r0 | r9
            S.z0 r12 = new S.z0
            r12.<init>(r11, r0)
            long r9 = V0.C2558y.f23310h
            w0.j6 r0 = p446w0.k6.a(r9, r14)
            Sb.B r9 = new Sb.B
            r9.<init>(r4, r1)
            r10 = 1613504126(0x602c1e7e, float:4.9609956E19)
            H0.h r9 = H0.i.c(r10, r13, r9, r14)
            Sb.C r10 = new Sb.C
            r10.<init>(r2)
            r11 = -1382065241(0xffffffffad9f5ba7, float:-1.8116909E-11)
            H0.h r10 = H0.i.c(r11, r13, r10, r14)
            r3 = r3 & 14
            r15 = r3 | 3456(0xd80, float:4.843E-42)
            r16 = 144(0x90, float:2.02E-43)
            r11 = 0
            r13 = r0
            p446w0.C6511v.b(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r3 = r1
        L120:
            z0.S0 r8 = r14.a0()
            if (r8 == 0) goto L131
            Sb.x r0 = new Sb.x
            r1 = r21
            r7 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L131:
            return
    }

    public static final void b(boolean r12, long r13, p308oi.a r15, p506z0.InterfaceC6988n r16, int r17) {
            java.lang.String r0 = "onClick"
            kotlin.jvm.internal.l.g(r15, r0)
            r0 = -1695533588(0xffffffff9af035ec, float:-9.934879E-23)
            r2 = r16
            z0.q r7 = r2.i(r0)
            boolean r0 = r7.c(r12)
            if (r0 == 0) goto L16
            r0 = 4
            goto L17
        L16:
            r0 = 2
        L17:
            r0 = r17 | r0
            r0 = r0 | 16
            boolean r2 = r7.C(r15)
            if (r2 == 0) goto L24
            r2 = 256(0x100, float:3.59E-43)
            goto L26
        L24:
            r2 = 128(0x80, float:1.8E-43)
        L26:
            r0 = r0 | r2
            r2 = r0 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r2 != r4) goto L39
            boolean r2 = r7.j()
            if (r2 != 0) goto L34
            goto L39
        L34:
            r7.I()
            r2 = r13
            goto L7b
        L39:
            r7.z0()
            r2 = r17 & 1
            if (r2 == 0) goto L4e
            boolean r2 = r7.g0()
            if (r2 == 0) goto L47
            goto L4e
        L47:
            r7.I()
            r0 = r0 & (-113(0xffffffffffffff8f, float:NaN))
            r10 = r13
            goto L5b
        L4e:
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r2 = r7.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r4 = r2.l
            r0 = r0 & (-113(0xffffffffffffff8f, float:NaN))
            r10 = r4
        L5b:
            r7.Z()
            Sb.D r2 = new Sb.D
            r2.<init>(r10, r12)
            r4 = 2146708054(0x7ff42a56, float:NaN)
            r5 = 1
            H0.h r2 = H0.i.c(r4, r5, r2, r7)
            int r0 = r0 >> 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            r8 = r0 | 6
            r4 = 0
            r5 = 0
            r9 = 12
            r3 = r15
            Sb.C2208i.a(r2, r3, r4, r5, r7, r8, r9)
            r2 = r10
        L7b:
            z0.S0 r6 = r7.a0()
            if (r6 == 0) goto L8c
            Sb.y r0 = new Sb.y
            r1 = r12
            r4 = r15
            r5 = r17
            r0.<init>(r1, r2, r4, r5)
            r6.f85921d = r0
        L8c:
            return
    }
}
