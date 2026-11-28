package p014ac;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<S.InterfaceC2050b1, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f28971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f28972b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p507z1.X f28973c;

        public a(java.lang.String r1, long r2, p507z1.X r4) {
                r0 = this;
                r0.<init>()
                r0.f28971a = r1
                r0.f28972b = r2
                r0.f28973c = r4
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.InterfaceC2050b1 r28, p506z0.InterfaceC6988n r29, java.lang.Integer r30) {
                r27 = this;
                r0 = r27
                r1 = r28
                S.b1 r1 = (S.InterfaceC2050b1) r1
                r23 = r29
                z0.n r23 = (p506z0.InterfaceC6988n) r23
                r2 = r30
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.String r3 = "$this$TextButton"
                kotlin.jvm.internal.l.g(r1, r3)
                r1 = r2 & 17
                r2 = 16
                if (r1 != r2) goto L28
                boolean r1 = r23.j()
                if (r1 != 0) goto L24
                goto L28
            L24:
                r23.I()
                goto L50
            L28:
                r25 = 0
                r26 = 131066(0x1fffa, float:1.83663E-40)
                java.lang.String r2 = r0.f28971a
                r3 = 0
                long r4 = r0.f28972b
                r6 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                r13 = 0
                r14 = 0
                r15 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r21 = 0
                z1.X r0 = r0.f28973c
                r24 = 0
                r22 = r0
                p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            L50:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public static final void a(java.lang.String r14, p308oi.a<kotlin.Unit> r15, O0.i r16, long r17, p507z1.X r19, p506z0.InterfaceC6988n r20, int r21, int r22) {
            java.lang.String r0 = "text"
            kotlin.jvm.internal.l.g(r14, r0)
            java.lang.String r0 = "onClick"
            kotlin.jvm.internal.l.g(r15, r0)
            r0 = -1897159209(0xffffffff8eeba5d7, float:-5.809167E-30)
            r3 = r20
            z0.q r9 = r3.i(r0)
            boolean r0 = r9.O(r14)
            if (r0 == 0) goto L1b
            r0 = 4
            goto L1c
        L1b:
            r0 = 2
        L1c:
            r0 = r21 | r0
            r3 = r21 & 48
            if (r3 != 0) goto L2e
            boolean r3 = r9.C(r15)
            if (r3 == 0) goto L2b
            r3 = 32
            goto L2d
        L2b:
            r3 = 16
        L2d:
            r0 = r0 | r3
        L2e:
            r3 = r22 & 4
            if (r3 == 0) goto L37
            r0 = r0 | 384(0x180, float:5.38E-43)
            r4 = r16
            goto L45
        L37:
            r4 = r16
            boolean r5 = r9.O(r4)
            if (r5 == 0) goto L42
            r5 = 256(0x100, float:3.59E-43)
            goto L44
        L42:
            r5 = 128(0x80, float:1.8E-43)
        L44:
            r0 = r0 | r5
        L45:
            r5 = r22 & 8
            if (r5 != 0) goto L54
            r5 = r17
            boolean r7 = r9.f(r5)
            if (r7 == 0) goto L56
            r7 = 2048(0x800, float:2.87E-42)
            goto L58
        L54:
            r5 = r17
        L56:
            r7 = 1024(0x400, float:1.435E-42)
        L58:
            r0 = r0 | r7
            r0 = r0 | 8192(0x2000, float:1.148E-41)
            r7 = r0 & 9363(0x2493, float:1.312E-41)
            r8 = 9362(0x2492, float:1.3119E-41)
            if (r7 != r8) goto L71
            boolean r7 = r9.j()
            if (r7 != 0) goto L68
            goto L71
        L68:
            r9.I()
            r3 = r4
            r4 = r5
            r6 = r19
            goto Le3
        L71:
            r9.z0()
            r7 = r21 & 1
            r8 = -57345(0xffffffffffff1fff, float:NaN)
            if (r7 == 0) goto L92
            boolean r7 = r9.g0()
            if (r7 == 0) goto L82
            goto L92
        L82:
            r9.I()
            r3 = r22 & 8
            if (r3 == 0) goto L8b
            r0 = r0 & (-7169(0xffffffffffffe3ff, float:NaN))
        L8b:
            r0 = r0 & r8
            r3 = r4
            r12 = r5
            r4 = r0
            r0 = r19
            goto Lbc
        L92:
            if (r3 == 0) goto L97
            O0.i$a r3 = O0.i.a.f14365a
            goto L98
        L97:
            r3 = r4
        L98:
            r4 = r22 & 8
            if (r4 == 0) goto La9
            z0.E1 r4 = Rb.n.f17009d
            java.lang.Object r4 = r9.y(r4)
            bc.a r4 = (p036bc.a) r4
            long r4 = r4.f35623J
            r0 = r0 & (-7169(0xffffffffffffe3ff, float:NaN))
            goto Laa
        La9:
            r4 = r5
        Laa:
            z0.E1 r6 = Rb.n.f17010e
            java.lang.Object r6 = r9.y(r6)
            bc.g r6 = (p036bc.g) r6
            g8.a r6 = r6.f35716t
            z1.X r6 = r6.d(r9)
            r0 = r0 & r8
            r12 = r4
            r4 = r0
            r0 = r6
        Lbc:
            r9.Z()
            ac.b$a r5 = new ac.b$a
            r5.<init>(r14, r12, r0)
            r6 = -372311238(0xffffffffe9cefb3a, float:-3.1278138E25)
            r7 = 1
            H0.h r8 = H0.i.c(r6, r7, r5, r9)
            int r4 = r4 >> 3
            r5 = r4 & 14
            r6 = 805306368(0x30000000, float:4.656613E-10)
            r5 = r5 | r6
            r4 = r4 & 112(0x70, float:1.57E-43)
            r10 = r5 | r4
            r6 = 0
            r7 = 0
            r4 = 0
            r5 = 0
            r11 = 508(0x1fc, float:7.12E-43)
            r2 = r15
            p446w0.L.c(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r6 = r0
            r4 = r12
        Le3:
            z0.S0 r9 = r9.a0()
            if (r9 == 0) goto Lf6
            ac.a r0 = new ac.a
            r1 = r14
            r2 = r15
            r7 = r21
            r8 = r22
            r0.<init>(r1, r2, r3, r4, r6, r7, r8)
            r9.f85921d = r0
        Lf6:
            return
    }
}
