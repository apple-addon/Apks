package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2291a = null;

        static {
                O.D0[] r0 = O.D0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                O.D0 r1 = O.D0.Vertical     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                O.D0 r1 = O.D0.Horizontal     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Ck.Y.a.f2291a = r0
                return
        }
    }

    public static final void a(V.InterfaceC2530v r22, Ck.c0 r23, java.lang.String r24, O0.i r25, boolean r26, O0.i r27, H0.h r28, p506z0.InterfaceC6988n r29, int r30, int r31) {
            r1 = r22
            r2 = r23
            r3 = r24
            r0 = r30
            java.lang.String r4 = "<this>"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r4 = "state"
            kotlin.jvm.internal.l.g(r2, r4)
            java.lang.String r4 = "key"
            kotlin.jvm.internal.l.g(r3, r4)
            r4 = 1321412952(0x4ec32958, float:1.6371333E9)
            r5 = r29
            z0.q r8 = r5.i(r4)
            r4 = r0 & 6
            if (r4 != 0) goto L2f
            boolean r4 = r8.O(r1)
            if (r4 == 0) goto L2c
            r4 = 4
            goto L2d
        L2c:
            r4 = 2
        L2d:
            r4 = r4 | r0
            goto L30
        L2f:
            r4 = r0
        L30:
            r5 = r0 & 48
            if (r5 != 0) goto L40
            boolean r5 = r8.O(r2)
            if (r5 == 0) goto L3d
            r5 = 32
            goto L3f
        L3d:
            r5 = 16
        L3f:
            r4 = r4 | r5
        L40:
            r5 = r0 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L50
            boolean r5 = r8.C(r3)
            if (r5 == 0) goto L4d
            r5 = 256(0x100, float:3.59E-43)
            goto L4f
        L4d:
            r5 = 128(0x80, float:1.8E-43)
        L4f:
            r4 = r4 | r5
        L50:
            r5 = r31 & 4
            if (r5 == 0) goto L59
            r4 = r4 | 3072(0xc00, float:4.305E-42)
        L56:
            r7 = r25
            goto L6b
        L59:
            r7 = r0 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L56
            r7 = r25
            boolean r9 = r8.O(r7)
            if (r9 == 0) goto L68
            r9 = 2048(0x800, float:2.87E-42)
            goto L6a
        L68:
            r9 = 1024(0x400, float:1.435E-42)
        L6a:
            r4 = r4 | r9
        L6b:
            r9 = r4 | 24576(0x6000, float:3.4438E-41)
            r10 = 196608(0x30000, float:2.75506E-40)
            r10 = r10 & r0
            if (r10 != 0) goto L76
            r9 = 90112(0x16000, float:1.26274E-40)
            r9 = r9 | r4
        L76:
            r4 = 1572864(0x180000, float:2.204052E-39)
            r4 = r4 & r0
            if (r4 != 0) goto L8a
            r4 = r28
            boolean r10 = r8.C(r4)
            if (r10 == 0) goto L86
            r10 = 1048576(0x100000, float:1.469368E-39)
            goto L88
        L86:
            r10 = 524288(0x80000, float:7.34684E-40)
        L88:
            r9 = r9 | r10
            goto L8c
        L8a:
            r4 = r28
        L8c:
            r10 = 599187(0x92493, float:8.3964E-40)
            r10 = r10 & r9
            r11 = 599186(0x92492, float:8.39638E-40)
            if (r10 != r11) goto La6
            boolean r10 = r8.j()
            if (r10 != 0) goto L9c
            goto La6
        L9c:
            r8.I()
            r5 = r26
            r6 = r27
            r4 = r7
            goto L1be
        La6:
            r8.z0()
            r10 = r0 & 1
            O0.i$a r11 = O0.i.a.f14365a
            r12 = 1
            r13 = -458753(0xfffffffffff8ffff, float:NaN)
            if (r10 == 0) goto Lc8
            boolean r10 = r8.g0()
            if (r10 == 0) goto Lba
            goto Lc8
        Lba:
            r8.I()
            r5 = r9 & r13
            r13 = r27
            r6 = r5
            r10 = r7
            r16 = 32
            r5 = r26
            goto Lfe
        Lc8:
            if (r5 == 0) goto Lcb
            r7 = r11
        Lcb:
            r5 = 0
            r10 = 1137180672(0x43c80000, float:400.0)
            r14 = 0
            r15 = 5
            r29 = r13
            I.l0 r13 = I.C1251m.e(r5, r10, r14, r15)
            r25 = r7
            r16 = 32
            long r6 = (long) r12
            long r17 = r6 << r16
            r19 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r19
            long r6 = r17 | r6
            O1.j r14 = new O1.j
            r14.<init>(r6)
            I.l0 r6 = I.C1251m.e(r5, r10, r14, r12)
            r7 = 0
            I.l0 r5 = I.C1251m.e(r5, r10, r7, r15)
            O0.i r5 = r1.a(r13, r6, r5)
            r6 = r9 & r29
            r10 = r25
            r13 = r5
            r5 = r12
        Lfe:
            r8.Z()
            Ck.E r7 = new Ck.E
            r9 = 0
            r7.<init>(r3, r9, r2)
            z0.M r7 = C4.f.f(r7)
            java.lang.Object r9 = r7.getValue()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            r15 = 0
            if (r9 == 0) goto L151
            r9 = -16669332(0xffffffffff01a56c, float:-1.7232933E38)
            r8.P(r9)
            O0.i r9 = com.apple.android.music.library3.X0.j(r11)
            r11 = -1663103542(0xffffffff9cdf0dca, float:-1.4760467E-21)
            r8.P(r11)
            r11 = r6 & 112(0x70, float:1.57E-43)
            r12 = r16
            if (r11 != r12) goto L132
            r12 = 1
            goto L133
        L132:
            r12 = r15
        L133:
            java.lang.Object r11 = r8.A()
            if (r12 != 0) goto L13b
            if (r11 != r14) goto L144
        L13b:
            Ba.f0 r11 = new Ba.f0
            r12 = 1
            r11.<init>(r2, r12)
            r8.t(r11)
        L144:
            oi.l r11 = (p308oi.l) r11
            r8.Y(r15)
            O0.i r9 = V0.L.a(r9, r11)
            r8.Y(r15)
            goto L19e
        L151:
            z0.C0 r9 = r2.f2235s
            java.lang.Object r9 = r9.getValue()
            boolean r9 = r3.equals(r9)
            if (r9 == 0) goto L194
            r9 = -16414264(0xffffffffff0589c8, float:-1.7750272E38)
            r8.P(r9)
            O0.i r9 = com.apple.android.music.library3.X0.j(r11)
            r11 = -1663095314(0xffffffff9cdf2dee, float:-1.4768775E-21)
            r8.P(r11)
            r11 = r6 & 112(0x70, float:1.57E-43)
            r12 = 32
            if (r11 != r12) goto L175
            r12 = 1
            goto L176
        L175:
            r12 = r15
        L176:
            java.lang.Object r11 = r8.A()
            if (r12 != 0) goto L17e
            if (r11 != r14) goto L187
        L17e:
            Ck.W r11 = new Ck.W
            r12 = 0
            r11.<init>(r2, r12)
            r8.t(r11)
        L187:
            oi.l r11 = (p308oi.l) r11
            r8.Y(r15)
            O0.i r9 = V0.L.a(r9, r11)
            r8.Y(r15)
            goto L19e
        L194:
            r9 = -16142952(0xffffffffff09ad98, float:-1.8300559E38)
            r8.P(r9)
            r8.Y(r15)
            r9 = r13
        L19e:
            O0.i r9 = r10.d1(r9)
            java.lang.Object r7 = r7.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            int r6 = r6 >> 3
            r11 = 466046(0x71c7e, float:6.5307E-40)
            r6 = r6 & r11
            r21 = r7
            r7 = r4
            r4 = r9
            r9 = r6
            r6 = r21
            Ck.C1040z.a(r2, r3, r4, r5, r6, r7, r8, r9)
            r4 = r10
            r6 = r13
        L1be:
            z0.S0 r10 = r8.a0()
            if (r10 == 0) goto L1d5
            Ck.X r0 = new Ck.X
            r2 = r23
            r3 = r24
            r7 = r28
            r8 = r30
            r9 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f85921d = r0
        L1d5:
            return
    }

    public static final Ck.c0 b(V.Z r21, p308oi.r r22, p506z0.InterfaceC6988n r23) {
            r0 = r21
            r1 = r23
            r2 = 0
            java.lang.String r3 = "lazyGridState"
            kotlin.jvm.internal.l.g(r0, r3)
            java.lang.String r3 = "onMove"
            r4 = r22
            kotlin.jvm.internal.l.g(r4, r3)
            r3 = 1209098259(0x48116013, float:148864.3)
            r1.P(r3)
            float r3 = (float) r2
            S.T0 r5 = new S.T0
            r5.<init>(r3, r3, r3, r3)
            float r6 = Ck.C1035u.f2411a
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            r8 = -1246997158(0xffffffffb5ac555a, float:-1.2839839E-6)
            r1.P(r8)
            boolean r8 = r1.O(r0)
            java.lang.Object r9 = r1.A()
            if (r8 != 0) goto L33
            if (r9 != r7) goto L3b
        L33:
            Ck.V r9 = new Ck.V
            r9.<init>(r0, r2)
            r1.t(r9)
        L3b:
            oi.a r9 = (p308oi.a) r9
            r1.J()
            Ck.u0 r2 = com.apple.android.music.library3.W.d(r0, r9, r1)
            Ck.t0 r8 = Ck.t0.SWAP
            z0.E1 r9 = p312p1.C5675o0.f67966h
            java.lang.Object r9 = r1.y(r9)
            O1.c r9 = (O1.c) r9
            float r14 = r9.A1(r6)
            java.lang.Object r10 = r1.A()
            if (r10 != r7) goto L67
            z0.S r10 = p506z0.V.f85954a
            ei.e r10 = r1.p()
            z0.e1 r11 = new z0.e1
            r11.<init>(r10)
            r1.t(r11)
            r10 = r11
        L67:
            r12 = r10
            Nj.G r12 = (Nj.G) r12
            z0.t0 r13 = C4.f.j(r22, r23)
            z0.E1 r4 = p312p1.C5675o0.f67971n
            java.lang.Object r4 = r1.y(r4)
            O1.n r4 = (O1.n) r4
            float r10 = S.O0.d(r5, r4)
            float r10 = r9.A1(r10)
            float r11 = S.O0.c(r5, r4)
            float r11 = r9.A1(r11)
            float r15 = r9.A1(r3)
            float r3 = r9.A1(r3)
            Ck.a r9 = new Ck.a
            r9.<init>(r10, r11, r15, r3)
            r3 = -1246964004(0xffffffffb5acd6dc, float:-1.2877531E-6)
            r1.P(r3)
            boolean r3 = r1.O(r12)
            boolean r10 = r1.O(r0)
            r3 = r3 | r10
            boolean r6 = r1.d(r6)
            r3 = r3 | r6
            boolean r5 = r1.O(r5)
            r3 = r3 | r5
            boolean r5 = r1.O(r2)
            r3 = r3 | r5
            java.lang.Object r5 = r1.A()
            if (r3 != 0) goto Lb9
            if (r5 != r7) goto Le6
        Lb9:
            Ck.c0 r10 = new Ck.c0
            java.lang.String r3 = "scope"
            kotlin.jvm.internal.l.g(r12, r3)
            java.lang.String r3 = "scroller"
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.String r3 = "scrollMoveMode"
            kotlin.jvm.internal.l.g(r8, r3)
            java.lang.String r3 = "layoutDirection"
            kotlin.jvm.internal.l.g(r4, r3)
            Ck.b0 r11 = new Ck.b0
            r11.<init>(r0)
            r19 = 0
            r20 = 768(0x300, float:1.076E-42)
            r16 = r2
            r18 = r4
            r17 = r8
            r15 = r9
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r1.t(r10)
            r5 = r10
        Le6:
            Ck.c0 r5 = (Ck.c0) r5
            r1.J()
            r1.J()
            return r5
    }
}
