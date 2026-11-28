package p221k8;

/* JADX INFO: renamed from: k8.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5181d1 {

    /* JADX INFO: renamed from: k8.d1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f62340a;

        public a(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f62340a = r1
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
                g8.a r1 = r1.f35711o
                z1.X r20 = r1.d(r0)
                r23 = 0
                r24 = 131070(0x1fffe, float:1.83668E-40)
                r1 = r25
                java.lang.String r1 = r1.f62340a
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

    /* JADX INFO: renamed from: k8.d1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f62341a;

        public b(boolean r1) {
                r0 = this;
                r0.<init>()
                r0.f62341a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
                r8 = this;
                r5 = r9
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r10 = (java.lang.Number) r10
                int r9 = r10.intValue()
                r9 = r9 & 3
                r10 = 2
                if (r9 != r10) goto L19
                boolean r9 = r5.j()
                if (r9 != 0) goto L15
                goto L19
            L15:
                r5.I()
                goto L53
            L19:
                boolean r8 = r8.f62341a
                if (r8 == 0) goto L3b
                r8 = -1252977566(0xffffffffb5511462, float:-7.788823E-7)
                r5.P(r8)
                r8 = 2131231773(0x7f08041d, float:1.8079636E38)
                r9 = 54
                b1.d r0 = p411u1.f.b(r8, r5, r9)
                r6 = 48
                r7 = 12
                r1 = 0
                r2 = 0
                r3 = 0
                p446w0.R1.c(r0, r1, r2, r3, r5, r6, r7)
                r5.J()
                goto L53
            L3b:
                r8 = -1252853225(0xffffffffb552fa17, float:-7.8595025E-7)
                r5.P(r8)
                b1.d r0 = p371s0.c.a()
                r6 = 48
                r7 = 12
                r1 = 0
                r2 = 0
                r3 = 0
                p446w0.R1.c(r0, r1, r2, r3, r5, r6, r7)
                r5.J()
            L53:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    public static final void a(java.lang.String r29, boolean r30, p308oi.a<kotlin.Unit> r31, boolean r32, p308oi.l<? super U0.d, kotlin.Unit> r33, p506z0.InterfaceC6988n r34, int r35) {
            r1 = r29
            r3 = r31
            r4 = r32
            r5 = r33
            r6 = r35
            r2 = 0
            java.lang.String r7 = "filterLabel"
            kotlin.jvm.internal.l.g(r1, r7)
            java.lang.String r7 = "onShowPicker"
            kotlin.jvm.internal.l.g(r3, r7)
            java.lang.String r7 = "onPositioned"
            kotlin.jvm.internal.l.g(r5, r7)
            r7 = -2128091832(0xffffffff8127e548, float:-3.0837557E-38)
            r8 = r34
            z0.q r7 = r8.i(r7)
            r8 = r6 & 6
            if (r8 != 0) goto L32
            boolean r8 = r7.O(r1)
            if (r8 == 0) goto L2f
            r8 = 4
            goto L30
        L2f:
            r8 = 2
        L30:
            r8 = r8 | r6
            goto L33
        L32:
            r8 = r6
        L33:
            r9 = r6 & 48
            if (r9 != 0) goto L46
            r9 = r30
            boolean r10 = r7.c(r9)
            if (r10 == 0) goto L42
            r10 = 32
            goto L44
        L42:
            r10 = 16
        L44:
            r8 = r8 | r10
            goto L48
        L46:
            r9 = r30
        L48:
            r10 = r6 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L58
            boolean r10 = r7.C(r3)
            if (r10 == 0) goto L55
            r10 = 256(0x100, float:3.59E-43)
            goto L57
        L55:
            r10 = 128(0x80, float:1.8E-43)
        L57:
            r8 = r8 | r10
        L58:
            r10 = r6 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L68
            boolean r10 = r7.c(r4)
            if (r10 == 0) goto L65
            r10 = 2048(0x800, float:2.87E-42)
            goto L67
        L65:
            r10 = 1024(0x400, float:1.435E-42)
        L67:
            r8 = r8 | r10
        L68:
            r10 = r6 & 24576(0x6000, float:3.4438E-41)
            r12 = 16384(0x4000, float:2.2959E-41)
            if (r10 != 0) goto L79
            boolean r10 = r7.C(r5)
            if (r10 == 0) goto L76
            r10 = r12
            goto L78
        L76:
            r10 = 8192(0x2000, float:1.148E-41)
        L78:
            r8 = r8 | r10
        L79:
            r10 = r8 & 9363(0x2493, float:1.312E-41)
            r13 = 9362(0x2492, float:1.3119E-41)
            if (r10 != r13) goto L8d
            boolean r10 = r7.j()
            if (r10 != 0) goto L86
            goto L8d
        L86:
            r7.I()
            r18 = r7
            goto L18a
        L8d:
            z0.E1 r10 = Rb.n.f17014i
            java.lang.Object r10 = r7.y(r10)
            N8.q r10 = (N8.q) r10
            O0.i$a r13 = O0.i.a.f14365a
            java.lang.String r14 = "concert_hub_location_filter_chip"
            O0.i r13 = com.apple.android.music.utils.ExtensionsKt.b(r13, r14, r7)
            r14 = 1329391777(0x4f3ce8a1, float:3.1693622E9)
            r7.P(r14)
            r22 = 57344(0xe000, float:8.0356E-41)
            r14 = r8 & r22
            r15 = 1
            if (r14 != r12) goto Lad
            r12 = r15
            goto Lae
        Lad:
            r12 = r2
        Lae:
            java.lang.Object r14 = r7.A()
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r12 != 0) goto Lb8
            if (r14 != r0) goto Lc0
        Lb8:
            k8.b1 r14 = new k8.b1
            r14.<init>(r5, r2)
            r7.t(r14)
        Lc0:
            oi.l r14 = (p308oi.l) r14
            r7.Y(r2)
            O0.i r24 = p252m1.C5460n0.a(r13, r14)
            float r12 = p446w0.G1.f78194a
            z0.E1 r12 = Rb.n.f17009d
            java.lang.Object r13 = r7.y(r12)
            bc.a r13 = (p036bc.a) r13
            long r13 = r13.l
            java.lang.Object r16 = r7.y(r12)
            r11 = r16
            bc.a r11 = (p036bc.a) r11
            long r2 = r11.l
            java.lang.Object r11 = r7.y(r12)
            bc.a r11 = (p036bc.a) r11
            r18 = r2
            long r2 = r11.f35623J
            java.lang.Object r11 = r7.y(r12)
            bc.a r11 = (p036bc.a) r11
            r16 = r2
            long r2 = r11.f35658p
            java.lang.Object r11 = r7.y(r12)
            bc.a r11 = (p036bc.a) r11
            long r11 = r11.f35667z
            r21 = 2428(0x97c, float:3.402E-42)
            r25 = r11
            r11 = r15
            r27 = r16
            r16 = r13
            r14 = r27
            r12 = 0
            r20 = r7
            r7 = r8
            r8 = r2
            r2 = r10
            r10 = r25
            r3 = 256(0x100, float:3.59E-43)
            w0.V3 r15 = p446w0.G1.a(r8, r10, r12, r14, r16, r18, r20, r21)
            r8 = r20
            z0.E1 r9 = Rb.n.f17011f
            java.lang.Object r9 = r8.y(r9)
            bc.f r9 = (p036bc.f) r9
            a0.g r14 = r9.f35686k
            r9 = 1329399399(0x4f3d0667, float:3.1713134E9)
            r8.P(r9)
            r9 = r7 & 896(0x380, float:1.256E-42)
            if (r9 != r3) goto L12d
            r3 = 1
            goto L12e
        L12d:
            r3 = 0
        L12e:
            boolean r9 = r8.C(r2)
            r3 = r3 | r9
            java.lang.Object r9 = r8.A()
            if (r3 != 0) goto L13f
            if (r9 != r0) goto L13c
            goto L13f
        L13c:
            r3 = r31
            goto L14a
        L13f:
            Xa.a r9 = new Xa.a
            r3 = r31
            r0 = 3
            r9.<init>(r3, r0, r2)
            r8.t(r9)
        L14a:
            oi.a r9 = (p308oi.a) r9
            r0 = 0
            r8.Y(r0)
            k8.d1$a r0 = new k8.d1$a
            r0.<init>(r1)
            r2 = -1707265675(0xffffffff9a3d3175, float:-3.9124235E-23)
            r11 = 1
            H0.h r10 = H0.i.c(r2, r11, r0, r8)
            k8.d1$b r0 = new k8.d1$b
            r0.<init>(r4)
            r2 = 578378258(0x22795a12, float:3.3793475E-18)
            H0.h r13 = H0.i.c(r2, r11, r0, r8)
            r23 = 3
            int r0 = r7 >> 3
            r0 = r0 & 14
            r2 = 196992(0x30180, float:2.76045E-40)
            r0 = r0 | r2
            int r2 = r7 << 9
            r2 = r2 & r22
            r19 = r0 | r2
            r16 = 0
            r17 = 0
            r20 = 3648(0xe40, float:5.112E-42)
            r12 = r30
            r18 = r8
            r11 = r24
            r8 = r30
            p446w0.C6443l0.b(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
        L18a:
            z0.S0 r7 = r18.a0()
            if (r7 == 0) goto L199
            k8.c1 r0 = new k8.c1
            r2 = r30
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L199:
            return
    }
}
