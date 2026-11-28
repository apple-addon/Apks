package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f78429a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f78430b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f78431c = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements androidx.compose.ui.input.pointer.PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f78432a;

        public a(p308oi.a<kotlin.Unit> r1) {
                r0 = this;
                r0.<init>()
                r0.f78432a = r1
                return
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final java.lang.Object invoke(p173i1.E r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
                r6 = this;
                C9.k r3 = new C9.k
                oi.a<kotlin.Unit> r6 = r6.f78432a
                r0 = 14
                r3.<init>(r6, r0)
                r1 = 0
                r2 = 0
                r5 = 7
                r0 = r7
                r4 = r8
                java.lang.Object r6 = O.n1.e(r0, r1, r2, r3, r4, r5)
                fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
                if (r6 != r7) goto L17
                return r6
            L17:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f78433a = null;

        static {
                w0.o4[] r0 = p446w0.EnumC6468o4.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                w0.o4 r1 = p446w0.EnumC6468o4.Hidden     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                w0.o4 r1 = p446w0.EnumC6468o4.PartiallyExpanded     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                w0.o4 r1 = p446w0.EnumC6468o4.Expanded     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                w0.N2.b.f78433a = r0
                return
        }
    }

    static {
            r0 = 48
            float r0 = (float) r0
            p446w0.N2.f78429a = r0
            r0 = 24
            float r0 = (float) r0
            p446w0.N2.f78430b = r0
            r0 = 1056964608(0x3f000000, float:0.5)
            r1 = 0
            long r0 = V0.C2551q.a(r0, r1)
            p446w0.N2.f78431c = r0
            return
    }

    public static final void a(p308oi.a r30, O0.i r31, p446w0.C6461n4 r32, float r33, boolean r34, V0.f0 r35, long r36, long r38, float r40, long r41, p308oi.p r43, p446w0.C6528x2 r44, p446w0.O2 r45, H0.h r46, p506z0.InterfaceC6988n r47, int r48, int r49, int r50) {
            r1 = r30
            r3 = r32
            r0 = r48
            r2 = r50
            r4 = 2
            r6 = 32
            r7 = 1904798512(0x7188eb30, float:1.3559771E30)
            r8 = r47
            z0.q r7 = r8.i(r7)
            r8 = r0 & 6
            if (r8 != 0) goto L23
            boolean r8 = r7.C(r1)
            if (r8 == 0) goto L20
            r8 = 4
            goto L21
        L20:
            r8 = r4
        L21:
            r8 = r8 | r0
            goto L24
        L23:
            r8 = r0
        L24:
            r10 = r2 & 2
            if (r10 == 0) goto L2d
            r8 = r8 | 48
        L2a:
            r11 = r31
            goto L3e
        L2d:
            r11 = r0 & 48
            if (r11 != 0) goto L2a
            r11 = r31
            boolean r12 = r7.O(r11)
            if (r12 == 0) goto L3b
            r12 = r6
            goto L3d
        L3b:
            r12 = 16
        L3d:
            r8 = r8 | r12
        L3e:
            r12 = r0 & 384(0x180, float:5.38E-43)
            if (r12 != 0) goto L4e
            boolean r12 = r7.O(r3)
            if (r12 == 0) goto L4b
            r12 = 256(0x100, float:3.59E-43)
            goto L4d
        L4b:
            r12 = 128(0x80, float:1.8E-43)
        L4d:
            r8 = r8 | r12
        L4e:
            r8 = r8 | 27648(0x6c00, float:3.8743E-41)
            r12 = 196608(0x30000, float:2.75506E-40)
            r12 = r12 & r0
            if (r12 != 0) goto L6a
            r12 = r2 & 32
            if (r12 != 0) goto L64
            r12 = r35
            boolean r14 = r7.O(r12)
            if (r14 == 0) goto L66
            r14 = 131072(0x20000, float:1.83671E-40)
            goto L68
        L64:
            r12 = r35
        L66:
            r14 = 65536(0x10000, float:9.1835E-41)
        L68:
            r8 = r8 | r14
            goto L6c
        L6a:
            r12 = r35
        L6c:
            r14 = 1572864(0x180000, float:2.204052E-39)
            r14 = r14 & r0
            if (r14 != 0) goto L87
            r14 = r2 & 64
            if (r14 != 0) goto L80
            r14 = r36
            boolean r16 = r7.f(r14)
            if (r16 == 0) goto L82
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto L84
        L80:
            r14 = r36
        L82:
            r16 = 524288(0x80000, float:7.34684E-40)
        L84:
            r8 = r8 | r16
            goto L89
        L87:
            r14 = r36
        L89:
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r16 = r0 & r16
            if (r16 != 0) goto L93
            r16 = 4194304(0x400000, float:5.877472E-39)
            r8 = r8 | r16
        L93:
            r16 = 100663296(0x6000000, float:2.4074124E-35)
            r8 = r8 | r16
            r16 = 805306368(0x30000000, float:4.656613E-10)
            r16 = r0 & r16
            if (r16 != 0) goto Lb7
            r4 = r2 & 512(0x200, float:7.17E-43)
            r17 = r6
            if (r4 != 0) goto Laf
            r4 = 1
            r5 = r41
            boolean r18 = r7.f(r5)
            if (r18 == 0) goto Lb2
            r18 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lb4
        Laf:
            r4 = 1
            r5 = r41
        Lb2:
            r18 = 268435456(0x10000000, float:2.524355E-29)
        Lb4:
            r8 = r8 | r18
            goto Lbc
        Lb7:
            r17 = r6
            r4 = 1
            r5 = r41
        Lbc:
            r47 = r4
            r4 = r2 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto Lc9
            r16 = 3078(0xc06, float:4.313E-42)
            r9 = r43
        Lc6:
            r13 = r16
            goto Ldf
        Lc9:
            r18 = r49 & 6
            r9 = r43
            if (r18 != 0) goto Ldd
            boolean r19 = r7.C(r9)
            if (r19 == 0) goto Ld8
            r16 = 4
            goto Lda
        Ld8:
            r16 = 2
        Lda:
            r16 = r49 | r16
            goto Lc6
        Ldd:
            r13 = r49
        Ldf:
            r13 = r13 | 400(0x190, float:5.6E-43)
            r19 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r8 & r19
            r19 = r4
            r4 = 306783378(0x12492492, float:6.3469493E-28)
            r5 = 0
            if (r0 != r4) goto Lf7
            r0 = r13 & 1171(0x493, float:1.641E-42)
            r4 = 1170(0x492, float:1.64E-42)
            if (r0 == r4) goto Lf5
            goto Lf7
        Lf5:
            r0 = r5
            goto Lf9
        Lf7:
            r0 = r47
        Lf9:
            r4 = r8 & 1
            boolean r0 = r7.s(r4, r0)
            if (r0 == 0) goto L379
            r7.z0()
            r0 = r48 & 1
            r4 = -1908408321(0xffffffff8e3fffff, float:-2.3665825E-30)
            r6 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r13 = -3670017(0xffffffffffc7ffff, float:NaN)
            r20 = -458753(0xfffffffffff8ffff, float:NaN)
            if (r0 == 0) goto L144
            boolean r0 = r7.g0()
            if (r0 == 0) goto L11b
            goto L144
        L11b:
            r7.I()
            r0 = r2 & 32
            if (r0 == 0) goto L124
            r8 = r8 & r20
        L124:
            r0 = r2 & 64
            if (r0 == 0) goto L129
            r8 = r8 & r13
        L129:
            r0 = r8 & r6
            r6 = r2 & 512(0x200, float:7.17E-43)
            if (r6 == 0) goto L131
            r0 = r8 & r4
        L131:
            r13 = r34
            r20 = r38
            r19 = r40
            r22 = r41
            r4 = r45
            r10 = r0
            r6 = r9
            r8 = r14
            r0 = r44
            r14 = r12
            r12 = r33
            goto L196
        L144:
            if (r10 == 0) goto L149
            O0.i$a r0 = O0.i.a.f14365a
            r11 = r0
        L149:
            float r0 = p446w0.A.f77937c
            r10 = r2 & 32
            if (r10 == 0) goto L15a
            w0.A r10 = p446w0.A.f77935a
            y0.J r10 = p486y0.L.f84287b
            V0.f0 r10 = p446w0.C6391d4.b(r10, r7)
            r8 = r8 & r20
            r12 = r10
        L15a:
            r10 = r2 & 64
            if (r10 == 0) goto L167
            w0.A r10 = p446w0.A.f77935a
            y0.m r10 = p486y0.L.f84286a
            long r14 = p446w0.C6478q0.e(r10, r7)
            r8 = r8 & r13
        L167:
            long r20 = p446w0.C6478q0.b(r14, r7)
            r6 = r6 & r8
            float r10 = (float) r5
            r13 = r2 & 512(0x200, float:7.17E-43)
            if (r13 == 0) goto L179
            w0.A r6 = p446w0.A.f77935a
            long r22 = p446w0.A.b(r7)
            r4 = r4 & r8
            goto L17c
        L179:
            r22 = r41
            r4 = r6
        L17c:
            if (r19 == 0) goto L181
            H0.h r6 = p446w0.C6484r0.f79668a
            goto L182
        L181:
            r6 = r9
        L182:
            w0.x2 r8 = p446w0.C6528x2.f79962a
            w0.O2 r9 = new w0.O2
            r9.<init>(r5)
            r13 = r47
            r19 = r10
            r10 = r4
            r4 = r9
            r29 = r12
            r12 = r0
            r0 = r8
            r8 = r14
            r14 = r29
        L196:
            r7.Z()
            y0.A r15 = p486y0.A.DefaultSpatial
            I.E r5 = p446w0.U2.b(r15, r7)
            I.E r15 = p446w0.U2.b(r15, r7)
            r31 = r0
            y0.A r0 = p486y0.A.FastEffects
            I.E r0 = p446w0.U2.b(r0, r7)
            r2 = r10 & 896(0x380, float:1.256E-42)
            r2 = r2 ^ 384(0x180, float:5.38E-43)
            r39 = r4
            r4 = 256(0x100, float:3.59E-43)
            if (r2 <= r4) goto L1bb
            boolean r16 = r7.O(r3)
            if (r16 != 0) goto L1bf
        L1bb:
            r3 = r10 & 384(0x180, float:5.38E-43)
            if (r3 != r4) goto L1c2
        L1bf:
            r3 = r47
            goto L1c3
        L1c2:
            r3 = 0
        L1c3:
            boolean r4 = r7.C(r15)
            r3 = r3 | r4
            boolean r4 = r7.C(r0)
            r3 = r3 | r4
            boolean r4 = r7.C(r5)
            r3 = r3 | r4
            java.lang.Object r4 = r7.A()
            r36 = r0
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != 0) goto L1e2
            if (r4 != r0) goto L1df
            goto L1e2
        L1df:
            r3 = r32
            goto L1f9
        L1e2:
            com.apple.android.music.mli.i r3 = new com.apple.android.music.mli.i
            r4 = 1
            r34 = r32
            r33 = r3
            r38 = r4
            r37 = r5
            r35 = r15
            r33.<init>(r34, r35, r36, r37, r38)
            r4 = r33
            r3 = r34
            r7.t(r4)
        L1f9:
            oi.a r4 = (p308oi.a) r4
            z0.S r5 = p506z0.V.f85954a
            r7.D(r4)
            java.lang.Object r4 = r7.A()
            if (r4 != r0) goto L20e
            ei.e r4 = r7.p()
            z0.e1 r4 = I.B0.f(r4, r7)
        L20e:
            Nj.G r4 = (Nj.G) r4
            r5 = 256(0x100, float:3.59E-43)
            if (r2 <= r5) goto L21a
            boolean r15 = r7.O(r3)
            if (r15 != 0) goto L21e
        L21a:
            r15 = r10 & 384(0x180, float:5.38E-43)
            if (r15 != r5) goto L221
        L21e:
            r5 = r47
            goto L222
        L221:
            r5 = 0
        L222:
            boolean r15 = r7.C(r4)
            r5 = r5 | r15
            r15 = r10 & 14
            r33 = r5
            r5 = 4
            if (r15 != r5) goto L231
            r5 = r47
            goto L232
        L231:
            r5 = 0
        L232:
            r5 = r33 | r5
            r33 = r5
            java.lang.Object r5 = r7.A()
            if (r33 != 0) goto L23e
            if (r5 != r0) goto L246
        L23e:
            w0.u2 r5 = new w0.u2
            r5.<init>(r4, r3, r1)
            r7.t(r5)
        L246:
            oi.a r5 = (p308oi.a) r5
            boolean r24 = r7.C(r4)
            r33 = r5
            r5 = 256(0x100, float:3.59E-43)
            if (r2 <= r5) goto L258
            boolean r16 = r7.O(r3)
            if (r16 != 0) goto L25b
        L258:
            r34 = r6
            goto L25e
        L25b:
            r34 = r6
            goto L262
        L25e:
            r6 = r10 & 384(0x180, float:5.38E-43)
            if (r6 != r5) goto L265
        L262:
            r5 = r47
            goto L266
        L265:
            r5 = 0
        L266:
            r5 = r24 | r5
            r6 = 4
            if (r15 != r6) goto L26e
            r6 = r47
            goto L26f
        L26e:
            r6 = 0
        L26f:
            r5 = r5 | r6
            java.lang.Object r6 = r7.A()
            if (r5 != 0) goto L27c
            if (r6 != r0) goto L279
            goto L27c
        L279:
            r5 = r47
            goto L286
        L27c:
            b0.w1 r6 = new b0.w1
            r5 = r47
            r6.<init>(r4, r3, r1, r5)
            r7.t(r6)
        L286:
            oi.l r6 = (p308oi.l) r6
            java.lang.Object r5 = r7.A()
            if (r5 != r0) goto L296
            r5 = 0
            I.c r5 = I.C1235e.a(r5)
            r7.t(r5)
        L296:
            I.c r5 = (I.C1231c) r5
            r35 = r6
            r6 = 256(0x100, float:3.59E-43)
            if (r2 <= r6) goto L2a4
            boolean r16 = r7.O(r3)
            if (r16 != 0) goto L2a7
        L2a4:
            r16 = r2
            goto L2aa
        L2a7:
            r16 = r2
            goto L2ae
        L2aa:
            r2 = r10 & 384(0x180, float:5.38E-43)
            if (r2 != r6) goto L2b0
        L2ae:
            r2 = 1
            goto L2b1
        L2b0:
            r2 = 0
        L2b1:
            boolean r24 = r7.C(r4)
            r2 = r2 | r24
            boolean r24 = r7.C(r5)
            r2 = r2 | r24
            r6 = 4
            if (r15 != r6) goto L2c2
            r6 = 1
            goto L2c3
        L2c2:
            r6 = 0
        L2c3:
            r2 = r2 | r6
            java.lang.Object r6 = r7.A()
            if (r2 != 0) goto L2cc
            if (r6 != r0) goto L2d4
        L2cc:
            w0.v2 r6 = new w0.v2
            r6.<init>(r3, r4, r5, r1)
            r7.t(r6)
        L2d4:
            r25 = r6
            oi.a r25 = (p308oi.a) r25
            w0.B2 r2 = new w0.B2
            r6 = r3
            r26 = r10
            r27 = r16
            r17 = r20
            r1 = 1
            r21 = r31
            r20 = r34
            r10 = r35
            r31 = r0
            r0 = r7
            r15 = r8
            r7 = r39
            r9 = r4
            r8 = r5
            r3 = r22
            r5 = r33
            r22 = r46
            r2.<init>(r3, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r17, r19, r20, r21, r22)
            r22 = r3
            r3 = r6
            r4 = 1010026864(0x3c33c970, float:0.010973319)
            H0.h r2 = H0.i.c(r4, r1, r2, r0)
            r4 = 29056(0x7180, float:4.0716E-41)
            r39 = r0
            r38 = r2
            r40 = r4
            r36 = r7
            r37 = r8
            r34 = r17
            r33 = r25
            p446w0.S2.a(r33, r34, r36, r37, r38, r39, r40)
            x0.v<w0.o4> r2 = r3.f79432d
            x0.V r2 = r2.e()
            w0.o4 r4 = p446w0.EnumC6468o4.Expanded
            boolean r2 = r2.f(r4)
            if (r2 == 0) goto L35c
            r2 = 748459762(0x2c9c96f2, float:4.450545E-12)
            r0.P(r2)
            r2 = r27
            r5 = 256(0x100, float:3.59E-43)
            if (r2 <= r5) goto L336
            boolean r2 = r0.O(r3)
            if (r2 != 0) goto L33c
        L336:
            r4 = r26
            r2 = r4 & 384(0x180, float:5.38E-43)
            if (r2 != r5) goto L33e
        L33c:
            r5 = r1
            goto L33f
        L33e:
            r5 = 0
        L33f:
            java.lang.Object r1 = r0.A()
            if (r5 != 0) goto L349
            r2 = r31
            if (r1 != r2) goto L352
        L349:
            w0.C2 r1 = new w0.C2
            r2 = 0
            r1.<init>(r3, r2)
            r0.t(r1)
        L352:
            oi.p r1 = (p308oi.p) r1
            p506z0.V.g(r3, r1, r0)
            r1 = 0
            r0.Y(r1)
            goto L366
        L35c:
            r1 = 0
            r2 = 748521266(0x2c9d8732, float:4.477218E-12)
            r0.P(r2)
            r0.Y(r1)
        L366:
            r4 = r15
            r16 = r7
            r7 = r4
            r2 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r9 = r17
            r11 = r19
            r14 = r20
            r15 = r21
            r12 = r22
            goto L38f
        L379:
            r0 = r7
            r0.I()
            r4 = r33
            r5 = r34
            r16 = r45
            r2 = r11
            r6 = r12
            r7 = r14
            r11 = r40
            r12 = r41
            r15 = r44
            r14 = r9
            r9 = r38
        L38f:
            z0.S0 r0 = r0.a0()
            if (r0 == 0) goto L3ab
            r1 = r0
            w0.w2 r0 = new w0.w2
            r17 = r46
            r18 = r48
            r19 = r49
            r20 = r50
            r28 = r1
            r1 = r30
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r9, r11, r12, r14, r15, r16, r17, r18, r19, r20)
            r1 = r28
            r1.f85921d = r0
        L3ab:
            return
    }

    public static final void b(I.C1231c r36, Nj.G r37, p308oi.a r38, p308oi.l r39, O0.i r40, p446w0.C6461n4 r41, float r42, boolean r43, V0.f0 r44, long r45, long r47, float r49, p308oi.p r50, p308oi.p r51, H0.h r52, p506z0.InterfaceC6988n r53, int r54) {
            r1 = r36
            r9 = r39
            r10 = r40
            r3 = r41
            r11 = r42
            r8 = r43
            S.q r0 = S.C2086q.f18836a
            r2 = -37400432(0xfffffffffdc55090, float:-3.2784527E37)
            r4 = r53
            z0.q r13 = r4.i(r2)
            boolean r2 = r13.C(r1)
            if (r2 == 0) goto L20
            r2 = 32
            goto L22
        L20:
            r2 = 16
        L22:
            r2 = r54 | r2
            r7 = r37
            boolean r6 = r13.C(r7)
            if (r6 == 0) goto L2f
            r6 = 256(0x100, float:3.59E-43)
            goto L31
        L2f:
            r6 = 128(0x80, float:1.8E-43)
        L31:
            r2 = r2 | r6
            r6 = r38
            boolean r16 = r13.C(r6)
            r17 = 2048(0x800, float:2.87E-42)
            r18 = 1024(0x400, float:1.435E-42)
            if (r16 == 0) goto L41
            r16 = r17
            goto L43
        L41:
            r16 = r18
        L43:
            r2 = r2 | r16
            boolean r16 = r13.C(r9)
            r19 = 8192(0x2000, float:1.148E-41)
            if (r16 == 0) goto L50
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L52
        L50:
            r16 = r19
        L52:
            r2 = r2 | r16
            boolean r16 = r13.O(r10)
            r20 = 65536(0x10000, float:9.1835E-41)
            r21 = 131072(0x20000, float:1.83671E-40)
            if (r16 == 0) goto L61
            r16 = r21
            goto L63
        L61:
            r16 = r20
        L63:
            r2 = r2 | r16
            boolean r16 = r13.O(r3)
            if (r16 == 0) goto L6e
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto L70
        L6e:
            r16 = 524288(0x80000, float:7.34684E-40)
        L70:
            r2 = r2 | r16
            boolean r16 = r13.d(r11)
            if (r16 == 0) goto L7b
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto L7d
        L7b:
            r16 = 4194304(0x400000, float:5.877472E-39)
        L7d:
            r2 = r2 | r16
            boolean r16 = r13.c(r8)
            if (r16 == 0) goto L88
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto L8a
        L88:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        L8a:
            r2 = r2 | r16
            r15 = r44
            boolean r23 = r13.O(r15)
            if (r23 == 0) goto L97
            r23 = 536870912(0x20000000, float:1.0842022E-19)
            goto L99
        L97:
            r23 = 268435456(0x10000000, float:2.524355E-29)
        L99:
            r23 = r2 | r23
            r5 = r45
            boolean r24 = r13.f(r5)
            if (r24 == 0) goto La8
            r24 = 4
        La5:
            r4 = r47
            goto Lab
        La8:
            r24 = 2
            goto La5
        Lab:
            boolean r6 = r13.f(r4)
            if (r6 == 0) goto Lb4
            r6 = 32
            goto Lb6
        Lb4:
            r6 = 16
        Lb6:
            r6 = r24 | r6
            r14 = r49
            boolean r24 = r13.d(r14)
            if (r24 == 0) goto Lc3
            r16 = 256(0x100, float:3.59E-43)
            goto Lc5
        Lc3:
            r16 = 128(0x80, float:1.8E-43)
        Lc5:
            r6 = r6 | r16
            r2 = r50
            boolean r22 = r13.C(r2)
            if (r22 == 0) goto Ld0
            goto Ld2
        Ld0:
            r17 = r18
        Ld2:
            r6 = r6 | r17
            r12 = r51
            r17 = 1
            boolean r18 = r13.C(r12)
            if (r18 == 0) goto Le0
            r19 = 16384(0x4000, float:2.2959E-41)
        Le0:
            r6 = r6 | r19
            r2 = r52
            boolean r18 = r13.C(r2)
            if (r18 == 0) goto Lec
            r20 = r21
        Lec:
            r18 = r6 | r20
            r6 = 306783379(0x12492493, float:6.34695E-28)
            r6 = r23 & r6
            r2 = 306783378(0x12492492, float:6.3469493E-28)
            if (r6 != r2) goto L105
            r2 = 74899(0x12493, float:1.04956E-40)
            r2 = r18 & r2
            r5 = 74898(0x12492, float:1.04954E-40)
            if (r2 == r5) goto L103
            goto L105
        L103:
            r2 = 0
            goto L107
        L105:
            r2 = r17
        L107:
            r5 = r23 & 1
            boolean r2 = r13.s(r5, r2)
            if (r2 == 0) goto L2c2
            r13.z0()
            r2 = r54 & 1
            if (r2 == 0) goto L120
            boolean r2 = r13.g0()
            if (r2 == 0) goto L11d
            goto L120
        L11d:
            r13.I()
        L120:
            r13.Z()
            r2 = 2132018796(0x7f14066c, float:1.9675909E38)
            java.lang.String r2 = B3.h.l(r13, r2)
            O0.e r5 = O0.c.a.f14340b
            O0.i r0 = r0.a(r10, r5)
            r5 = 0
            r6 = r17
            O0.i r0 = S.C2062f1.t(r0, r5, r11, r6)
            r5 = 1065353216(0x3f800000, float:1.0)
            O0.i r0 = S.C2062f1.e(r0, r5)
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            r19 = 3670016(0x380000, float:5.142788E-39)
            O0.i$a r6 = O0.i.a.f14365a
            r21 = 1572864(0x180000, float:2.204052E-39)
            if (r8 == 0) goto L182
            r4 = -1582035383(0xffffffffa1b40e49, float:-1.2201056E-18)
            r13.P(r4)
            r4 = r23 & r19
            r4 = r4 ^ r21
            r7 = 1048576(0x100000, float:1.469368E-39)
            if (r4 <= r7) goto L15b
            boolean r4 = r13.O(r3)
            if (r4 != 0) goto L15f
        L15b:
            r4 = r23 & r21
            if (r4 != r7) goto L161
        L15f:
            r4 = 1
            goto L162
        L161:
            r4 = 0
        L162:
            java.lang.Object r7 = r13.A()
            if (r4 != 0) goto L16a
            if (r7 != r5) goto L176
        L16a:
            O.D0 r4 = O.D0.Vertical
            float r7 = p446w0.C6440k4.f79331a
            w0.h4 r7 = new w0.h4
            r7.<init>(r3, r9, r4)
            r13.t(r7)
        L176:
            h1.a r7 = (p154h1.a) r7
            r4 = 0
            O0.i r6 = p154h1.f.a(r6, r7, r4)
            r4 = 0
            r13.Y(r4)
            goto L18c
        L182:
            r4 = 0
            r7 = -1582020872(0xffffffffa1b446f8, float:-1.221606E-18)
            r13.P(r7)
            r13.Y(r4)
        L18c:
            O0.i r0 = r0.d1(r6)
            x0.v<w0.o4> r4 = r3.f79432d
            O.D0 r6 = O.D0.Vertical
            r7 = r23 & r19
            r7 = r7 ^ r21
            r8 = 1048576(0x100000, float:1.469368E-39)
            if (r7 <= r8) goto L1a2
            boolean r19 = r13.O(r3)
            if (r19 != 0) goto L1a6
        L1a2:
            r10 = r23 & r21
            if (r10 != r8) goto L1a8
        L1a6:
            r8 = 1
            goto L1a9
        L1a8:
            r8 = 0
        L1a9:
            java.lang.Object r10 = r13.A()
            if (r8 != 0) goto L1b1
            if (r10 != r5) goto L1ba
        L1b1:
            com.apple.android.music.commerce.fragments.J r10 = new com.apple.android.music.commerce.fragments.J
            r8 = 1
            r10.<init>(r3, r8)
            r13.t(r10)
        L1ba:
            oi.p r10 = (p308oi.p) r10
            O0.i r26 = p466x0.C6745n.b(r0, r4, r6, r10)
            x0.v<w0.o4> r0 = r3.f79432d
            x0.u r0 = r0.f82714f
            if (r43 == 0) goto L1cf
            boolean r4 = r3.d()
            if (r4 == 0) goto L1cf
            r29 = 1
            goto L1d1
        L1cf:
            r29 = 0
        L1d1:
            x0.v<w0.o4> r4 = r3.f79432d
            z0.C0 r4 = r4.l
            java.lang.Object r4 = r4.getValue()
            if (r4 == 0) goto L1de
            r31 = 1
            goto L1e0
        L1de:
            r31 = 0
        L1e0:
            r10 = 57344(0xe000, float:8.0356E-41)
            r4 = r23 & r10
            r8 = 16384(0x4000, float:2.2959E-41)
            if (r4 != r8) goto L1eb
            r4 = 1
            goto L1ec
        L1eb:
            r4 = 0
        L1ec:
            java.lang.Object r8 = r13.A()
            if (r4 != 0) goto L1f4
            if (r8 != r5) goto L1fd
        L1f4:
            w0.F2 r8 = new w0.F2
            r4 = 0
            r8.<init>(r9, r4)
            r13.t(r8)
        L1fd:
            r32 = r8
            oi.q r32 = (p308oi.q) r32
            r30 = 0
            r33 = 0
            r34 = 168(0xa8, float:2.35E-43)
            r27 = r0
            r28 = r6
            O0.i r0 = O.C1737a0.a(r26, r27, r28, r29, r30, r31, r32, r33, r34)
            boolean r4 = r13.O(r2)
            java.lang.Object r6 = r13.A()
            if (r4 != 0) goto L21b
            if (r6 != r5) goto L225
        L21b:
            W.n r6 = new W.n
            r4 = 13
            r6.<init>(r2, r4)
            r13.t(r6)
        L225:
            oi.l r6 = (p308oi.l) r6
            r4 = 0
            O0.i r0 = p447w1.v.b(r0, r4, r6)
            x0.v<w0.o4> r2 = r3.f79432d
            z0.z0 r2 = r2.f82718j
            float r2 = r2.a()
            int r2 = (int) r2
            if (r2 >= 0) goto L238
            r2 = r4
        L238:
            S.L r6 = new S.L
            r6.<init>(r2)
            O0.i r0 = S.y1.a(r0, r6)
            r8 = 1048576(0x100000, float:1.469368E-39)
            if (r7 <= r8) goto L24b
            boolean r2 = r13.O(r3)
            if (r2 != 0) goto L24f
        L24b:
            r2 = r23 & r21
            if (r2 != r8) goto L251
        L24f:
            r6 = 1
            goto L252
        L251:
            r6 = r4
        L252:
            r2 = r23 & 112(0x70, float:1.57E-43)
            r7 = 32
            if (r2 == r7) goto L25e
            boolean r2 = r13.C(r1)
            if (r2 == 0) goto L25f
        L25e:
            r4 = 1
        L25f:
            r2 = r6 | r4
            java.lang.Object r4 = r13.A()
            if (r2 != 0) goto L269
            if (r4 != r5) goto L272
        L269:
            W.t r4 = new W.t
            r2 = 5
            r4.<init>(r3, r2, r1)
            r13.t(r4)
        L272:
            oi.l r4 = (p308oi.l) r4
            O0.i r0 = V0.L.a(r0, r4)
            Sb.p5 r2 = new Sb.p5
            r4 = 7
            r2.<init>(r3, r4)
            O0.i r16 = V0.L.a(r0, r2)
            w0.M2 r0 = new w0.M2
            r7 = r37
            r6 = r38
            r8 = r43
            r4 = r50
            r5 = r52
            r2 = r1
            r1 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r1 = 728743275(0x2b6fbd6b, float:8.5172727E-13)
            r6 = 1
            H0.h r22 = H0.i.c(r1, r6, r0, r13)
            int r0 = r23 >> 24
            r0 = r0 & 112(0x70, float:1.57E-43)
            r1 = 12582912(0xc00000, float:1.7632415E-38)
            r0 = r0 | r1
            int r1 = r18 << 6
            r2 = r1 & 896(0x380, float:1.256E-42)
            r0 = r0 | r2
            r2 = r1 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r2
            r1 = r1 & r10
            r24 = r0 | r1
            r20 = 0
            r21 = 0
            r25 = 96
            r17 = r47
            r23 = r13
            r19 = r14
            r14 = r15
            r13 = r16
            r15 = r45
            p446w0.C6455m5.a(r13, r14, r15, r17, r19, r20, r21, r22, r23, r24, r25)
            goto L2c7
        L2c2:
            r23 = r13
            r23.I()
        L2c7:
            z0.S0 r0 = r23.a0()
            if (r0 == 0) goto L2f7
            r1 = r0
            w0.s2 r0 = new w0.s2
            r2 = r37
            r3 = r38
            r5 = r40
            r6 = r41
            r8 = r43
            r12 = r47
            r14 = r49
            r15 = r50
            r16 = r51
            r17 = r52
            r18 = r54
            r35 = r1
            r4 = r9
            r7 = r11
            r1 = r36
            r9 = r44
            r10 = r45
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r14, r15, r16, r17, r18)
            r1 = r35
            r1.f85921d = r0
        L2f7:
            return
    }

    public static final void c(long r17, p308oi.a<kotlin.Unit> r19, boolean r20, boolean r21, p506z0.InterfaceC6988n r22, int r23) {
            r1 = r17
            r3 = r19
            r4 = r20
            r5 = r21
            r0 = -391613911(0xffffffffe8a87229, float:-6.3637076E24)
            r6 = r22
            z0.q r9 = r6.i(r0)
            boolean r0 = r9.f(r1)
            if (r0 == 0) goto L19
            r0 = 4
            goto L1a
        L19:
            r0 = 2
        L1a:
            r0 = r23 | r0
            boolean r6 = r9.C(r3)
            r13 = 32
            if (r6 == 0) goto L26
            r6 = r13
            goto L28
        L26:
            r6 = 16
        L28:
            r0 = r0 | r6
            boolean r6 = r9.c(r4)
            if (r6 == 0) goto L32
            r6 = 256(0x100, float:3.59E-43)
            goto L34
        L32:
            r6 = 128(0x80, float:1.8E-43)
        L34:
            r0 = r0 | r6
            boolean r6 = r9.c(r5)
            if (r6 == 0) goto L3e
            r6 = 2048(0x800, float:2.87E-42)
            goto L40
        L3e:
            r6 = 1024(0x400, float:1.435E-42)
        L40:
            r0 = r0 | r6
            r6 = r0 & 1171(0x493, float:1.641E-42)
            r7 = 1170(0x492, float:1.64E-42)
            r14 = 1
            r15 = 0
            if (r6 == r7) goto L4b
            r6 = r14
            goto L4c
        L4b:
            r6 = r15
        L4c:
            r7 = r0 & 1
            boolean r6 = r9.s(r7, r6)
            if (r6 == 0) goto L118
            r6 = 16
            int r6 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r6 == 0) goto L10e
            r6 = -1438582326(0xffffffffaa40f9ca, float:-1.7139689E-13)
            r9.P(r6)
            r6 = 1065353216(0x3f800000, float:1.0)
            if (r4 == 0) goto L66
            r7 = r6
            goto L67
        L66:
            r7 = 0
        L67:
            y0.A r8 = p486y0.A.DefaultEffects
            I.E r8 = p446w0.U2.b(r8, r9)
            r11 = 28
            r10 = r6
            r6 = r7
            r7 = r8
            r8 = 0
            r16 = r10
            r10 = 0
            r12 = r16
            z0.D1 r6 = I.C1239g.b(r6, r7, r8, r9, r10, r11)
            r7 = 2132017930(0x7f14030a, float:1.9674152E38)
            java.lang.String r7 = B3.h.l(r9, r7)
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            O0.i$a r10 = O0.i.a.f14365a
            if (r5 == 0) goto Ld6
            r11 = -1438283579(0xffffffffaa4588c5, float:-1.7544566E-13)
            r9.P(r11)
            r11 = r0 & 112(0x70, float:1.57E-43)
            if (r11 != r13) goto L96
            r16 = r14
            goto L98
        L96:
            r16 = r15
        L98:
            java.lang.Object r12 = r9.A()
            if (r16 != 0) goto La0
            if (r12 != r8) goto La8
        La0:
            w0.N2$a r12 = new w0.N2$a
            r12.<init>(r3)
            r9.t(r12)
        La8:
            androidx.compose.ui.input.pointer.PointerInputEventHandler r12 = (androidx.compose.ui.input.pointer.PointerInputEventHandler) r12
            O0.i r12 = p173i1.M.b(r10, r3, r12)
            boolean r16 = r9.O(r7)
            if (r11 != r13) goto Lb6
            r11 = r14
            goto Lb7
        Lb6:
            r11 = r15
        Lb7:
            r11 = r16 | r11
            java.lang.Object r13 = r9.A()
            if (r11 != 0) goto Lc1
            if (r13 != r8) goto Lca
        Lc1:
            com.apple.mediaservices.amsuikit.pageview.d r13 = new com.apple.mediaservices.amsuikit.pageview.d
            r11 = 1
            r13.<init>(r7, r11, r3)
            r9.t(r13)
        Lca:
            oi.l r13 = (p308oi.l) r13
            O0.i r7 = p447w1.v.b(r12, r14, r13)
            r9.Y(r15)
        Ld3:
            r12 = 1065353216(0x3f800000, float:1.0)
            goto Le1
        Ld6:
            r7 = -1437857391(0xffffffffaa4c0991, float:-1.8122159E-13)
            r9.P(r7)
            r9.Y(r15)
            r7 = r10
            goto Ld3
        Le1:
            O0.i r10 = S.C2062f1.d(r10, r12)
            O0.i r7 = r10.d1(r7)
            r0 = r0 & 14
            r10 = 4
            if (r0 != r10) goto Lef
            goto Lf0
        Lef:
            r14 = r15
        Lf0:
            boolean r0 = r9.O(r6)
            r0 = r0 | r14
            java.lang.Object r10 = r9.A()
            if (r0 != 0) goto Lfd
            if (r10 != r8) goto L105
        Lfd:
            w0.q2 r10 = new w0.q2
            r10.<init>(r1, r6)
            r9.t(r10)
        L105:
            oi.l r10 = (p308oi.l) r10
            H1.n.c(r7, r10, r9, r15)
            r9.Y(r15)
            goto L11b
        L10e:
            r0 = -1437676103(0xffffffffaa4ecdb9, float:-1.836785E-13)
            r9.P(r0)
            r9.Y(r15)
            goto L11b
        L118:
            r9.I()
        L11b:
            z0.S0 r7 = r9.a0()
            if (r7 == 0) goto L12a
            w0.r2 r0 = new w0.r2
            r6 = r23
            r0.<init>(r1, r3, r4, r5, r6)
            r7.f85921d = r0
        L12a:
            return
    }

    public static final float d(V0.M r4, float r5) {
            long r0 = r4.c()
            r2 = 32
            long r0 = r0 >> r2
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            boolean r1 = java.lang.Float.isNaN(r0)
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 != 0) goto L2a
            r1 = 0
            int r3 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r3 != 0) goto L1a
            goto L2a
        L1a:
            float r3 = p446w0.N2.f78429a
            float r4 = r4.A1(r3)
            float r4 = java.lang.Math.min(r4, r0)
            float r4 = O1.q.m(r1, r4, r5)
            float r4 = r4 / r0
            float r2 = r2 - r4
        L2a:
            return r2
    }

    public static final float e(V0.M r4, float r5) {
            long r0 = r4.c()
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            boolean r1 = java.lang.Float.isNaN(r0)
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 != 0) goto L2d
            r1 = 0
            int r3 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r3 != 0) goto L1d
            goto L2d
        L1d:
            float r3 = p446w0.N2.f78430b
            float r4 = r4.A1(r3)
            float r4 = java.lang.Math.min(r4, r0)
            float r4 = O1.q.m(r1, r4, r5)
            float r4 = r4 / r0
            float r2 = r2 - r4
        L2d:
            return r2
    }

    public static final p446w0.C6461n4 f(boolean r11, p506z0.InterfaceC6988n r12, int r13, int r14) {
            r0 = 1
            r14 = r14 & r0
            r1 = 0
            if (r14 == 0) goto L7
            r3 = r1
            goto L8
        L7:
            r3 = r11
        L8:
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            java.lang.Object r14 = r12.A()
            if (r14 != r11) goto L1a
            Bc.a r14 = new Bc.a
            r2 = 10
            r14.<init>(r2)
            r12.t(r14)
        L1a:
            r7 = r14
            oi.l r7 = (p308oi.l) r7
            w0.o4 r6 = p446w0.EnumC6468o4.Hidden
            r14 = r13 & 14
            r14 = r14 | 384(0x180, float:5.38E-43)
            r13 = r13 & 112(0x70, float:1.57E-43)
            r13 = r13 | r14
            float r14 = p446w0.C6440k4.f79331a
            float r14 = p446w0.A.f77938d
            float r2 = p446w0.A.f77939e
            z0.E1 r4 = p312p1.C5675o0.f67966h
            java.lang.Object r4 = r12.y(r4)
            O1.c r4 = (O1.c) r4
            boolean r5 = r12.O(r4)
            boolean r8 = r12.d(r14)
            r5 = r5 | r8
            java.lang.Object r8 = r12.A()
            if (r5 != 0) goto L45
            if (r8 != r11) goto L4d
        L45:
            w0.e4 r8 = new w0.e4
            r8.<init>(r14, r4)
            r12.t(r8)
        L4d:
            oi.a r8 = (p308oi.a) r8
            boolean r14 = r12.O(r4)
            boolean r5 = r12.d(r2)
            r14 = r14 | r5
            java.lang.Object r5 = r12.A()
            if (r14 != 0) goto L60
            if (r5 != r11) goto L68
        L60:
            w0.f4 r5 = new w0.f4
            r5.<init>(r2, r4)
            r12.t(r5)
        L68:
            oi.a r5 = (p308oi.a) r5
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r3)
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            java.lang.Object[] r14 = new java.lang.Object[]{r14, r7, r2}
            Ua.D r2 = new Ua.D
            r2.<init>(r0, r1)
            N5.h0 r4 = new N5.h0
            r4.<init>(r3, r8, r5, r7)
            L0.u r9 = new L0.u
            r9.<init>(r2, r4)
            r2 = r13 & 14
            r2 = r2 ^ 6
            r4 = 4
            if (r2 <= r4) goto L90
            boolean r2 = r12.c(r3)
            if (r2 != 0) goto L94
        L90:
            r2 = r13 & 6
            if (r2 != r4) goto L96
        L94:
            r2 = r0
            goto L97
        L96:
            r2 = r1
        L97:
            boolean r4 = r12.O(r8)
            r2 = r2 | r4
            boolean r4 = r12.O(r5)
            r2 = r2 | r4
            r4 = r13 & 112(0x70, float:1.57E-43)
            r4 = r4 ^ 48
            r10 = 32
            if (r4 <= r10) goto Laf
            boolean r4 = r12.O(r7)
            if (r4 != 0) goto Lb5
        Laf:
            r13 = r13 & 48
            if (r13 != r10) goto Lb4
            goto Lb5
        Lb4:
            r0 = r1
        Lb5:
            r13 = r2 | r0
            boolean r0 = r12.c(r1)
            r13 = r13 | r0
            java.lang.Object r0 = r12.A()
            if (r13 != 0) goto Lc4
            if (r0 != r11) goto Lce
        Lc4:
            w0.g4 r2 = new w0.g4
            r4 = r8
            r2.<init>(r3, r4, r5, r6, r7)
            r12.t(r2)
            r0 = r2
        Lce:
            oi.a r0 = (p308oi.a) r0
            java.lang.Object r11 = L0.d.b(r14, r9, r0, r12, r1)
            w0.n4 r11 = (p446w0.C6461n4) r11
            return r11
    }
}
