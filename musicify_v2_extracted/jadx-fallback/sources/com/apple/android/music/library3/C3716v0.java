package com.apple.android.music.library3;

/* JADX INFO: renamed from: com.apple.android.music.library3.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3716v0 {

    /* JADX INFO: renamed from: com.apple.android.music.library3.v0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.H f44797a;

        public a(com.apple.android.music.library3.H r1) {
                r0 = this;
                r0.<init>()
                r0.f44797a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r27, p506z0.InterfaceC6988n r28, java.lang.Integer r29) {
                r26 = this;
                r0 = r27
                U.d r0 = (U.InterfaceC2404d) r0
                r1 = r28
                z0.n r1 = (p506z0.InterfaceC6988n) r1
                r2 = r29
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.String r3 = "$this$item"
                kotlin.jvm.internal.l.g(r0, r3)
                r0 = r2 & 17
                r2 = 16
                if (r0 != r2) goto L27
                boolean r0 = r1.j()
                if (r0 != 0) goto L22
                goto L27
            L22:
                r1.I()
                goto Le2
            L27:
                O0.i$a r0 = O0.i.a.f14365a
                r2 = 1065353216(0x3f800000, float:1.0)
                O0.i r2 = S.C2062f1.e(r0, r2)
                O0.e r3 = O0.c.a.f14343e
                r4 = 2
                O0.i r2 = S.C2062f1.w(r2, r3, r4)
                S.e$l r3 = S.C2057e.f18733c
                O0.e$a r4 = O0.c.a.f14350m
                r5 = 0
                S.z r3 = S.C2099x.a(r3, r4, r1, r5)
                long r4 = r1.m()
                int r4 = java.lang.Long.hashCode(r4)
                z0.J0 r5 = r1.q()
                O0.i r2 = O0.h.c(r2, r1)
                o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
                r6.getClass()
                o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r7 = r1.k()
                if (r7 == 0) goto Le5
                r1.G()
                boolean r7 = r1.g()
                if (r7 == 0) goto L69
                r1.H(r6)
                goto L6c
            L69:
                r1.r()
            L6c:
                o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r3, r6, r1)
                o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r5, r3, r1)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
                o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r1, r3, r4)
                o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r1, r3)
                o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r2, r3, r1)
                r2 = r26
                com.apple.android.music.library3.H r2 = r2.f44797a
                z0.E1 r3 = Rb.n.f17010e
                java.lang.Object r3 = r1.y(r3)
                bc.g r3 = (p036bc.g) r3
                g8.a r3 = r3.f35706i
                z1.X r21 = r3.d(r1)
                z0.E1 r3 = Rb.n.f17009d
                java.lang.Object r3 = r1.y(r3)
                bc.a r3 = (p036bc.a) r3
                long r3 = r3.f35667z
                K1.h r13 = new K1.h
                r5 = 3
                r13.<init>(r5)
                r24 = 0
                r25 = 130042(0x1fbfa, float:1.82228E-40)
                java.lang.String r2 = r2.f44341a
                r22 = r1
                r1 = r2
                r2 = 0
                r5 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r12 = 0
                r14 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r23 = 0
                p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
                r1 = r22
                r2 = 2131165503(0x7f07013f, float:1.7945225E38)
                float r2 = E1.M.f(r1, r2)
                O0.i r0 = S.C2062f1.f(r0, r2)
                E1.M.c(r0, r1)
                r1.u()
            Le2:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            Le5:
                Nj.K.g()
                r0 = 0
                throw r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.v0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.H f44798a;

        public b(com.apple.android.music.library3.H r1) {
                r0 = this;
                r0.<init>()
                r0.f44798a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r27, p506z0.InterfaceC6988n r28, java.lang.Integer r29) {
                r26 = this;
                r0 = r27
                U.d r0 = (U.InterfaceC2404d) r0
                r1 = r28
                z0.n r1 = (p506z0.InterfaceC6988n) r1
                r2 = r29
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.String r3 = "$this$item"
                kotlin.jvm.internal.l.g(r0, r3)
                r0 = r2 & 17
                r2 = 16
                if (r0 != r2) goto L21
                boolean r0 = r1.j()
                if (r0 != 0) goto L24
            L21:
                r0 = r26
                goto L28
            L24:
                r1.I()
                goto L7e
            L28:
                com.apple.android.music.library3.H r0 = r0.f44798a
                z0.E1 r2 = Rb.n.f17010e
                java.lang.Object r2 = r1.y(r2)
                bc.g r2 = (p036bc.g) r2
                g8.a r2 = r2.f35705h
                z1.X r21 = r2.d(r1)
                z0.E1 r2 = Rb.n.f17009d
                java.lang.Object r2 = r1.y(r2)
                bc.a r2 = (p036bc.a) r2
                long r3 = r2.f35614A
                K1.h r13 = new K1.h
                r2 = 3
                r13.<init>(r2)
                r24 = 0
                r25 = 130042(0x1fbfa, float:1.82228E-40)
                java.lang.String r0 = r0.f44342b
                r2 = 0
                r5 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r12 = 0
                r14 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r23 = 0
                r22 = r1
                r1 = r0
                p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
                r0 = r22
                O0.i$a r1 = O0.i.a.f14365a
                r2 = 2131165503(0x7f07013f, float:1.7945225E38)
                float r2 = E1.M.f(r0, r2)
                O0.i r1 = S.C2062f1.f(r1, r2)
                E1.M.c(r1, r0)
            L7e:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.v0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.H f44799a;

        public c(com.apple.android.music.library3.H r1) {
                r0 = this;
                r0.<init>()
                r0.f44799a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r22, p506z0.InterfaceC6988n r23, java.lang.Integer r24) {
                r21 = this;
                r0 = r22
                U.d r0 = (U.InterfaceC2404d) r0
                r11 = r23
                z0.n r11 = (p506z0.InterfaceC6988n) r11
                r1 = r24
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                java.lang.String r2 = "$this$item"
                kotlin.jvm.internal.l.g(r0, r2)
                r0 = r1 & 17
                r1 = 16
                if (r0 != r1) goto L27
                boolean r0 = r11.j()
                if (r0 != 0) goto L22
                goto L27
            L22:
                r11.I()
                goto L11f
            L27:
                O0.i$a r0 = O0.i.a.f14365a
                r1 = 2131165416(0x7f0700e8, float:1.7945048E38)
                float r1 = E1.M.f(r11, r1)
                O0.i r1 = S.C2062f1.f(r0, r1)
                E1.M.c(r1, r11)
                r1 = 1065353216(0x3f800000, float:1.0)
                O0.i r2 = S.C2062f1.e(r0, r1)
                r3 = 3
                r4 = 0
                O0.i r2 = S.C2062f1.v(r2, r4, r3)
                r3 = 2131165414(0x7f0700e6, float:1.7945044E38)
                float r3 = E1.M.f(r11, r3)
                r5 = 2
                r6 = 0
                O0.i r2 = S.O0.h(r2, r3, r6, r5)
                S.e$k r3 = S.C2057e.f18731a
                O0.e$b r5 = O0.c.a.f14348j
                r6 = 0
                S.a1 r3 = S.Y0.a(r3, r5, r11, r6)
                long r5 = r11.m()
                int r5 = java.lang.Long.hashCode(r5)
                z0.J0 r6 = r11.q()
                O0.i r2 = O0.h.c(r2, r11)
                o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
                r7.getClass()
                o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r8 = r11.k()
                if (r8 == 0) goto L122
                r11.G()
                boolean r4 = r11.g()
                if (r4 == 0) goto L83
                r11.H(r7)
                goto L86
            L83:
                r11.r()
            L86:
                o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r3, r4, r11)
                o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r6, r3, r11)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
                o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r11, r3, r4)
                o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r11, r3)
                o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r2, r3, r11)
                r2 = -901221582(0xffffffffca487332, float:-3284172.5)
                r11.P(r2)
                r2 = r21
                com.apple.android.music.library3.H r2 = r2.f44799a
                boolean r3 = r11.O(r2)
                java.lang.Object r4 = r11.A()
                if (r3 != 0) goto Lbb
                z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
                if (r4 != r3) goto Lc4
            Lbb:
                F7.j r4 = new F7.j
                r3 = 5
                r4.<init>(r2, r3)
                r11.t(r4)
            Lc4:
                oi.a r4 = (p308oi.a) r4
                r11.J()
                r3 = 2131165314(0x7f070082, float:1.7944842E38)
                float r3 = E1.M.f(r11, r3)
                O0.i r0 = S.C2062f1.f(r0, r3)
                O0.i r0 = S.C2062f1.e(r0, r1)
                r1 = 2131165396(0x7f0700d4, float:1.7945008E38)
                float r1 = E1.M.f(r11, r1)
                a0.g r1 = p003a0.h.a(r1)
                r3 = 2131099777(0x7f060081, float:1.7811917E38)
                long r13 = p411u1.a.a(r11, r3)
                r5 = 2131100754(0x7f060452, float:1.7813898E38)
                long r15 = p411u1.a.a(r11, r5)
                long r19 = p411u1.a.a(r11, r3)
                long r17 = p411u1.a.a(r11, r5)
                w0.B r12 = new w0.B
                r12.<init>(r13, r15, r17, r19)
                com.apple.android.music.library3.w0 r3 = new com.apple.android.music.library3.w0
                r3.<init>(r2)
                r2 = -1418510884(0xffffffffab733ddc, float:-8.641679E-13)
                r5 = 1
                H0.h r10 = H0.i.c(r2, r5, r3, r11)
                r5 = r12
                r12 = 805306368(0x30000000, float:4.656613E-10)
                r13 = 484(0x1e4, float:6.78E-43)
                r3 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r2 = r4
                r4 = r1
                r1 = r2
                r2 = r0
                p446w0.L.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                r11.u()
            L11f:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            L122:
                Nj.K.g()
                throw r4
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.v0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.v0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Q7.e f44800a;

        public e(Q7.e r1) {
                r0 = this;
                r0.<init>()
                r0.f44800a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.A r8, p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
                r7 = this;
                S.A r8 = (S.A) r8
                z0.n r9 = (p506z0.InterfaceC6988n) r9
                java.lang.Number r10 = (java.lang.Number) r10
                int r10 = r10.intValue()
                java.lang.String r0 = "$this$Card"
                kotlin.jvm.internal.l.g(r8, r0)
                r8 = r10 & 17
                r10 = 16
                if (r8 != r10) goto L21
                boolean r8 = r9.j()
                if (r8 != 0) goto L1c
                goto L21
            L1c:
                r9.I()
                goto Lfe
            L21:
                O0.i$a r8 = O0.i.a.f14365a
                r10 = 0
                r0 = 3
                O0.i r8 = S.C2062f1.v(r8, r10, r0)
                r10 = 1065353216(0x3f800000, float:1.0)
                O0.i r8 = S.C2062f1.e(r8, r10)
                r10 = -1003410150(0xffffffffc4312d1a, float:-708.7047)
                r9.P(r10)
                r10 = 212064437(0xca3d8b5, float:2.5244552E-31)
                r9.P(r10)
                r9.J()
                z0.E1 r10 = p312p1.C5675o0.f67966h
                java.lang.Object r10 = r9.y(r10)
                O1.c r10 = (O1.c) r10
                java.lang.Object r0 = r9.A()
                z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
                if (r0 != r1) goto L56
                U1.F r0 = new U1.F
                r0.<init>(r10)
                r9.t(r0)
            L56:
                U1.F r0 = (U1.F) r0
                java.lang.Object r10 = r9.A()
                if (r10 != r1) goto L66
                U1.n r10 = new U1.n
                r10.<init>()
                r9.t(r10)
            L66:
                U1.n r10 = (U1.n) r10
                java.lang.Object r2 = r9.A()
                if (r2 != r1) goto L77
                java.lang.Boolean r2 = java.lang.Boolean.FALSE
                z0.C0 r2 = C4.f.h(r2)
                r9.t(r2)
            L77:
                z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
                java.lang.Object r3 = r9.A()
                if (r3 != r1) goto L87
                U1.q r3 = new U1.q
                r3.<init>(r10)
                r9.t(r3)
            L87:
                U1.q r3 = (U1.q) r3
                java.lang.Object r4 = r9.A()
                if (r4 != r1) goto L9c
                kotlin.Unit r4 = kotlin.Unit.f62964a
                z0.v0 r5 = p506z0.C7004v0.f86196a
                z0.C0 r6 = new z0.C0
                r6.<init>(r4, r5)
                r9.t(r6)
                r4 = r6
            L9c:
                z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
                boolean r5 = r9.C(r0)
                r6 = 257(0x101, float:3.6E-43)
                boolean r6 = r9.e(r6)
                r5 = r5 | r6
                java.lang.Object r6 = r9.A()
                if (r5 != 0) goto Lb1
                if (r6 != r1) goto Lb9
            Lb1:
                com.apple.android.music.library3.A0 r6 = new com.apple.android.music.library3.A0
                r6.<init>(r4, r0, r3, r2)
                r9.t(r6)
            Lb9:
                m1.a0 r6 = (p252m1.InterfaceC5434a0) r6
                java.lang.Object r5 = r9.A()
                if (r5 != r1) goto Lc9
                com.apple.android.music.library3.B0 r5 = new com.apple.android.music.library3.B0
                r5.<init>(r2, r3)
                r9.t(r5)
            Lc9:
                oi.a r5 = (p308oi.a) r5
                boolean r2 = r9.C(r0)
                java.lang.Object r3 = r9.A()
                if (r2 != 0) goto Ld7
                if (r3 != r1) goto Le0
            Ld7:
                S1.O r3 = new S1.O
                r1 = 1
                r3.<init>(r0, r1)
                r9.t(r3)
            Le0:
                oi.l r3 = (p308oi.l) r3
                r0 = 0
                O0.i r8 = p447w1.v.b(r8, r0, r3)
                com.apple.android.music.library3.C0 r0 = new com.apple.android.music.library3.C0
                Q7.e r7 = r7.f44800a
                r0.<init>(r4, r10, r5, r7)
                r7 = 1200550679(0x478ef317, float:73190.18)
                r10 = 1
                H0.h r7 = H0.i.c(r7, r10, r0, r9)
                r10 = 48
                p252m1.L.a(r8, r7, r6, r9, r10)
                r9.J()
            Lfe:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.v0$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Q7.e f44801a;

        public f(Q7.e r1) {
                r0 = this;
                r0.<init>()
                r0.f44801a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.A r8, p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
                r7 = this;
                S.A r8 = (S.A) r8
                z0.n r9 = (p506z0.InterfaceC6988n) r9
                java.lang.Number r10 = (java.lang.Number) r10
                int r10 = r10.intValue()
                java.lang.String r0 = "$this$Card"
                kotlin.jvm.internal.l.g(r8, r0)
                r8 = r10 & 17
                r10 = 16
                if (r8 != r10) goto L21
                boolean r8 = r9.j()
                if (r8 != 0) goto L1c
                goto L21
            L1c:
                r9.I()
                goto Lfe
            L21:
                O0.i$a r8 = O0.i.a.f14365a
                r10 = 0
                r0 = 3
                O0.i r8 = S.C2062f1.v(r8, r10, r0)
                r10 = 1065353216(0x3f800000, float:1.0)
                O0.i r8 = S.C2062f1.e(r8, r10)
                r10 = -1003410150(0xffffffffc4312d1a, float:-708.7047)
                r9.P(r10)
                r10 = 212064437(0xca3d8b5, float:2.5244552E-31)
                r9.P(r10)
                r9.J()
                z0.E1 r10 = p312p1.C5675o0.f67966h
                java.lang.Object r10 = r9.y(r10)
                O1.c r10 = (O1.c) r10
                java.lang.Object r0 = r9.A()
                z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
                if (r0 != r1) goto L56
                U1.F r0 = new U1.F
                r0.<init>(r10)
                r9.t(r0)
            L56:
                U1.F r0 = (U1.F) r0
                java.lang.Object r10 = r9.A()
                if (r10 != r1) goto L66
                U1.n r10 = new U1.n
                r10.<init>()
                r9.t(r10)
            L66:
                U1.n r10 = (U1.n) r10
                java.lang.Object r2 = r9.A()
                if (r2 != r1) goto L77
                java.lang.Boolean r2 = java.lang.Boolean.FALSE
                z0.C0 r2 = C4.f.h(r2)
                r9.t(r2)
            L77:
                z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
                java.lang.Object r3 = r9.A()
                if (r3 != r1) goto L87
                U1.q r3 = new U1.q
                r3.<init>(r10)
                r9.t(r3)
            L87:
                U1.q r3 = (U1.q) r3
                java.lang.Object r4 = r9.A()
                if (r4 != r1) goto L9c
                kotlin.Unit r4 = kotlin.Unit.f62964a
                z0.v0 r5 = p506z0.C7004v0.f86196a
                z0.C0 r6 = new z0.C0
                r6.<init>(r4, r5)
                r9.t(r6)
                r4 = r6
            L9c:
                z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
                boolean r5 = r9.C(r0)
                r6 = 257(0x101, float:3.6E-43)
                boolean r6 = r9.e(r6)
                r5 = r5 | r6
                java.lang.Object r6 = r9.A()
                if (r5 != 0) goto Lb1
                if (r6 != r1) goto Lb9
            Lb1:
                com.apple.android.music.library3.I0 r6 = new com.apple.android.music.library3.I0
                r6.<init>(r4, r0, r3, r2)
                r9.t(r6)
            Lb9:
                m1.a0 r6 = (p252m1.InterfaceC5434a0) r6
                java.lang.Object r5 = r9.A()
                if (r5 != r1) goto Lc9
                com.apple.android.music.library3.J0 r5 = new com.apple.android.music.library3.J0
                r5.<init>(r2, r3)
                r9.t(r5)
            Lc9:
                oi.a r5 = (p308oi.a) r5
                boolean r2 = r9.C(r0)
                java.lang.Object r3 = r9.A()
                if (r2 != 0) goto Ld7
                if (r3 != r1) goto Le0
            Ld7:
                H.e0 r3 = new H.e0
                r1 = 1
                r3.<init>(r0, r1)
                r9.t(r3)
            Le0:
                oi.l r3 = (p308oi.l) r3
                r0 = 0
                O0.i r8 = p447w1.v.b(r8, r0, r3)
                com.apple.android.music.library3.K0 r0 = new com.apple.android.music.library3.K0
                Q7.e r7 = r7.f44801a
                r0.<init>(r4, r10, r5, r7)
                r7 = 1200550679(0x478ef317, float:73190.18)
                r10 = 1
                H0.h r7 = H0.i.c(r7, r10, r0, r9)
                r10 = 48
                p252m1.L.a(r8, r7, r6, r9, r10)
                r9.J()
            Lfe:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.v0$g */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44802a = null;

        static {
                Q7.e$a[] r0 = Q7.e.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Q7.e$a r1 = Q7.e.a.MLI_INITIATE_IMPORT     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Q7.e$a r1 = Q7.e.a.MLI_PROGRESS_INDICATOR     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Q7.e$a r1 = Q7.e.a.MLI_CONNECTIVITY     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                Q7.e$a r1 = Q7.e.a.MLI_COMPLETION     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.library3.C3716v0.g.f44802a = r0
                return
        }
    }

    public static final void a(O0.i r8, p506z0.InterfaceC6988n r9, int r10) {
            java.lang.String r0 = "modifier"
            kotlin.jvm.internal.l.g(r8, r0)
            r0 = -1869298709(0xffffffff9094c3eb, float:-5.8677566E-29)
            z0.q r5 = r9.i(r0)
            boolean r9 = r5.O(r8)
            r0 = 2
            if (r9 == 0) goto L15
            r9 = 4
            goto L16
        L15:
            r9 = r0
        L16:
            r9 = r9 | r10
            r1 = 3
            r9 = r9 & r1
            if (r9 != r0) goto L26
            boolean r9 = r5.j()
            if (r9 != 0) goto L22
            goto L26
        L22:
            r5.I()
            goto L61
        L26:
            r9 = 2131232855(0x7f080857, float:1.8081831E38)
            r0 = 54
            b1.d r9 = p411u1.f.b(r9, r5, r0)
            r0 = 0
            O0.i r0 = S.C2062f1.w(r8, r0, r1)
            r1 = 2131166703(0x7f0705ef, float:1.7947659E38)
            float r1 = E1.M.f(r5, r1)
            r2 = 2131166706(0x7f0705f2, float:1.7947665E38)
            float r2 = E1.M.f(r5, r2)
            O0.i r3 = S.O0.g(r0, r1, r2)
            r0 = 2132017713(0x7f140231, float:1.9673712E38)
            java.lang.String r2 = O1.q.s(r5, r0)
            r0 = 2131100645(0x7f0603e5, float:1.7813677E38)
            long r0 = p411u1.a.a(r5, r0)
            V0.r r4 = new V0.r
            r6 = 5
            r4.<init>(r0, r6)
            r6 = 0
            r7 = 56
            r1 = r9
            K.A0.b(r1, r2, r3, r4, r5, r6, r7)
        L61:
            z0.S0 r9 = r5.a0()
            if (r9 == 0) goto L6f
            com.apple.android.music.library3.O r0 = new com.apple.android.music.library3.O
            r1 = 0
            r0.<init>(r10, r1, r8)
            r9.f85921d = r0
        L6f:
            return
    }

    public static final void b(Q7.e r7, U5.C2449x r8, com.apple.android.music.collection.mediaapi.fragment.U0 r9, X.C2680g r10, p506z0.InterfaceC6988n r11, int r12) {
            r0 = -328166780(0xffffffffec709284, float:-1.1633364E27)
            z0.q r11 = r11.i(r0)
            boolean r0 = r11.C(r7)
            r1 = 2
            r2 = 4
            if (r0 == 0) goto L11
            r0 = r2
            goto L12
        L11:
            r0 = r1
        L12:
            r0 = r0 | r12
            boolean r3 = r11.C(r8)
            if (r3 == 0) goto L1c
            r3 = 32
            goto L1e
        L1c:
            r3 = 16
        L1e:
            r0 = r0 | r3
            boolean r3 = r11.C(r9)
            if (r3 == 0) goto L28
            r3 = 256(0x100, float:3.59E-43)
            goto L2a
        L28:
            r3 = 128(0x80, float:1.8E-43)
        L2a:
            r0 = r0 | r3
            boolean r3 = r11.C(r10)
            if (r3 == 0) goto L34
            r3 = 2048(0x800, float:2.87E-42)
            goto L36
        L34:
            r3 = 1024(0x400, float:1.435E-42)
        L36:
            r0 = r0 | r3
            r3 = r0 & 1171(0x493, float:1.641E-42)
            r4 = 1170(0x492, float:1.64E-42)
            if (r3 != r4) goto L49
            boolean r3 = r11.j()
            if (r3 != 0) goto L44
            goto L49
        L44:
            r11.I()
            goto Le4
        L49:
            r3 = -1562651836(0xffffffffa2dbd344, float:-5.9583755E-18)
            r11.P(r3)
            java.lang.Object r3 = r11.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            r5 = 0
            if (r3 != r4) goto L69
            java.lang.Class<com.apple.android.music.library3.W> r3 = com.apple.android.music.library3.W.class
            java.lang.reflect.Method r3 = r3.getEnclosingMethod()
            if (r3 == 0) goto L65
            java.lang.String r3 = r3.getName()
            goto L66
        L65:
            r3 = r5
        L66:
            r11.t(r3)
        L69:
            java.lang.String r3 = (java.lang.String) r3
            r3 = 0
            r11.Y(r3)
            if (r7 == 0) goto L74
            Q7.e$a r4 = r7.f15698a
            goto L75
        L74:
            r4 = r5
        L75:
            java.util.Objects.toString(r4)
            if (r7 == 0) goto L7d
            Q7.e$a r4 = r7.f15698a
            goto L7e
        L7d:
            r4 = r5
        L7e:
            if (r4 != 0) goto L82
            r4 = -1
            goto L8a
        L82:
            int[] r6 = com.apple.android.music.library3.C3716v0.g.f44802a
            int r4 = r4.ordinal()
            r4 = r6[r4]
        L8a:
            r6 = 1
            if (r4 == r6) goto Ld6
            if (r4 == r1) goto Lc7
            r1 = 3
            if (r4 == r1) goto Lb8
            if (r4 == r2) goto La5
            r0 = -1196572674(0xffffffffb8adbffe, float:-8.285044E-5)
            r11.P(r0)
            r11.Y(r3)
            if (r7 == 0) goto La1
            Q7.e$a r5 = r7.f15698a
        La1:
            java.util.Objects.toString(r5)
            goto Le4
        La5:
            r2 = -1196804027(0xffffffffb8aa3845, float:-8.116713E-5)
            r11.P(r2)
            r2 = r0 & 126(0x7e, float:1.77E-43)
            int r0 = r0 >> r1
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | r2
            d(r7, r8, r10, r11, r0)
            r11.Y(r3)
            goto Le4
        Lb8:
            r1 = -1196947526(0xffffffffb8a807ba, float:-8.0123034E-5)
            r11.P(r1)
            r0 = r0 & 14
            i(r7, r11, r0)
            r11.Y(r3)
            goto Le4
        Lc7:
            r1 = -1197098992(0xffffffffb8a5b810, float:-7.9020974E-5)
            r11.P(r1)
            r0 = r0 & 14
            j(r7, r11, r0)
            r11.Y(r3)
            goto Le4
        Ld6:
            r1 = -1197343210(0xffffffffb8a1fe16, float:-7.7244054E-5)
            r11.P(r1)
            r0 = r0 & 1022(0x3fe, float:1.432E-42)
            e(r7, r8, r9, r11, r0)
            r11.Y(r3)
        Le4:
            z0.S0 r11 = r11.a0()
            if (r11 == 0) goto Lf7
            com.apple.android.music.library3.J r0 = new com.apple.android.music.library3.J
            r6 = 0
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r11.f85921d = r0
        Lf7:
            return
    }

    public static final void c(com.apple.android.music.library2.C3643a r10, F7.C1124c r11, I.A0 r12, p506z0.InterfaceC6988n r13, int r14) {
            r0 = 932709201(0x37980351, float:1.8121356E-5)
            z0.q r5 = r13.i(r0)
            boolean r13 = r5.O(r10)
            if (r13 == 0) goto Lf
            r13 = 4
            goto L10
        Lf:
            r13 = 2
        L10:
            r13 = r13 | r14
            boolean r0 = r5.C(r11)
            if (r0 == 0) goto L1a
            r0 = 32
            goto L1c
        L1a:
            r0 = 16
        L1c:
            r13 = r13 | r0
            boolean r0 = r5.C(r12)
            if (r0 == 0) goto L26
            r0 = 256(0x100, float:3.59E-43)
            goto L28
        L26:
            r0 = 128(0x80, float:1.8E-43)
        L28:
            r13 = r13 | r0
            r13 = r13 & 147(0x93, float:2.06E-43)
            r0 = 146(0x92, float:2.05E-43)
            if (r13 != r0) goto L3a
            boolean r13 = r5.j()
            if (r13 != 0) goto L36
            goto L3a
        L36:
            r5.I()
            goto L84
        L3a:
            O0.i$a r13 = O0.i.a.f14365a
            r0 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r0 = E1.M.f(r5, r0)
            r1 = 0
            r8 = 1
            O0.i r13 = S.O0.h(r13, r1, r0, r8)
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r1 = r5.y(r0)
            bc.a r1 = (p036bc.a) r1
            long r1 = r1.f35659q
            java.lang.Object r0 = r5.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r3 = r0.f35659q
            r6 = 0
            r7 = 12
            w0.N r3 = p446w0.O.a(r1, r3, r5, r6, r7)
            z0.E1 r0 = Rb.n.f17011f
            java.lang.Object r0 = r5.y(r0)
            bc.f r0 = (p036bc.f) r0
            a0.g r2 = r0.f35683h
            com.apple.android.music.library3.X r0 = new com.apple.android.music.library3.X
            r0.<init>(r11, r12, r10)
            r1 = -1109432801(0xffffffffbddf661f, float:-0.1090815)
            H0.h r6 = H0.i.c(r1, r8, r0, r5)
            r4 = 0
            r7 = r5
            r5 = 0
            r8 = 196608(0x30000, float:2.75506E-40)
            r9 = 24
            r1 = r13
            p446w0.T.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r5 = r7
        L84:
            z0.S0 r13 = r5.a0()
            if (r13 == 0) goto L91
            com.apple.android.music.library3.I r0 = new com.apple.android.music.library3.I
            r0.<init>(r10, r11, r12, r14)
            r13.f85921d = r0
        L91:
            return
    }

    public static final void d(Q7.e r10, U5.C2449x r11, X.C2680g r12, p506z0.InterfaceC6988n r13, int r14) {
            r0 = -1866871655(0xffffffff90b9cc99, float:-7.3284866E-29)
            z0.q r5 = r13.i(r0)
            boolean r13 = r5.C(r10)
            if (r13 == 0) goto Lf
            r13 = 4
            goto L10
        Lf:
            r13 = 2
        L10:
            r13 = r13 | r14
            boolean r0 = r5.C(r11)
            if (r0 == 0) goto L1a
            r0 = 32
            goto L1c
        L1a:
            r0 = 16
        L1c:
            r13 = r13 | r0
            r0 = r14 & 384(0x180, float:5.38E-43)
            if (r0 != 0) goto L2d
            boolean r0 = r5.C(r12)
            if (r0 == 0) goto L2a
            r0 = 256(0x100, float:3.59E-43)
            goto L2c
        L2a:
            r0 = 128(0x80, float:1.8E-43)
        L2c:
            r13 = r13 | r0
        L2d:
            r13 = r13 & 147(0x93, float:2.06E-43)
            r0 = 146(0x92, float:2.05E-43)
            if (r13 != r0) goto L3e
            boolean r13 = r5.j()
            if (r13 != 0) goto L3a
            goto L3e
        L3a:
            r5.I()
            goto L89
        L3e:
            O0.i$a r13 = O0.i.a.f14365a
            r0 = 0
            r1 = 3
            O0.i r13 = S.C2062f1.v(r13, r0, r1)
            z0.E1 r0 = Rb.n.f17011f
            java.lang.Object r0 = r5.y(r0)
            bc.f r0 = (p036bc.f) r0
            a0.g r0 = r0.f35683h
            O0.i r13 = Kf.f.f(r13, r0)
            r0 = 0
            float r0 = (float) r0
            r1 = 62
            w0.P r0 = p446w0.O.b(r0, r1)
            r1 = 2131099675(0x7f06001b, float:1.781171E38)
            r3 = r1
            long r1 = p411u1.a.a(r5, r3)
            long r3 = p411u1.a.a(r5, r3)
            r6 = 0
            r7 = 12
            w0.N r3 = p446w0.O.a(r1, r3, r5, r6, r7)
            com.apple.android.music.library3.i0 r1 = new com.apple.android.music.library3.i0
            r1.<init>(r10, r12, r11)
            r2 = -1565281305(0xffffffffa2b3b3e7, float:-4.8708526E-18)
            r4 = 1
            H0.h r6 = H0.i.c(r2, r4, r1, r5)
            r2 = 0
            r7 = r5
            r5 = 0
            r8 = 196608(0x30000, float:2.75506E-40)
            r9 = 18
            r1 = r13
            r4 = r0
            p446w0.T.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r5 = r7
        L89:
            z0.S0 r13 = r5.a0()
            if (r13 == 0) goto L9b
            com.apple.android.music.library3.S r0 = new com.apple.android.music.library3.S
            r5 = 0
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r14
            r0.<init>(r1, r2, r3, r4, r5)
            r13.f85921d = r0
        L9b:
            return
    }

    public static final void e(Q7.e r10, U5.C2449x r11, com.apple.android.music.collection.mediaapi.fragment.U0 r12, p506z0.InterfaceC6988n r13, int r14) {
            r0 = -1314464278(0xffffffffb1a6ddea, float:-4.8564646E-9)
            z0.q r5 = r13.i(r0)
            boolean r13 = r5.C(r10)
            if (r13 == 0) goto Lf
            r13 = 4
            goto L10
        Lf:
            r13 = 2
        L10:
            r13 = r13 | r14
            boolean r0 = r5.C(r11)
            if (r0 == 0) goto L1a
            r0 = 32
            goto L1c
        L1a:
            r0 = 16
        L1c:
            r13 = r13 | r0
            boolean r0 = r5.C(r12)
            if (r0 == 0) goto L26
            r0 = 256(0x100, float:3.59E-43)
            goto L28
        L26:
            r0 = 128(0x80, float:1.8E-43)
        L28:
            r13 = r13 | r0
            r13 = r13 & 147(0x93, float:2.06E-43)
            r0 = 146(0x92, float:2.05E-43)
            if (r13 != r0) goto L3a
            boolean r13 = r5.j()
            if (r13 != 0) goto L36
            goto L3a
        L36:
            r5.I()
            goto L85
        L3a:
            O0.i$a r13 = O0.i.a.f14365a
            r0 = 0
            r1 = 3
            O0.i r13 = S.C2062f1.v(r13, r0, r1)
            z0.E1 r0 = Rb.n.f17011f
            java.lang.Object r0 = r5.y(r0)
            bc.f r0 = (p036bc.f) r0
            a0.g r0 = r0.f35683h
            O0.i r13 = Kf.f.f(r13, r0)
            r0 = 0
            float r0 = (float) r0
            r1 = 62
            w0.P r0 = p446w0.O.b(r0, r1)
            r1 = 2131099675(0x7f06001b, float:1.781171E38)
            r3 = r1
            long r1 = p411u1.a.a(r5, r3)
            long r3 = p411u1.a.a(r5, r3)
            r6 = 0
            r7 = 12
            w0.N r3 = p446w0.O.a(r1, r3, r5, r6, r7)
            com.apple.android.music.library3.u0 r1 = new com.apple.android.music.library3.u0
            r1.<init>(r11, r10, r12)
            r2 = -1707930660(0xffffffff9a330bdc, float:-3.7025912E-23)
            r4 = 1
            H0.h r6 = H0.i.c(r2, r4, r1, r5)
            r2 = 0
            r7 = r5
            r5 = 0
            r8 = 196608(0x30000, float:2.75506E-40)
            r9 = 18
            r1 = r13
            r4 = r0
            p446w0.T.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r5 = r7
        L85:
            z0.S0 r13 = r5.a0()
            if (r13 == 0) goto L92
            com.apple.android.music.collection.mediaapi.fragment.K0 r0 = new com.apple.android.music.collection.mediaapi.fragment.K0
            r0.<init>(r10, r11, r12, r14)
            r13.f85921d = r0
        L92:
            return
    }

    public static final void f(Ck.InterfaceC1032q r75, com.apple.android.music.library.model.LibrarySections r76, com.apple.android.music.library.model.LibraryState r77, p308oi.a<kotlin.Unit> r78, p506z0.InterfaceC6988n r79, int r80) {
            r2 = r76
            r3 = r77
            r4 = r78
            r5 = r80
            r0 = 48
            r6 = -399576404(0xffffffffe82ef2ac, float:-3.304673E24)
            r7 = r79
            z0.q r11 = r7.i(r6)
            r6 = 6
            r7 = r5 & 6
            if (r7 != 0) goto L25
            r7 = r75
            boolean r9 = r11.O(r7)
            if (r9 == 0) goto L22
            r9 = 4
            goto L23
        L22:
            r9 = 2
        L23:
            r9 = r9 | r5
            goto L28
        L25:
            r7 = r75
            r9 = r5
        L28:
            r10 = r5 & 48
            if (r10 != 0) goto L38
            boolean r10 = r11.O(r2)
            if (r10 == 0) goto L35
            r10 = 32
            goto L37
        L35:
            r10 = 16
        L37:
            r9 = r9 | r10
        L38:
            r10 = r5 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L48
            boolean r10 = r11.O(r3)
            if (r10 == 0) goto L45
            r10 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r10 = 128(0x80, float:1.8E-43)
        L47:
            r9 = r9 | r10
        L48:
            r10 = r5 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L58
            boolean r10 = r11.C(r4)
            if (r10 == 0) goto L55
            r10 = 2048(0x800, float:2.87E-42)
            goto L57
        L55:
            r10 = 1024(0x400, float:1.435E-42)
        L57:
            r9 = r9 | r10
        L58:
            r10 = r9 & 1171(0x493, float:1.641E-42)
            r8 = 1170(0x492, float:1.64E-42)
            if (r10 != r8) goto L6c
            boolean r8 = r11.j()
            if (r8 != 0) goto L65
            goto L6c
        L65:
            r11.I()
            r5 = r2
            r6 = r3
            goto L5e8
        L6c:
            r8 = 931667427(0x37881de3, float:1.622638E-5)
            r11.P(r8)
            java.lang.Object r8 = r11.A()
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != r10) goto L89
            boolean r8 = r2.isEnabled()
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            z0.C0 r8 = C4.f.h(r8)
            r11.t(r8)
        L89:
            z0.t0 r8 = (p506z0.InterfaceC7000t0) r8
            r6 = 0
            r11.Y(r6)
            r15 = -351148074(0xffffffffeb11e7d6, float:-1.7638906E26)
            r11.P(r15)
            z0.J r15 = p110f.g.f57458a
            java.lang.Object r15 = r11.y(r15)
            android.app.Activity r15 = (android.app.Activity) r15
            boolean r1 = r15 instanceof p089e.i
            r18 = r15
            if (r1 == 0) goto L5fe
            r1 = r18
            androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
            boolean r15 = r1 instanceof androidx.lifecycle.InterfaceC2919q
            if (r15 == 0) goto Lb3
            r15 = r1
            androidx.lifecycle.q r15 = (androidx.lifecycle.InterfaceC2919q) r15
            s3.a r15 = r15.getDefaultViewModelCreationExtras()
            goto Lb5
        Lb3:
            s3.a$a r15 = p374s3.a.C0822a.f75177b
        Lb5:
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.library2.LibraryViewModel> r14 = com.apple.android.music.library2.LibraryViewModel.class
            vi.d r0 = r0.b(r14)
            androidx.lifecycle.b0 r0 = p393t3.b.a(r0, r1, r15, r11)
            r11.Y(r6)
            com.apple.android.music.library2.LibraryViewModel r0 = (com.apple.android.music.library2.LibraryViewModel) r0
            O0.i$a r1 = O0.i.a.f14365a
            S.e$l r15 = S.C2057e.f18733c
            O0.e$a r14 = O0.c.a.f14350m
            S.z r12 = S.C2099x.a(r15, r14, r11, r6)
            long r6 = r11.f86140T
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r11.T()
            O0.i r13 = O0.h.c(r1, r11)
            o1.g$a r18 = p291o1.InterfaceC5563g.f66765I
            r18.getClass()
            r18 = r14
            o1.E$a r14 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            r33 = r0
            boolean r0 = r11.f86139S
            if (r0 == 0) goto Lf4
            r11.H(r14)
            goto Lf7
        Lf4:
            r11.r()
        Lf7:
            o1.g$a$c r0 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r12, r0, r11)
            o1.g$a$e r12 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r12, r11)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r7 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r6, r7)
            o1.g$a$a r6 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r6)
            r23 = r1
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r13, r1, r11)
            r13 = -1645186349(0xffffffff9df072d3, float:-6.3646197E-21)
            r11.P(r13)
            r13 = r9 & 896(0x380, float:1.256E-42)
            r5 = 256(0x100, float:3.59E-43)
            if (r13 != r5) goto L124
            r5 = 1
            goto L125
        L124:
            r5 = 0
        L125:
            r13 = r9 & 112(0x70, float:1.57E-43)
            r22 = r5
            r5 = 32
            if (r13 != r5) goto L12f
            r5 = 1
            goto L130
        L12f:
            r5 = 0
        L130:
            r5 = r22 | r5
            r9 = r9 & 7168(0x1c00, float:1.0045E-41)
            r22 = r5
            r5 = 2048(0x800, float:2.87E-42)
            if (r9 != r5) goto L13c
            r5 = 1
            goto L13d
        L13c:
            r5 = 0
        L13d:
            r5 = r22 | r5
            java.lang.Object r9 = r11.A()
            if (r5 != 0) goto L147
            if (r9 != r10) goto L14f
        L147:
            com.apple.android.music.library3.P r9 = new com.apple.android.music.library3.P
            r9.<init>(r3, r2, r4, r8)
            r11.t(r9)
        L14f:
            r26 = r9
            oi.a r26 = (p308oi.a) r26
            r5 = 0
            r11.Y(r5)
            r24 = 0
            r25 = 0
            r22 = r23
            r23 = 0
            r27 = 15
            O0.i r5 = K.U.c(r22, r23, r24, r25, r26, r27)
            r9 = r22
            O0.e$b r4 = O0.c.a.f14349k
            r21 = r15
            S.e$k r15 = S.C2057e.f18731a
            r22 = r8
            r2 = 48
            S.a1 r8 = S.Y0.a(r15, r4, r11, r2)
            r23 = r9
            r2 = r10
            long r9 = r11.f86140T
            int r9 = java.lang.Long.hashCode(r9)
            z0.J0 r10 = r11.T()
            O0.i r5 = O0.h.c(r5, r11)
            r11.G()
            r24 = r2
            boolean r2 = r11.f86139S
            if (r2 == 0) goto L193
            r11.H(r14)
            goto L196
        L193:
            r11.r()
        L196:
            p506z0.H1.c(r8, r0, r11)
            p506z0.H1.c(r10, r12, r11)
            J3.C1366x.f(r9, r11, r7, r11, r6)
            p506z0.H1.c(r5, r1, r11)
            r2 = -228435068(0xfffffffff2625b84, float:-4.483472E30)
            r11.P(r2)
            com.apple.android.music.library.model.LibraryState r2 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r3 != r2) goto L2e7
            java.lang.Object r5 = r22.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            int r8 = r76.getTitleResourceId()
            java.lang.String r8 = O1.q.s(r11, r8)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "library_edit_categories-"
            r9.<init>(r10)
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            r9 = r23
            O0.i r8 = com.apple.android.music.utils.ExtensionsKt.b(r9, r8, r11)
            float r10 = p446w0.W.f78706a
            z0.E1 r10 = Rb.n.f17009d
            java.lang.Object r23 = r11.y(r10)
            r25 = r5
            r5 = r23
            bc.a r5 = (p036bc.a) r5
            r23 = r7
            r26 = r8
            long r7 = r5.f35667z
            java.lang.Object r5 = r11.y(r10)
            bc.a r5 = (p036bc.a) r5
            r29 = r7
            long r7 = r5.f35667z
            java.lang.Object r5 = r11.y(r10)
            bc.a r5 = (p036bc.a) r5
            r34 = r7
            long r7 = r5.f35658p
            long r36 = V0.C2558y.f23311i
            z0.E1 r5 = p446w0.C6478q0.f79637a
            java.lang.Object r5 = r11.y(r5)
            w0.o0 r5 = (p446w0.C6464o0) r5
            w0.V r5 = p446w0.W.a(r5)
            long r38 = V0.C2558y.f23310h
            r40 = 16
            int r10 = (r7 > r40 ? 1 : (r7 == r40 ? 0 : -1))
            if (r10 == 0) goto L213
        L210:
            r43 = r7
            goto L216
        L213:
            long r7 = r5.f78663a
            goto L210
        L216:
            int r7 = (r38 > r40 ? 1 : (r38 == r40 ? 0 : -1))
            if (r7 == 0) goto L21e
            r10 = r7
            r45 = r38
            goto L223
        L21e:
            r10 = r7
            long r7 = r5.f78664b
            r45 = r7
        L223:
            int r7 = (r29 > r40 ? 1 : (r29 == r40 ? 0 : -1))
            if (r7 == 0) goto L22c
            r27 = r7
            r47 = r29
            goto L232
        L22c:
            r27 = r7
            long r7 = r5.f78665c
            r47 = r7
        L232:
            if (r10 == 0) goto L237
            r49 = r38
            goto L23b
        L237:
            long r7 = r5.f78666d
            r49 = r7
        L23b:
            int r7 = (r36 > r40 ? 1 : (r36 == r40 ? 0 : -1))
            if (r7 == 0) goto L244
            r31 = r7
            r51 = r36
            goto L24a
        L244:
            r31 = r7
            long r7 = r5.f78667e
            r51 = r7
        L24a:
            if (r10 == 0) goto L24f
            r53 = r38
            goto L253
        L24f:
            long r7 = r5.f78668f
            r53 = r7
        L253:
            if (r31 == 0) goto L258
            r55 = r36
            goto L25c
        L258:
            long r7 = r5.f78669g
            r55 = r7
        L25c:
            if (r27 == 0) goto L261
            r57 = r29
            goto L265
        L261:
            long r7 = r5.f78670h
            r57 = r7
        L265:
            int r7 = (r34 > r40 ? 1 : (r34 == r40 ? 0 : -1))
            if (r7 == 0) goto L26c
            r59 = r34
            goto L270
        L26c:
            long r7 = r5.f78671i
            r59 = r7
        L270:
            if (r31 == 0) goto L275
            r61 = r36
            goto L279
        L275:
            long r7 = r5.f78672j
            r61 = r7
        L279:
            if (r31 == 0) goto L27e
            r63 = r36
            goto L282
        L27e:
            long r7 = r5.f78673k
            r63 = r7
        L282:
            if (r31 == 0) goto L287
            r65 = r36
            goto L28b
        L287:
            long r7 = r5.l
            r65 = r7
        L28b:
            w0.V r42 = new w0.V
            r42.<init>(r43, r45, r47, r49, r51, r53, r55, r57, r59, r61, r63, r65)
            r5 = -228425184(0xfffffffff2628220, float:-4.486459E30)
            r11.P(r5)
            r5 = 32
            if (r13 != r5) goto L29c
            r5 = 1
            goto L29d
        L29c:
            r5 = 0
        L29d:
            java.lang.Object r7 = r11.A()
            if (r5 != 0) goto L2ab
            r5 = r24
            if (r7 != r5) goto L2a8
            goto L2ad
        L2a8:
            r8 = r76
            goto L2ba
        L2ab:
            r5 = r24
        L2ad:
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.d r7 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.d
            r8 = r76
            r10 = r22
            r13 = 1
            r7.<init>(r8, r13, r10)
            r11.t(r7)
        L2ba:
            oi.l r7 = (p308oi.l) r7
            r10 = 0
            r11.Y(r10)
            r13 = r14
            r14 = 40
            r32 = r10
            r10 = 0
            r22 = r13
            r13 = 0
            r79 = r2
            r67 = r5
            r5 = r8
            r68 = r9
            r71 = r12
            r69 = r18
            r70 = r22
            r72 = r23
            r9 = r26
            r2 = r32
            r8 = r7
            r12 = r11
            r7 = r25
            r11 = r42
            p446w0.C6380c0.a(r7, r8, r9, r10, r11, r12, r13, r14)
            r11 = r12
            goto L2f8
        L2e7:
            r5 = r76
            r79 = r2
            r72 = r7
            r71 = r12
            r70 = r14
            r69 = r18
            r68 = r23
            r67 = r24
            r2 = 0
        L2f8:
            r11.Y(r2)
            r7 = -228401232(0xfffffffff262dfb0, float:-4.4936982E30)
            r11.P(r7)
            com.apple.android.music.library.model.LibrarySections r7 = com.apple.android.music.library.model.LibrarySections.CURRENTLY_DOWNLOADING
            if (r5 != r7) goto L34c
            com.apple.android.music.library.model.LibraryState r8 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r3 != r8) goto L34c
            int r8 = r33.getRemainingDownloadsCount()
            if (r8 <= 0) goto L34c
            java.lang.String r8 = "pulseTransition"
            I.O r8 = I.V.c(r8, r11, r2)
            I.w r9 = I.D.f6596c
            r10 = 1000(0x3e8, float:1.401E-42)
            r12 = 2
            I.R0 r9 = I.C1251m.f(r10, r2, r9, r12)
            I.h0 r2 = I.EnumC1242h0.Reverse
            r10 = 4
            I.M r10 = I.C1251m.a(r9, r2, r10)
            r9 = 1065353216(0x3f800000, float:1.0)
            r12 = r11
            java.lang.String r11 = "pulseAlphaAnimation"
            r2 = r7
            r7 = r8
            r8 = 1050253722(0x3e99999a, float:0.3)
            r13 = 29112(0x71b8, float:4.0795E-41)
            r14 = 0
            I.O$a r7 = I.V.a(r7, r8, r9, r10, r11, r12, r13, r14)
            r11 = r12
            z0.C0 r7 = r7.f6645d
            java.lang.Object r7 = r7.getValue()
            java.lang.Number r7 = (java.lang.Number) r7
            float r7 = r7.floatValue()
            r14 = r68
            O0.i r7 = R6.b.d(r14, r7)
            r9 = r7
        L34a:
            r10 = 0
            goto L351
        L34c:
            r2 = r7
            r14 = r68
            r9 = r14
            goto L34a
        L351:
            r11.Y(r10)
            int r7 = r5.getIconResource()
            r8 = 6
            b1.d r7 = p411u1.f.b(r7, r11, r8)
            z0.E1 r8 = Rb.n.f17009d
            java.lang.Object r10 = r11.y(r8)
            bc.a r10 = (p036bc.a) r10
            long r12 = r10.f35667z
            V0.r r10 = new V0.r
            r16 = r8
            r8 = 5
            r10.<init>(r12, r8)
            r13 = 48
            r12 = r8
            r8 = 0
            r17 = r12
            r12 = 3120(0xc30, float:4.372E-42)
            r34 = r2
            r2 = r16
            r3 = r17
            K.A0.b(r7, r8, r9, r10, r11, r12, r13)
            r7 = 2131165681(0x7f0701f1, float:1.7945586E38)
            float r7 = E1.M.f(r11, r7)
            O0.i r7 = S.C2062f1.s(r14, r7)
            E1.M.c(r7, r11)
            r7 = 1065353216(0x3f800000, float:1.0)
            double r8 = (double) r7
            r12 = 0
            int r8 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            java.lang.String r9 = "invalid weight; must be greater than zero"
            if (r8 <= 0) goto L39a
            goto L39d
        L39a:
            T.a.a(r9)
        L39d:
            S.x0 r8 = new S.x0
            r10 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r16 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r16 <= 0) goto L3ac
            r16 = r10
        L3a8:
            r17 = r12
            r12 = 1
            goto L3b0
        L3ac:
            r16 = r10
            r10 = r7
            goto L3a8
        L3b0:
            r8.<init>(r10, r12)
            r12 = r21
            r13 = r69
            r10 = 0
            S.z r12 = S.C2099x.a(r12, r13, r11, r10)
            r10 = r4
            long r3 = r11.f86140T
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r11.T()
            O0.i r8 = O0.h.c(r8, r11)
            r11.G()
            boolean r13 = r11.f86139S
            if (r13 == 0) goto L3d8
            r13 = r70
            r11.H(r13)
            goto L3dd
        L3d8:
            r13 = r70
            r11.r()
        L3dd:
            p506z0.H1.c(r12, r0, r11)
            r12 = r71
            p506z0.H1.c(r4, r12, r11)
            r4 = r72
            J3.C1366x.f(r3, r11, r4, r11, r6)
            p506z0.H1.c(r8, r1, r11)
            O0.i r3 = S.C2062f1.e(r14, r7)
            S.r0 r8 = S.EnumC2088r0.Min
            O0.i r3 = S.C2087q0.a(r3, r8)
            r8 = 48
            S.a1 r8 = S.Y0.a(r15, r10, r11, r8)
            r15 = r8
            long r7 = r11.f86140T
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r11.T()
            O0.i r3 = O0.h.c(r3, r11)
            r11.G()
            boolean r10 = r11.f86139S
            if (r10 == 0) goto L417
            r11.H(r13)
            goto L41a
        L417:
            r11.r()
        L41a:
            p506z0.H1.c(r15, r0, r11)
            p506z0.H1.c(r8, r12, r11)
            J3.C1366x.f(r7, r11, r4, r11, r6)
            p506z0.H1.c(r3, r1, r11)
            int r0 = r5.getTitleResourceId()
            java.lang.String r7 = O1.q.s(r11, r0)
            java.lang.Object r0 = r11.y(r2)
            bc.a r0 = (p036bc.a) r0
            long r0 = r0.f35667z
            z0.E1 r3 = Rb.n.f17010e
            java.lang.Object r4 = r11.y(r3)
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.l
            z1.X r27 = r4.d(r11)
            int r4 = r5.getTitleResourceId()
            java.lang.String r4 = O1.q.s(r11, r4)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r8 = "library_categories-"
            r6.<init>(r8)
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            O0.i r4 = com.apple.android.music.utils.ExtensionsKt.b(r14, r4, r11)
            r6 = 2131165666(0x7f0701e2, float:1.7945556E38)
            float r6 = E1.M.f(r11, r6)
            r8 = 0
            r12 = 1
            O0.i r4 = S.O0.h(r4, r8, r6, r12)
            r10 = 1065353216(0x3f800000, float:1.0)
            double r12 = (double) r10
            int r6 = (r12 > r17 ? 1 : (r12 == r17 ? 0 : -1))
            if (r6 <= 0) goto L473
            goto L476
        L473:
            T.a.a(r9)
        L476:
            S.x0 r6 = new S.x0
            int r8 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r8 <= 0) goto L480
            r8 = r16
        L47e:
            r12 = 1
            goto L482
        L480:
            r8 = r10
            goto L47e
        L482:
            r6.<init>(r8, r12)
            O0.i r8 = r4.d1(r6)
            K1.h r4 = new K1.h
            r12 = 5
            r4.<init>(r12)
            r26 = 0
            r29 = 0
            r28 = r11
            r11 = 0
            r13 = 0
            r22 = r14
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = 0
            r20 = 0
            r23 = r22
            r22 = 0
            r9 = r23
            r23 = 0
            r24 = 0
            r25 = 0
            r30 = 0
            r31 = 130040(0x1fbf8, float:1.82225E-40)
            r19 = r4
            r4 = r10
            r73 = r0
            r1 = r9
            r9 = r73
            r0 = 0
            p446w0.S5.b(r7, r8, r9, r11, r13, r14, r15, r16, r18, r19, r20, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            r11 = r28
            r6 = -618980260(0xffffffffdb1b1c5c, float:-4.3659803E16)
            r11.P(r6)
            com.apple.android.music.library.model.LibrarySections r6 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            if (r5 != r6) goto L509
            r6 = r77
            r7 = r79
            if (r6 == r7) goto L507
            boolean r8 = r33.isServiceDownloading()
            if (r8 == 0) goto L507
            r8 = 1056964608(0x3f000000, float:0.5)
            O0.i r8 = S.C2062f1.c(r1, r8)
            r10 = 0
            O0.i r4 = S.J0.a(r8, r4, r10)
            java.lang.Object r8 = r11.y(r2)
            bc.a r8 = (p036bc.a) r8
            long r8 = r8.f35614A
            java.lang.Object r10 = r11.y(r2)
            bc.a r10 = (p036bc.a) r10
            long r12 = r10.f35618E
            r28 = r11
            r11 = r12
            r13 = 0
            r14 = 0
            r10 = 0
            r16 = 6
            r17 = 52
            r15 = r7
            r7 = r4
            r4 = r15
            r15 = r28
            p446w0.C6522w3.a(r7, r8, r10, r11, r13, r14, r15, r16, r17)
            r11 = r15
        L505:
            r10 = 0
            goto L50e
        L507:
            r4 = r7
            goto L505
        L509:
            r6 = r77
            r4 = r79
            goto L505
        L50e:
            r11.Y(r10)
            r7 = -618952613(0xffffffffdb1b885b, float:-4.3778546E16)
            r11.P(r7)
            r7 = r34
            if (r5 != r7) goto L567
            com.apple.android.music.library.model.LibraryState r7 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r6 != r7) goto L567
            int r7 = r33.getRemainingDownloadsCount()
            if (r7 <= 0) goto L567
            int r7 = r33.getRemainingDownloadsCount()
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.Object r2 = r11.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r9 = r2.f35614A
            java.lang.Object r2 = r11.y(r3)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.l
            z1.X r27 = r2.d(r11)
            r26 = 0
            r29 = 0
            r8 = 0
            r28 = r11
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r30 = 0
            r31 = 131066(0x1fffa, float:1.83663E-40)
            p446w0.S5.b(r7, r8, r9, r11, r13, r14, r15, r16, r18, r19, r20, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            r11 = r28
        L567:
            r10 = 0
            r11.Y(r10)
            r2 = -618932576(0xffffffffdb1bd6a0, float:-4.3864604E16)
            r11.P(r2)
            if (r6 != r4) goto L5d4
            r2 = 2131232246(0x7f0805f6, float:1.8080596E38)
            r3 = 54
            b1.d r7 = p411u1.f.b(r2, r11, r3)
            int r2 = r5.getTitleResourceId()
            java.lang.String r2 = O1.q.s(r11, r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r3 = 2132017722(0x7f14023a, float:1.967373E38)
            java.lang.String r8 = O1.q.r(r3, r2, r11)
            r19 = 0
            r20 = 0
            r18 = 0
            r21 = 31
            r16 = r75
            r17 = r1
            O0.i r1 = Ck.InterfaceC1032q.a.a(r16, r17, r18, r19, r20, r21)
            r2 = -618912051(0xffffffffdb1c26cd, float:-4.395276E16)
            r11.P(r2)
            java.lang.Object r2 = r11.A()
            r3 = r67
            if (r2 != r3) goto L5b6
            Sb.O4 r2 = new Sb.O4
            r12 = 1
            r2.<init>(r12)
            r11.t(r2)
        L5b6:
            oi.l r2 = (p308oi.l) r2
            r10 = 0
            r11.Y(r10)
            O0.i r9 = p447w1.v.a(r1, r2)
            r1 = 2131100731(0x7f06043b, float:1.7813852E38)
            long r1 = p411u1.a.a(r11, r1)
            V0.r r10 = new V0.r
            r12 = 5
            r10.<init>(r1, r12)
            r12 = 3072(0xc00, float:4.305E-42)
            r13 = 48
            K.A0.b(r7, r8, r9, r10, r11, r12, r13)
        L5d4:
            r10 = 0
            r11.Y(r10)
            r12 = 1
            r11.Y(r12)
            h(r0, r11, r10)
            r11.Y(r12)
            r11.Y(r12)
            r11.Y(r12)
        L5e8:
            z0.S0 r7 = r11.a0()
            if (r7 == 0) goto L5fd
            com.apple.android.music.library3.Q r0 = new com.apple.android.music.library3.Q
            r1 = r75
            r4 = r78
            r2 = r5
            r3 = r6
            r5 = r80
            r0.<init>(r1, r2, r3, r4, r5)
            r7.f85921d = r0
        L5fd:
            return
        L5fe:
            r0 = 0
            android.content.ActivityNotFoundException r1 = new android.content.ActivityNotFoundException
            if (r18 == 0) goto L608
            java.lang.String r15 = C3.C0984b.f(r18)
            goto L609
        L608:
            r15 = r0
        L609:
            java.lang.String r0 = "Activity ("
            java.lang.String r2 = ") is not a ViewModelStoreOwner"
            java.lang.String r0 = F9.j.c(r0, r15, r2)
            r1.<init>(r0)
            throw r1
    }

    public static final void g(com.apple.android.music.library3.H r13, p506z0.InterfaceC6988n r14, int r15) {
            r0 = 1270579288(0x4bbb8058, float:2.4576176E7)
            z0.q r10 = r14.i(r0)
            boolean r14 = r10.O(r13)
            r0 = 4
            r1 = 2
            if (r14 == 0) goto L11
            r14 = r0
            goto L12
        L11:
            r14 = r1
        L12:
            r14 = r14 | r15
            r2 = r14 & 3
            if (r2 != r1) goto L23
            boolean r2 = r10.j()
            if (r2 != 0) goto L1e
            goto L23
        L1e:
            r10.I()
            goto L9c
        L23:
            r2 = 661755836(0x277197bc, float:3.3527724E-15)
            r10.P(r2)
            java.lang.Object r2 = r10.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r3) goto L42
            java.lang.Class<com.apple.android.music.library3.v0$d> r2 = com.apple.android.music.library3.C3716v0.d.class
            java.lang.reflect.Method r2 = r2.getEnclosingMethod()
            if (r2 == 0) goto L3e
            java.lang.String r2 = r2.getName()
            goto L3f
        L3e:
            r2 = 0
        L3f:
            r10.t(r2)
        L42:
            java.lang.String r2 = (java.lang.String) r2
            r2 = 0
            r10.Y(r2)
            O0.i$a r4 = O0.i.a.f14365a
            r5 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.d(r4, r5)
            r5 = 2131099697(0x7f060031, float:1.7811755E38)
            long r5 = p411u1.a.a(r10, r5)
            V0.a0$a r7 = V0.a0.f23213a
            O0.i r4 = K.C1565w.b(r4, r5, r7)
            r5 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r5 = E1.M.f(r10, r5)
            r6 = 0
            O0.i r1 = S.O0.h(r4, r5, r6, r1)
            S.e$c r4 = S.C2057e.f18735e
            r5 = 661775143(0x2771e327, float:3.3568608E-15)
            r10.P(r5)
            r14 = r14 & 14
            if (r14 != r0) goto L77
            r14 = 1
            goto L78
        L77:
            r14 = r2
        L78:
            java.lang.Object r0 = r10.A()
            if (r14 != 0) goto L80
            if (r0 != r3) goto L89
        L80:
            Ba.X r0 = new Ba.X
            r14 = 5
            r0.<init>(r13, r14)
            r10.t(r0)
        L89:
            r9 = r0
            oi.l r9 = (p308oi.l) r9
            r10.Y(r2)
            r7 = 0
            r8 = 0
            r2 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r11 = 24576(0x6000, float:3.4438E-41)
            r12 = 494(0x1ee, float:6.92E-43)
            U.C2403c.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
        L9c:
            z0.S0 r14 = r10.a0()
            if (r14 == 0) goto La9
            Gj.x r0 = new Gj.x
            r0.<init>(r13, r15)
            r14.f85921d = r0
        La9:
            return
    }

    public static final void h(O0.i.a r8, p506z0.InterfaceC6988n r9, int r10) {
            r0 = 1657012735(0x62c401ff, float:1.8078528E21)
            z0.q r5 = r9.i(r0)
            r9 = r10 | 6
            r9 = r9 & 3
            r0 = 2
            if (r9 != r0) goto L19
            boolean r9 = r5.j()
            if (r9 != 0) goto L15
            goto L19
        L15:
            r5.I()
            goto L31
        L19:
            O0.i$a r8 = O0.i.a.f14365a
            r9 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.e(r8, r9)
            r2 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            float r2 = (float) r2
            r9 = 2131100748(0x7f06044c, float:1.7813886E38)
            long r3 = p411u1.a.a(r5, r9)
            r6 = 48
            r7 = 0
            p446w0.C1.a(r1, r2, r3, r5, r6, r7)
        L31:
            z0.S0 r9 = r5.a0()
            if (r9 == 0) goto L3f
            Sb.O2 r0 = new Sb.O2
            r1 = 1
            r0.<init>(r10, r1, r8)
            r9.f85921d = r0
        L3f:
            return
    }

    public static final void i(Q7.e r10, p506z0.InterfaceC6988n r11, int r12) {
            r0 = -264947203(0xfffffffff03539fd, float:-2.2434756E29)
            z0.q r5 = r11.i(r0)
            boolean r11 = r5.C(r10)
            r0 = 2
            if (r11 == 0) goto L10
            r11 = 4
            goto L11
        L10:
            r11 = r0
        L11:
            r11 = r11 | r12
            r11 = r11 & 3
            if (r11 != r0) goto L21
            boolean r11 = r5.j()
            if (r11 != 0) goto L1d
            goto L21
        L1d:
            r5.I()
            goto L66
        L21:
            O0.i$a r11 = O0.i.a.f14365a
            z0.E1 r0 = Rb.n.f17011f
            java.lang.Object r0 = r5.y(r0)
            bc.f r0 = (p036bc.f) r0
            a0.g r0 = r0.f35683h
            O0.i r11 = Kf.f.f(r11, r0)
            r0 = 0
            float r0 = (float) r0
            r1 = 62
            w0.P r0 = p446w0.O.b(r0, r1)
            r1 = 2131099675(0x7f06001b, float:1.781171E38)
            r3 = r1
            long r1 = p411u1.a.a(r5, r3)
            long r3 = p411u1.a.a(r5, r3)
            r6 = 0
            r7 = 12
            w0.N r3 = p446w0.O.a(r1, r3, r5, r6, r7)
            com.apple.android.music.library3.v0$e r1 = new com.apple.android.music.library3.v0$e
            r1.<init>(r10)
            r2 = 1084093039(0x409df26f, float:4.935844)
            r4 = 1
            H0.h r6 = H0.i.c(r2, r4, r1, r5)
            r2 = 0
            r7 = r5
            r5 = 0
            r8 = 196608(0x30000, float:2.75506E-40)
            r9 = 18
            r1 = r11
            r4 = r0
            p446w0.T.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r5 = r7
        L66:
            z0.S0 r11 = r5.a0()
            if (r11 == 0) goto L74
            cb.C0 r0 = new cb.C0
            r1 = 1
            r0.<init>(r12, r1, r10)
            r11.f85921d = r0
        L74:
            return
    }

    public static final void j(Q7.e r10, p506z0.InterfaceC6988n r11, int r12) {
            r0 = -2004544708(0xffffffff8885133c, float:-8.009168E-34)
            z0.q r5 = r11.i(r0)
            boolean r11 = r5.C(r10)
            r0 = 2
            if (r11 == 0) goto L10
            r11 = 4
            goto L11
        L10:
            r11 = r0
        L11:
            r11 = r11 | r12
            r1 = 3
            r11 = r11 & r1
            if (r11 != r0) goto L21
            boolean r11 = r5.j()
            if (r11 != 0) goto L1d
            goto L21
        L1d:
            r5.I()
            goto L6b
        L21:
            O0.i$a r11 = O0.i.a.f14365a
            r0 = 0
            O0.i r11 = S.C2062f1.v(r11, r0, r1)
            z0.E1 r0 = Rb.n.f17011f
            java.lang.Object r0 = r5.y(r0)
            bc.f r0 = (p036bc.f) r0
            a0.g r0 = r0.f35683h
            O0.i r11 = Kf.f.f(r11, r0)
            r0 = 0
            float r0 = (float) r0
            r1 = 62
            w0.P r0 = p446w0.O.b(r0, r1)
            r1 = 2131099675(0x7f06001b, float:1.781171E38)
            r3 = r1
            long r1 = p411u1.a.a(r5, r3)
            long r3 = p411u1.a.a(r5, r3)
            r6 = 0
            r7 = 12
            w0.N r3 = p446w0.O.a(r1, r3, r5, r6, r7)
            com.apple.android.music.library3.v0$f r1 = new com.apple.android.music.library3.v0$f
            r1.<init>(r10)
            r2 = 624911662(0x253f652e, float:1.660089E-16)
            r4 = 1
            H0.h r6 = H0.i.c(r2, r4, r1, r5)
            r2 = 0
            r7 = r5
            r5 = 0
            r8 = 196608(0x30000, float:2.75506E-40)
            r9 = 18
            r1 = r11
            r4 = r0
            p446w0.T.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r5 = r7
        L6b:
            z0.S0 r11 = r5.a0()
            if (r11 == 0) goto L79
            com.apple.android.music.library3.N r0 = new com.apple.android.music.library3.N
            r1 = 0
            r0.<init>(r12, r1, r10)
            r11.f85921d = r0
        L79:
            return
    }

    public static final void k(com.apple.android.music.mediaapi.models.MediaEntity r40, int r41, com.apple.android.music.library2.LibraryViewModel r42, com.apple.android.music.library3.C3690i r43, Sb.C2250o r44, p506z0.InterfaceC6988n r45, int r46) {
            r1 = r40
            r7 = r41
            r3 = r42
            r8 = r43
            r9 = r44
            r10 = r46
            r11 = 1
            r0 = 1203588573(0x47bd4ddd, float:96923.73)
            r2 = r45
            z0.q r12 = r2.i(r0)
            r0 = r10 & 6
            r21 = 2
            if (r0 != 0) goto L28
            boolean r0 = r12.C(r1)
            if (r0 == 0) goto L24
            r0 = 4
            goto L26
        L24:
            r0 = r21
        L26:
            r0 = r0 | r10
            goto L29
        L28:
            r0 = r10
        L29:
            r2 = r10 & 48
            if (r2 != 0) goto L39
            boolean r2 = r12.e(r7)
            if (r2 == 0) goto L36
            r2 = 32
            goto L38
        L36:
            r2 = 16
        L38:
            r0 = r0 | r2
        L39:
            r2 = r10 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L49
            boolean r2 = r12.C(r3)
            if (r2 == 0) goto L46
            r2 = 256(0x100, float:3.59E-43)
            goto L48
        L46:
            r2 = 128(0x80, float:1.8E-43)
        L48:
            r0 = r0 | r2
        L49:
            r2 = r10 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L59
            boolean r2 = r12.C(r8)
            if (r2 == 0) goto L56
            r2 = 2048(0x800, float:2.87E-42)
            goto L58
        L56:
            r2 = 1024(0x400, float:1.435E-42)
        L58:
            r0 = r0 | r2
        L59:
            r2 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r2 != 0) goto L69
            boolean r2 = r12.C(r9)
            if (r2 == 0) goto L66
            r2 = 16384(0x4000, float:2.2959E-41)
            goto L68
        L66:
            r2 = 8192(0x2000, float:1.148E-41)
        L68:
            r0 = r0 | r2
        L69:
            r2 = r0 & 9363(0x2493, float:1.312E-41)
            r4 = 9362(0x2492, float:1.3119E-41)
            if (r2 != r4) goto L7c
            boolean r2 = r12.j()
            if (r2 != 0) goto L76
            goto L7c
        L76:
            r12.I()
            r6 = r12
            goto L3e6
        L7c:
            r2 = 678216189(0x286cc1fd, float:1.3142696E-14)
            r12.P(r2)
            java.lang.Object r2 = r12.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r4) goto L9b
            java.lang.Class<com.apple.android.music.library3.N0> r2 = com.apple.android.music.library3.N0.class
            java.lang.reflect.Method r2 = r2.getEnclosingMethod()
            if (r2 == 0) goto L97
            java.lang.String r2 = r2.getName()
            goto L98
        L97:
            r2 = 0
        L98:
            r12.t(r2)
        L9b:
            java.lang.String r2 = (java.lang.String) r2
            r6 = 0
            r12.Y(r6)
            java.lang.String r14 = r1.getFetchableArtworkToken()
            com.apple.android.music.common.N r16 = com.apple.android.music.common.N.INSTANCE
            r16.getClass()
            r16 = r2
            java.lang.String r2 = com.apple.android.music.common.N.s(r1)
            z0.E1 r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r5 = r12.y(r5)
            android.content.Context r5 = (android.content.Context) r5
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r18 = r1.getLibraryAttributes()
            if (r18 == 0) goto Lc1
            r18.isDownloaded()
        Lc1:
            java.lang.Long r13 = r1.getPersistentId()
            r15 = 678227250(0x286ced32, float:1.3152065E-14)
            r12.P(r15)
            boolean r13 = r12.O(r13)
            boolean r15 = r12.O(r14)
            r13 = r13 | r15
            java.lang.Object r15 = r12.A()
            if (r13 != 0) goto Ldc
            if (r15 != r4) goto Le3
        Ldc:
            z0.C0 r15 = C4.f.h(r2)
            r12.t(r15)
        Le3:
            z0.t0 r15 = (p506z0.InterfaceC7000t0) r15
            r12.Y(r6)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r13 = r1.getLibraryAttributes()
            if (r13 == 0) goto Lf9
            java.util.Map r13 = r13.getAllArtworkTokens()
            if (r13 == 0) goto Lf9
            java.util.Set r13 = r13.entrySet()
            goto Lfa
        Lf9:
            r13 = 0
        Lfa:
            r6 = 678233561(0x286d05d9, float:1.3157411E-14)
            r12.P(r6)
            if (r13 != 0) goto L104
            r6 = 0
            goto L12f
        L104:
            r22 = r13
            java.lang.Iterable r22 = (java.lang.Iterable) r22
            r6 = 678234522(0x286d099a, float:1.3158225E-14)
            r12.P(r6)
            java.lang.Object r6 = r12.A()
            if (r6 != r4) goto L11c
            K.p r6 = new K.p
            r6.<init>(r11)
            r12.t(r6)
        L11c:
            r26 = r6
            oi.l r26 = (p308oi.l) r26
            r6 = 0
            r12.Y(r6)
            r24 = 0
            r25 = 0
            java.lang.String r23 = "\n"
            r27 = 30
            p042bi.v.j0(r22, r23, r24, r25, r26, r27)
        L12f:
            r12.Y(r6)
            r1.getTitle()
            r1.getPersistentId()
            java.lang.Object r13 = r15.getValue()
            java.lang.String r13 = (java.lang.String) r13
            boolean r13 = r1.isUserCreatedPlaylist()
            r6 = 678258365(0x286d66bd, float:1.3178421E-14)
            r12.P(r6)
            java.lang.Object r6 = r15.getValue()
            java.lang.String r6 = (java.lang.String) r6
            boolean r6 = p179i7.a.k(r6)
            if (r6 != 0) goto L1b1
            java.lang.Long r6 = r1.getPersistentId()
            r11 = 678262079(0x286d753f, float:1.31815665E-14)
            r12.P(r11)
            boolean r11 = r12.C(r1)
            boolean r20 = r12.O(r2)
            r11 = r11 | r20
            boolean r20 = r12.C(r5)
            r11 = r11 | r20
            boolean r20 = r12.O(r15)
            r11 = r11 | r20
            boolean r20 = r12.C(r3)
            r11 = r11 | r20
            r20 = r0
            java.lang.Object r0 = r12.A()
            if (r11 != 0) goto L190
            if (r0 != r4) goto L185
            goto L190
        L185:
            r37 = r4
            r39 = r6
            r5 = r15
            r38 = r16
            r15 = r20
            r11 = 0
            goto L1a6
        L190:
            com.apple.android.music.library3.L0 r0 = new com.apple.android.music.library3.L0
            r11 = r6
            r6 = 0
            r37 = r4
            r39 = r11
            r38 = r16
            r11 = 0
            r4 = r3
            r3 = r5
            r5 = r15
            r15 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r12.t(r0)
        L1a6:
            oi.p r0 = (p308oi.p) r0
            r12.Y(r11)
            r2 = r39
            p506z0.V.f(r2, r14, r0, r12)
            goto L1b8
        L1b1:
            r37 = r4
            r5 = r15
            r38 = r16
            r11 = 0
            r15 = r0
        L1b8:
            r12.Y(r11)
            O0.i$a r0 = O0.i.a.f14365a
            r2 = 678298782(0x286e049e, float:1.3212655E-14)
            r12.P(r2)
            r2 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r15
            r3 = 16384(0x4000, float:2.2959E-41)
            if (r2 != r3) goto L1cd
            r6 = 1
            goto L1ce
        L1cd:
            r6 = r11
        L1ce:
            boolean r2 = r12.C(r1)
            r2 = r2 | r6
            r3 = r15 & 112(0x70, float:1.57E-43)
            r4 = 32
            if (r3 != r4) goto L1db
            r6 = 1
            goto L1dc
        L1db:
            r6 = r11
        L1dc:
            r2 = r2 | r6
            java.lang.Object r4 = r12.A()
            if (r2 != 0) goto L1e8
            r2 = r37
            if (r4 != r2) goto L1f2
            goto L1ea
        L1e8:
            r2 = r37
        L1ea:
            com.apple.android.music.library3.K r4 = new com.apple.android.music.library3.K
            r4.<init>(r9, r1, r7)
            r12.t(r4)
        L1f2:
            oi.a r4 = (p308oi.a) r4
            r12.Y(r11)
            r6 = 678295866(0x286df93a, float:1.3210185E-14)
            r12.P(r6)
            r6 = r15 & 7168(0x1c00, float:1.0045E-41)
            r14 = 2048(0x800, float:2.87E-42)
            if (r6 != r14) goto L205
            r6 = 1
            goto L206
        L205:
            r6 = r11
        L206:
            boolean r14 = r12.C(r1)
            r6 = r6 | r14
            r14 = 32
            if (r3 != r14) goto L211
            r3 = 1
            goto L212
        L211:
            r3 = r11
        L212:
            r3 = r3 | r6
            java.lang.Object r6 = r12.A()
            if (r3 != 0) goto L21b
            if (r6 != r2) goto L223
        L21b:
            com.apple.android.music.library3.L r6 = new com.apple.android.music.library3.L
            r6.<init>(r8, r1, r7)
            r12.t(r6)
        L223:
            oi.a r6 = (p308oi.a) r6
            r12.Y(r11)
            O0.i r2 = K.U.e(r0, r4, r6)
            S.e$l r3 = S.C2057e.f18733c
            O0.e$a r4 = O0.c.a.f14350m
            S.z r3 = S.C2099x.a(r3, r4, r12, r11)
            long r14 = r12.f86140T
            int r4 = java.lang.Long.hashCode(r14)
            z0.J0 r6 = r12.T()
            O0.i r2 = O0.h.c(r2, r12)
            o1.g$a r14 = p291o1.InterfaceC5563g.f66765I
            r14.getClass()
            o1.E$a r14 = p291o1.InterfaceC5563g.a.f66767b
            r12.G()
            boolean r15 = r12.f86139S
            if (r15 == 0) goto L254
            r12.H(r14)
            goto L257
        L254:
            r12.r()
        L257:
            o1.g$a$c r15 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r15, r12)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r6, r3, r12)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r12, r4, r6)
            o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r12, r4)
            o1.g$a$d r11 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r11, r12)
            r2 = 1065353216(0x3f800000, float:1.0)
            r7 = 0
            O0.i r2 = S.J0.a(r0, r2, r7)
            O0.e r8 = O0.c.a.f14343e
            m1.a0 r8 = S.C2076l.d(r8, r7)
            long r9 = r12.f86140T
            int r7 = java.lang.Long.hashCode(r9)
            z0.J0 r9 = r12.T()
            O0.i r2 = O0.h.c(r2, r12)
            r12.G()
            boolean r10 = r12.f86139S
            if (r10 == 0) goto L29a
            r12.H(r14)
            goto L29d
        L29a:
            r12.r()
        L29d:
            p506z0.H1.c(r8, r15, r12)
            p506z0.H1.c(r9, r3, r12)
            J3.C1366x.f(r7, r12, r6, r12, r4)
            p506z0.H1.c(r2, r11, r12)
            float r2 = r1.getImageAspectRatio()
            r11 = 0
            O0.i r2 = S.J0.a(r0, r2, r11)
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r4 = r12.y(r3)
            bc.a r4 = (p036bc.a) r4
            long r6 = r4.f35636W
            java.lang.Object r4 = r12.y(r3)
            bc.a r4 = (p036bc.a) r4
            long r14 = r4.f35636W
            r17 = 0
            r18 = 12
            r16 = r12
            r4 = r13
            r12 = r6
            w0.N r14 = p446w0.O.a(r12, r14, r16, r17, r18)
            r6 = r16
            r7 = 2131165653(0x7f0701d5, float:1.794553E38)
            float r7 = E1.M.f(r6, r7)
            java.lang.Object r8 = r6.y(r3)
            bc.a r8 = (p036bc.a) r8
            long r8 = r8.f35629P
            K.M r16 = Bd.c.b(r8, r7)
            z0.E1 r7 = Rb.n.f17011f
            java.lang.Object r7 = r6.y(r7)
            bc.f r7 = (p036bc.f) r7
            a0.g r13 = r7.f35682g
            com.apple.android.music.library3.M0 r7 = new com.apple.android.music.library3.M0
            r8 = r38
            r7.<init>(r8, r1, r4, r5)
            r4 = -1516978513(0xffffffffa594beaf, float:-2.580312E-16)
            r5 = 1
            H0.h r17 = H0.i.c(r4, r5, r7, r6)
            r20 = 8
            r15 = 0
            r19 = 196608(0x30000, float:2.75506E-40)
            r12 = r2
            r18 = r6
            p446w0.T.a(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r6.Y(r5)
            r2 = 2131166672(0x7f0705d0, float:1.7947596E38)
            float r2 = E1.M.f(r6, r2)
            O0.i r2 = S.C2062f1.f(r0, r2)
            E1.M.c(r2, r6)
            java.lang.String r13 = r1.getTitle()
            boolean r23 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r1)
            r1.isExplicit()
            r2 = -1288959901(0xffffffffb32c0863, float:-4.00545E-8)
            r6.P(r2)
            if (r13 == 0) goto L373
            boolean r2 = Gj.A.Q(r13)
            if (r2 == 0) goto L334
            goto L373
        L334:
            java.lang.Object r2 = r6.y(r3)
            bc.a r2 = (p036bc.a) r2
            long r4 = r2.f35667z
            z0.E1 r2 = Rb.n.f17010e
            java.lang.Object r2 = r6.y(r2)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.f35716t
            z1.X r14 = r2.d(r6)
            java.lang.String r2 = r1.getSubtitle()
            if (r2 == 0) goto L359
            int r2 = r2.length()
            if (r2 != 0) goto L357
            goto L359
        L357:
            r15 = 1
            goto L35b
        L359:
            r15 = r21
        L35b:
            boolean r24 = r1.isExplicit()
            r25 = 0
            r27 = 0
            r12 = 0
            r16 = 0
            r19 = 0
            r21 = 0
            r28 = 1233(0x4d1, float:1.728E-42)
            r17 = r4
            r26 = r6
            Xb.f.a(r12, r13, r14, r15, r16, r17, r19, r21, r23, r24, r25, r26, r27, r28)
        L373:
            r11 = 0
            r6.Y(r11)
            java.lang.String r12 = r1.getSubtitle()
            r2 = -1288943051(0xffffffffb32c4a35, float:-4.011436E-8)
            r6.P(r2)
            if (r12 == 0) goto L3d0
            int r2 = r12.length()
            if (r2 != 0) goto L38a
            goto L3d0
        L38a:
            java.lang.String r2 = "recently_added_subtitle-"
            java.lang.String r2 = r2.concat(r12)
            O0.i r13 = com.apple.android.music.utils.ExtensionsKt.b(r0, r2, r6)
            java.lang.Object r2 = r6.y(r3)
            bc.a r2 = (p036bc.a) r2
            long r14 = r2.f35642b
            z0.E1 r2 = Rb.n.f17010e
            java.lang.Object r2 = r6.y(r2)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.f35716t
            z1.X r32 = r2.d(r6)
            r31 = 0
            r34 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r27 = 2
            r28 = 0
            r29 = 1
            r30 = 0
            r35 = 24960(0x6180, float:3.4976E-41)
            r36 = 110584(0x1aff8, float:1.54961E-40)
            r33 = r6
            p446w0.S5.b(r12, r13, r14, r16, r18, r19, r20, r21, r23, r24, r25, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36)
        L3d0:
            r11 = 0
            r6.Y(r11)
            r2 = 2131166476(0x7f07050c, float:1.7947198E38)
            float r2 = E1.M.f(r6, r2)
            O0.i r0 = S.C2062f1.f(r0, r2)
            E1.M.c(r0, r6)
            r5 = 1
            r6.Y(r5)
        L3e6:
            z0.S0 r7 = r6.a0()
            if (r7 == 0) goto L3fd
            com.apple.android.music.library3.M r0 = new com.apple.android.music.library3.M
            r2 = r41
            r3 = r42
            r4 = r43
            r5 = r44
            r6 = r46
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L3fd:
            return
    }

    public static final java.io.Serializable l(com.apple.android.music.mediaapi.models.MediaEntity r9, com.apple.android.music.model.CollectionItemView r10, com.apple.android.music.library2.LibraryViewModel r11, p150gi.c r12) {
            boolean r0 = r12 instanceof com.apple.android.music.library3.d1
            if (r0 == 0) goto L13
            r0 = r12
            com.apple.android.music.library3.d1 r0 = (com.apple.android.music.library3.d1) r0
            int r1 = r0.f44587c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f44587c = r1
            goto L18
        L13:
            com.apple.android.music.library3.d1 r0 = new com.apple.android.music.library3.d1
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f44586b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f44587c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.model.CollectionItemView r10 = r0.f44585a
            p020ai.r.b(r12)
            goto L83
        L29:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L31:
            p020ai.r.b(r12)
            boolean r12 = r9 instanceof com.apple.android.music.mediaapi.models.Album
            if (r12 != 0) goto L39
            goto L89
        L39:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r9.getLibraryAttributes()
            boolean r2 = r12 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            r4 = 0
            if (r2 == 0) goto L45
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r12
            goto L46
        L45:
            r12 = r4
        L46:
            r2 = 6
            if (r12 == 0) goto L4e
            int r12 = r12.getAlbumMediaType()
            goto L4f
        L4e:
            r12 = r2
        L4f:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r9.getLibraryAttributes()
            boolean r6 = r5 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r6 == 0) goto L5a
            r4 = r5
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r4 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r4
        L5a:
            r5 = 0
            if (r4 == 0) goto L63
            long r7 = r4.getRepresentativeItemPersistentId()
            goto L64
        L63:
            r7 = r5
        L64:
            int r4 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r4 <= 0) goto L89
            if (r12 != r2) goto L76
            java.lang.String r12 = r9.catalogId()
            java.lang.String r2 = "0"
            boolean r12 = kotlin.jvm.internal.l.c(r12, r2)
            if (r12 == 0) goto L89
        L76:
            com.apple.android.music.mediaapi.models.Album r9 = (com.apple.android.music.mediaapi.models.Album) r9
            r0.f44585a = r10
            r0.f44587c = r3
            java.lang.Object r12 = r11.queryRepresentativeAlbumContent$app_fuseRelease(r9, r0)
            if (r12 != r1) goto L83
            return r1
        L83:
            com.apple.android.music.model.CollectionItemView r12 = (com.apple.android.music.model.CollectionItemView) r12
            if (r12 != 0) goto L88
            return r10
        L88:
            return r12
        L89:
            return r10
    }
}
