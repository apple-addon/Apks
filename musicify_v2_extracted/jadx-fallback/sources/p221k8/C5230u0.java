package p221k8;

/* JADX INFO: renamed from: k8.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5230u0 {

    /* JADX INFO: renamed from: k8.u0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f62531a;

        public a(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f62531a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
                r25 = this;
                r0 = r26
                z0.n r0 = (p506z0.InterfaceC6988n) r0
                r1 = r27
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                r1 = r1 & 3
                r2 = 2
                if (r1 != r2) goto L1c
                boolean r1 = r0.j()
                if (r1 != 0) goto L18
                goto L1c
            L18:
                r0.I()
                goto L52
            L1c:
                z0.E1 r1 = Rb.n.f17010e
                java.lang.Object r1 = r0.y(r1)
                bc.g r1 = (p036bc.g) r1
                g8.a r1 = r1.f35717u
                z1.X r20 = r1.d(r0)
                r23 = 0
                r24 = 131070(0x1fffe, float:1.83668E-40)
                r1 = r25
                java.lang.String r1 = r1.f62531a
                r21 = r0
                r0 = r1
                r1 = 0
                r2 = 0
                r4 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r22 = 0
                p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            L52:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public static final void a(java.lang.String r22, boolean r23, p308oi.a<kotlin.Unit> r24, O0.i r25, p506z0.InterfaceC6988n r26, int r27, int r28) {
            r1 = r22
            r3 = r24
            r5 = r27
            r0 = 6
            java.lang.String r2 = "label"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "onClick"
            kotlin.jvm.internal.l.g(r3, r2)
            r2 = -1232350434(0xffffffffb68bd31e, float:-4.1671E-6)
            r4 = r26
            z0.q r2 = r4.i(r2)
            r4 = r5 & 6
            if (r4 != 0) goto L29
            boolean r4 = r2.O(r1)
            if (r4 == 0) goto L26
            r4 = 4
            goto L27
        L26:
            r4 = 2
        L27:
            r4 = r4 | r5
            goto L2a
        L29:
            r4 = r5
        L2a:
            r6 = r5 & 48
            if (r6 != 0) goto L3d
            r6 = r23
            boolean r7 = r2.c(r6)
            if (r7 == 0) goto L39
            r7 = 32
            goto L3b
        L39:
            r7 = 16
        L3b:
            r4 = r4 | r7
            goto L3f
        L3d:
            r6 = r23
        L3f:
            r7 = r5 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L4f
            boolean r7 = r2.C(r3)
            if (r7 == 0) goto L4c
            r7 = 256(0x100, float:3.59E-43)
            goto L4e
        L4c:
            r7 = 128(0x80, float:1.8E-43)
        L4e:
            r4 = r4 | r7
        L4f:
            r7 = r28 & 8
            if (r7 == 0) goto L58
            r4 = r4 | 3072(0xc00, float:4.305E-42)
        L55:
            r9 = r25
            goto L6a
        L58:
            r9 = r5 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L55
            r9 = r25
            boolean r10 = r2.O(r9)
            if (r10 == 0) goto L67
            r10 = 2048(0x800, float:2.87E-42)
            goto L69
        L67:
            r10 = 1024(0x400, float:1.435E-42)
        L69:
            r4 = r4 | r10
        L6a:
            r10 = r4 & 1171(0x493, float:1.641E-42)
            r11 = 1170(0x492, float:1.64E-42)
            if (r10 != r11) goto L7f
            boolean r10 = r2.j()
            if (r10 != 0) goto L77
            goto L7f
        L77:
            r2.I()
            r16 = r2
            r4 = r9
            goto L126
        L7f:
            if (r7 == 0) goto L84
            O0.i$a r7 = O0.i.a.f14365a
            r9 = r7
        L84:
            float r7 = p446w0.G1.f78194a
            z0.E1 r7 = Rb.n.f17009d
            java.lang.Object r10 = r2.y(r7)
            bc.a r10 = (p036bc.a) r10
            long r10 = r10.f35623J
            java.lang.Object r12 = r2.y(r7)
            bc.a r12 = (p036bc.a) r12
            long r12 = r12.f35623J
            java.lang.Object r14 = r2.y(r7)
            bc.a r14 = (p036bc.a) r14
            long r14 = r14.f35666y
            java.lang.Object r16 = r2.y(r7)
            r8 = r16
            bc.a r8 = (p036bc.a) r8
            long r0 = r8.f35667z
            java.lang.Object r7 = r2.y(r7)
            bc.a r7 = (p036bc.a) r7
            long r7 = r7.l
            r19 = 2428(0x97c, float:3.402E-42)
            r16 = r10
            r10 = 0
            r20 = r14
            r14 = r7
            r6 = r20
            r18 = r2
            r20 = r0
            r1 = r9
            r8 = r20
            r0 = 256(0x100, float:3.59E-43)
            w0.V3 r13 = p446w0.G1.a(r6, r8, r10, r12, r14, r16, r18, r19)
            z0.E1 r6 = Rb.n.f17011f
            java.lang.Object r6 = r2.y(r6)
            bc.f r6 = (p036bc.f) r6
            a0.g r12 = r6.f35686k
            java.lang.String r6 = "concert_hub_filter_bottom_sheet_chip"
            O0.i r9 = com.apple.android.music.utils.ExtensionsKt.b(r1, r6, r2)
            r6 = -1928904821(0xffffffff8d073f8b, float:-4.1676574E-31)
            r2.P(r6)
            r6 = r4 & 896(0x380, float:1.256E-42)
            r7 = 0
            r8 = 1
            if (r6 != r0) goto Le8
            r0 = r8
            goto Le9
        Le8:
            r0 = r7
        Le9:
            java.lang.Object r6 = r2.A()
            if (r0 != 0) goto Lf3
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r0) goto Lfc
        Lf3:
            F7.b r6 = new F7.b
            r0 = 6
            r6.<init>(r3, r0)
            r2.t(r6)
        Lfc:
            oi.a r6 = (p308oi.a) r6
            r2.Y(r7)
            k8.u0$a r0 = new k8.u0$a
            r7 = r22
            r0.<init>(r7)
            r10 = 523002129(0x1f2c6111, float:3.6502708E-20)
            H0.h r8 = H0.i.c(r10, r8, r0, r2)
            int r0 = r4 >> 3
            r0 = r0 & 14
            r0 = r0 | 384(0x180, float:5.38E-43)
            r14 = 0
            r15 = 0
            r10 = 0
            r11 = 0
            r18 = 3696(0xe70, float:5.179E-42)
            r17 = r0
            r16 = r2
            r7 = r6
            r6 = r23
            p446w0.C6443l0.b(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r4 = r1
        L126:
            z0.S0 r7 = r16.a0()
            if (r7 == 0) goto L139
            k8.t0 r0 = new k8.t0
            r1 = r22
            r2 = r23
            r6 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L139:
            return
    }
}
