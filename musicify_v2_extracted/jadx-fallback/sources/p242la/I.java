package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f63563a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f63564b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f63565c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.Set<java.lang.String> f63566d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.concurrent.ConcurrentHashMap<java.lang.Integer, V0.C2554u> f63567e = null;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistContentKt$ArtistScrollableContent$1$1", f = "ArtistContent.kt", l = {489}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63568a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.D1<java.lang.Float> f63569b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.viewmodel.FloatingElementsViewModel f63570c;

        /* JADX INFO: renamed from: la.I$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0754a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.viewmodel.FloatingElementsViewModel f63571a;

            public C0754a(com.apple.android.music.viewmodel.FloatingElementsViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f63571a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    java.lang.Number r1 = (java.lang.Number) r1
                    int r1 = r1.intValue()
                    com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = r0.f63571a
                    r0.setContainerTopGradientOverlayColor(r1)
                    r0.setContainerBottomGradientOverlayColor(r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements Qj.InterfaceC1832g<java.lang.Integer> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.m0 f63572a;

            /* JADX INFO: renamed from: la.I$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0755a<T> implements Qj.InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Qj.InterfaceC1833h f63573a;

                /* JADX INFO: renamed from: la.I$a$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "com.apple.android.music.profiles2.ArtistContentKt$ArtistScrollableContent$1$1$invokeSuspend$$inlined$map$1$2", f = "ArtistContent.kt", l = {50}, m = "emit")
                public static final class C0756a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ java.lang.Object f63574a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f63575b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ la.I.a.b.C0755a f63576c;

                    public C0756a(la.I.a.b.C0755a r1, kotlin.coroutines.Continuation r2) {
                            r0 = this;
                            r0.f63576c = r1
                            r0.<init>(r2)
                            return
                    }

                    @Override // p150gi.a
                    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                            r1 = this;
                            r1.f63574a = r2
                            int r2 = r1.f63575b
                            r0 = -2147483648(0xffffffff80000000, float:-0.0)
                            r2 = r2 | r0
                            r1.f63575b = r2
                            la.I$a$b$a r2 = r1.f63576c
                            r0 = 0
                            java.lang.Object r1 = r2.emit(r0, r1)
                            return r1
                    }
                }

                public C0755a(Qj.InterfaceC1833h r1) {
                        r0 = this;
                        r0.<init>()
                        r0.f63573a = r1
                        return
                }

                @Override // Qj.InterfaceC1833h
                public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                        r6 = this;
                        boolean r0 = r8 instanceof la.I.a.b.C0755a.C0756a
                        if (r0 == 0) goto L13
                        r0 = r8
                        la.I$a$b$a$a r0 = (la.I.a.b.C0755a.C0756a) r0
                        int r1 = r0.f63575b
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f63575b = r1
                        goto L18
                    L13:
                        la.I$a$b$a$a r0 = new la.I$a$b$a$a
                        r0.<init>(r6, r8)
                    L18:
                        java.lang.Object r8 = r0.f63574a
                        fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                        int r2 = r0.f63575b
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p020ai.r.b(r8)
                        goto L59
                    L27:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L2f:
                        p020ai.r.b(r8)
                        java.lang.Number r7 = (java.lang.Number) r7
                        float r7 = r7.floatValue()
                        r8 = 0
                        int r8 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
                        if (r8 <= 0) goto L48
                        long r4 = V0.C2558y.f23304b
                        long r7 = V0.C2558y.b(r4, r7)
                        int r7 = F3.m.L(r7)
                        goto L49
                    L48:
                        r7 = 0
                    L49:
                        java.lang.Integer r8 = new java.lang.Integer
                        r8.<init>(r7)
                        r0.f63575b = r3
                        Qj.h r6 = r6.f63573a
                        java.lang.Object r6 = r6.emit(r8, r0)
                        if (r6 != r1) goto L59
                        return r1
                    L59:
                        kotlin.Unit r6 = kotlin.Unit.f62964a
                        return r6
                }
            }

            public b(Qj.m0 r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f63572a = r1
                    return
            }

            @Override // Qj.InterfaceC1832g
            public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.lang.Integer> r2, kotlin.coroutines.Continuation r3) {
                    r1 = this;
                    la.I$a$b$a r0 = new la.I$a$b$a
                    r0.<init>(r2)
                    Qj.m0 r1 = r1.f63572a
                    java.lang.Object r1 = r1.collect(r0, r3)
                    fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                    if (r1 != r2) goto L10
                    return r1
                L10:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public a(p506z0.D1<java.lang.Float> r1, com.apple.android.music.viewmodel.FloatingElementsViewModel r2, kotlin.coroutines.Continuation<? super la.I.a> r3) {
                r0 = this;
                r0.f63569b = r1
                r0.f63570c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                la.I$a r2 = new la.I$a
                z0.D1<java.lang.Float> r0 = r1.f63569b
                com.apple.android.music.viewmodel.FloatingElementsViewModel r1 = r1.f63570c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                la.I$a r0 = (la.I.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f63568a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L3d
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                K.L0 r5 = new K.L0
                z0.D1<java.lang.Float> r1 = r4.f63569b
                r3 = 6
                r5.<init>(r1, r3)
                Qj.m0 r5 = C4.f.l(r5)
                la.I$a$b r1 = new la.I$a$b
                r1.<init>(r5)
                Qj.g r5 = com.apple.android.music.library3.Q0.o(r1)
                la.I$a$a r1 = new la.I$a$a
                com.apple.android.music.viewmodel.FloatingElementsViewModel r3 = r4.f63570c
                r1.<init>(r3)
                r4.f63568a = r2
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L3d
                return r0
            L3d:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f63577a;

        public b(boolean r1) {
                r0 = this;
                r0.<init>()
                r0.f63577a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r2, p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r1 = this;
                U.d r2 = (U.InterfaceC2404d) r2
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                java.lang.String r0 = "$this$item"
                kotlin.jvm.internal.l.g(r2, r0)
                r2 = r4 & 17
                r4 = 16
                if (r2 != r4) goto L20
                boolean r2 = r3.j()
                if (r2 != 0) goto L1c
                goto L20
            L1c:
                r3.I()
                goto L32
            L20:
                O0.i$a r2 = O0.i.a.f14365a
                boolean r1 = r1.f63577a
                if (r1 == 0) goto L29
                float r1 = p242la.I.f63564b
                goto L2b
            L29:
                float r1 = p242la.I.f63565c
            L2b:
                O0.i r1 = S.C2062f1.f(r2, r1)
                E1.M.c(r1, r3)
            L32:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p506z0.Q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.viewmodel.FloatingElementsViewModel f63578a;

        public c(com.apple.android.music.viewmodel.FloatingElementsViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f63578a = r1
                return
        }

        @Override // p506z0.Q
        public final void dispose() {
                r1 = this;
                com.apple.android.music.viewmodel.FloatingElementsViewModel r1 = r1.f63578a
                r0 = 0
                r1.setContainerTopGradientOverlayColor(r0)
                r1.setContainerBottomGradientOverlayColor(r0)
                return
        }
    }

    static {
            r0 = 24
            float r0 = (float) r0
            p242la.I.f63563a = r0
            r0 = 20
            float r0 = (float) r0
            p242la.I.f63564b = r0
            r0 = 12
            float r0 = (float) r0
            p242la.I.f63565c = r0
            java.lang.String r0 = "ALL_UPCOMING_CONCERTS"
            java.lang.String r1 = "nearby-upcoming-concerts"
            java.lang.String r2 = "MORE_TO_HEAR"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1}
            java.util.Set r0 = p042bi.n.q0(r0)
            p242la.I.f63566d = r0
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            p242la.I.f63567e = r0
            return
    }

    public static final void a(com.apple.android.music.profiles2.ArtistViewModel r10, com.apple.android.music.collection.mediaapi.controller.b r11, p242la.C5377t1 r12, p242la.C5328d r13, O0.i.a r14, p506z0.InterfaceC6988n r15, int r16) {
            java.lang.String r0 = "vm"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "detailPresenter"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "lockupFactory"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "callbacks"
            kotlin.jvm.internal.l.g(r13, r0)
            r0 = -1132045652(0xffffffffbc865aac, float:-0.016400658)
            z0.q r15 = r15.i(r0)
            boolean r0 = r15.C(r10)
            if (r0 == 0) goto L23
            r0 = 4
            goto L24
        L23:
            r0 = 2
        L24:
            r0 = r16 | r0
            boolean r1 = r15.C(r11)
            if (r1 == 0) goto L2f
            r1 = 32
            goto L31
        L2f:
            r1 = 16
        L31:
            r0 = r0 | r1
            boolean r1 = r15.O(r12)
            if (r1 == 0) goto L3b
            r1 = 256(0x100, float:3.59E-43)
            goto L3d
        L3b:
            r1 = 128(0x80, float:1.8E-43)
        L3d:
            r0 = r0 | r1
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
            r0 = r0 & 9363(0x2493, float:1.312E-41)
            r1 = 9362(0x2492, float:1.3119E-41)
            if (r0 != r1) goto L52
            boolean r0 = r15.j()
            if (r0 != 0) goto L4d
            goto L52
        L4d:
            r15.I()
        L50:
            r8 = r14
            goto L6d
        L52:
            O0.i$a r14 = O0.i.a.f14365a
            z0.E1 r0 = Rb.n.f17013h
            z0.P0 r0 = r0.b(r12)
            com.apple.android.music.profiles2.a r1 = new com.apple.android.music.profiles2.a
            r1.<init>(r10, r13, r11)
            r2 = -744993300(0xffffffffd3984dec, float:-1.3082847E12)
            r3 = 1
            H0.h r1 = H0.i.c(r2, r3, r1, r15)
            r2 = 56
            p506z0.F.a(r0, r1, r15, r2)
            goto L50
        L6d:
            z0.S0 r14 = r15.a0()
            if (r14 == 0) goto L80
            la.e r3 = new la.e
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            r9 = r16
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r14.f85921d = r3
        L80:
            return
    }

    public static final void b(com.apple.android.music.mediaapi.models.MediaEntity r27, p242la.m2 r28, java.lang.String r29, p506z0.D1 r30, I.C1231c r31, boolean r32, boolean r33, boolean r34, boolean r35, p268mh.C5525w r36, p506z0.D1 r37, p506z0.InterfaceC6988n r38, int r39) {
            r4 = r30
            r5 = r31
            r6 = r32
            r7 = r33
            r8 = r34
            r9 = r35
            r10 = r36
            r12 = r39
            r0 = -432625818(0xffffffffe636a766, float:-2.1563966E23)
            r1 = r38
            z0.q r11 = r1.i(r0)
            r0 = r12 & 6
            r1 = r27
            if (r0 != 0) goto L2a
            boolean r0 = r11.C(r1)
            if (r0 == 0) goto L27
            r0 = 4
            goto L28
        L27:
            r0 = 2
        L28:
            r0 = r0 | r12
            goto L2b
        L2a:
            r0 = r12
        L2b:
            r2 = r12 & 48
            if (r2 != 0) goto L3e
            r2 = r28
            boolean r3 = r11.O(r2)
            if (r3 == 0) goto L3a
            r3 = 32
            goto L3c
        L3a:
            r3 = 16
        L3c:
            r0 = r0 | r3
            goto L40
        L3e:
            r2 = r28
        L40:
            r3 = r12 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L53
            r3 = r29
            boolean r13 = r11.O(r3)
            if (r13 == 0) goto L4f
            r13 = 256(0x100, float:3.59E-43)
            goto L51
        L4f:
            r13 = 128(0x80, float:1.8E-43)
        L51:
            r0 = r0 | r13
            goto L55
        L53:
            r3 = r29
        L55:
            r13 = r12 & 3072(0xc00, float:4.305E-42)
            r14 = 2048(0x800, float:2.87E-42)
            if (r13 != 0) goto L66
            boolean r13 = r11.O(r4)
            if (r13 == 0) goto L63
            r13 = r14
            goto L65
        L63:
            r13 = 1024(0x400, float:1.435E-42)
        L65:
            r0 = r0 | r13
        L66:
            r13 = r12 & 24576(0x6000, float:3.4438E-41)
            r16 = 32768(0x8000, float:4.5918E-41)
            if (r13 != 0) goto L82
            r13 = r12 & r16
            if (r13 != 0) goto L76
            boolean r13 = r11.O(r5)
            goto L7a
        L76:
            boolean r13 = r11.C(r5)
        L7a:
            if (r13 == 0) goto L7f
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L81
        L7f:
            r13 = 8192(0x2000, float:1.148E-41)
        L81:
            r0 = r0 | r13
        L82:
            r13 = 196608(0x30000, float:2.75506E-40)
            r13 = r13 & r12
            if (r13 != 0) goto L93
            boolean r13 = r11.c(r6)
            if (r13 == 0) goto L90
            r13 = 131072(0x20000, float:1.83671E-40)
            goto L92
        L90:
            r13 = 65536(0x10000, float:9.1835E-41)
        L92:
            r0 = r0 | r13
        L93:
            r13 = 1572864(0x180000, float:2.204052E-39)
            r13 = r13 & r12
            if (r13 != 0) goto La4
            boolean r13 = r11.c(r7)
            if (r13 == 0) goto La1
            r13 = 1048576(0x100000, float:1.469368E-39)
            goto La3
        La1:
            r13 = 524288(0x80000, float:7.34684E-40)
        La3:
            r0 = r0 | r13
        La4:
            r13 = 12582912(0xc00000, float:1.7632415E-38)
            r13 = r13 & r12
            if (r13 != 0) goto Lb5
            boolean r13 = r11.c(r8)
            if (r13 == 0) goto Lb2
            r13 = 8388608(0x800000, float:1.1754944E-38)
            goto Lb4
        Lb2:
            r13 = 4194304(0x400000, float:5.877472E-39)
        Lb4:
            r0 = r0 | r13
        Lb5:
            r13 = 100663296(0x6000000, float:2.4074124E-35)
            r13 = r13 & r12
            if (r13 != 0) goto Lc6
            boolean r13 = r11.c(r9)
            if (r13 == 0) goto Lc3
            r13 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc5
        Lc3:
            r13 = 33554432(0x2000000, float:9.403955E-38)
        Lc5:
            r0 = r0 | r13
        Lc6:
            r13 = 805306368(0x30000000, float:4.656613E-10)
            r13 = r13 & r12
            if (r13 != 0) goto Ld7
            boolean r13 = r11.O(r10)
            if (r13 == 0) goto Ld4
            r13 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ld6
        Ld4:
            r13 = 268435456(0x10000000, float:2.524355E-29)
        Ld6:
            r0 = r0 | r13
        Ld7:
            r13 = 306783379(0x12492493, float:6.34695E-28)
            r13 = r13 & r0
            r15 = 306783378(0x12492492, float:6.3469493E-28)
            if (r13 != r15) goto Lee
            boolean r13 = r11.j()
            if (r13 != 0) goto Le7
            goto Lee
        Le7:
            r11.I()
            r7 = r4
            r8 = r5
            goto L308
        Lee:
            if (r8 == 0) goto L100
            z0.S0 r13 = r11.a0()
            if (r13 == 0) goto L32b
            la.g r0 = new la.g
            r11 = r37
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.f85921d = r0
            return
        L100:
            r7 = r4
            r8 = r5
            r1 = 0
            r9 = 1
            long r12 = Rb.C1872a.a(r1, r11, r9)
            z0.E1 r1 = p312p1.C5675o0.f67966h
            java.lang.Object r1 = r11.y(r1)
            O1.c r1 = (O1.c) r1
            float r1 = r1.getDensity()
            boolean r2 = Rb.I.e(r11)
            r3 = 929330447(0x3764750f, float:1.3617114E-5)
            r11.P(r3)
            boolean r3 = r11.d(r1)
            r4 = r0 & 7168(0x1c00, float:1.0045E-41)
            r15 = 0
            if (r4 != r14) goto L12a
            r5 = r9
            goto L12b
        L12a:
            r5 = r15
        L12b:
            r3 = r3 | r5
            java.lang.Object r5 = r11.A()
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != 0) goto L136
            if (r5 != r6) goto L142
        L136:
            la.h r3 = new la.h
            r3.<init>(r7, r1)
            z0.M r5 = C4.f.f(r3)
            r11.t(r5)
        L142:
            z0.D1 r5 = (p506z0.D1) r5
            r11.Y(r15)
            r3 = 929351746(0x3764c842, float:1.3636485E-5)
            r11.P(r3)
            boolean r3 = r11.d(r1)
            if (r4 != r14) goto L156
            r17 = r9
            goto L158
        L156:
            r17 = r15
        L158:
            r3 = r3 | r17
            java.lang.Object r9 = r11.A()
            if (r3 != 0) goto L166
            if (r9 != r6) goto L163
            goto L166
        L163:
            r3 = r37
            goto L170
        L166:
            la.i r9 = new la.i
            r3 = r37
            r9.<init>(r7, r3, r1)
            r11.t(r9)
        L170:
            oi.a r9 = (p308oi.a) r9
            r11.Y(r15)
            O0.i$a r14 = O0.i.a.f14365a
            r15 = 1065353216(0x3f800000, float:1.0)
            r18 = r0
            O0.i r0 = S.C2062f1.e(r14, r15)
            r15 = 0
            r3 = 6
            O0.i r0 = Gj.f.k(r0, r10, r15, r3)
            O0.e r3 = O0.c.a.f14339a
            r21 = r5
            r20 = r15
            r15 = 0
            m1.a0 r5 = S.C2076l.d(r3, r15)
            r22 = r12
            long r12 = r11.f86140T
            int r12 = java.lang.Long.hashCode(r12)
            z0.J0 r13 = r11.T()
            O0.i r0 = O0.h.c(r0, r11)
            o1.g$a r15 = p291o1.InterfaceC5563g.f66765I
            r15.getClass()
            o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r10 = r11.f86139S
            if (r10 == 0) goto L1b2
            r11.H(r15)
            goto L1b5
        L1b2:
            r11.r()
        L1b5:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r10, r11)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r13, r5, r11)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            o1.g$a$b r13 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r12, r13)
            o1.g$a$a r12 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r12)
            r24 = r9
            o1.g$a$d r9 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r9, r11)
            r25 = r9
            r0 = 1065353216(0x3f800000, float:1.0)
            O0.i r9 = S.C2062f1.e(r14, r0)
            r0 = 966824372(0x39a091b4, float:3.0626135E-4)
            r11.P(r0)
            r0 = 57344(0xe000, float:8.0356E-41)
            r0 = r18 & r0
            r26 = r14
            r14 = 16384(0x4000, float:2.2959E-41)
            if (r0 == r14) goto L1fc
            r0 = r18 & r16
            if (r0 == 0) goto L1f8
            boolean r0 = r11.C(r8)
            if (r0 == 0) goto L1f8
            goto L1fc
        L1f8:
            r0 = 0
        L1f9:
            r14 = 2048(0x800, float:2.87E-42)
            goto L1fe
        L1fc:
            r0 = 1
            goto L1f9
        L1fe:
            if (r4 != r14) goto L202
            r4 = 1
            goto L203
        L202:
            r4 = 0
        L203:
            r0 = r0 | r4
            boolean r4 = r11.d(r1)
            r0 = r0 | r4
            boolean r4 = r11.c(r2)
            r0 = r0 | r4
            java.lang.Object r4 = r11.A()
            if (r0 != 0) goto L216
            if (r4 != r6) goto L21e
        L216:
            la.j r4 = new la.j
            r4.<init>(r8, r7, r1, r2)
            r11.t(r4)
        L21e:
            oi.l r4 = (p308oi.l) r4
            r0 = 0
            r11.Y(r0)
            O0.i r2 = V0.L.a(r9, r4)
            m1.a0 r3 = S.C2076l.d(r3, r0)
            r38 = r1
            long r0 = r11.f86140T
            int r0 = java.lang.Long.hashCode(r0)
            z0.J0 r1 = r11.T()
            O0.i r2 = O0.h.c(r2, r11)
            r11.G()
            boolean r4 = r11.f86139S
            if (r4 == 0) goto L247
            r11.H(r15)
            goto L24a
        L247:
            r11.r()
        L24a:
            p506z0.H1.c(r3, r10, r11)
            p506z0.H1.c(r1, r5, r11)
            J3.C1366x.f(r0, r11, r13, r11, r12)
            r0 = r25
            p506z0.H1.c(r2, r0, r11)
            java.lang.Object r0 = r8.d()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r0 = r0 / r38
            int r1 = (r0 > r20 ? 1 : (r0 == r20 ? 0 : -1))
            if (r1 >= 0) goto L26b
            r15 = r20
            goto L26c
        L26b:
            r15 = r0
        L26c:
            r0 = 990057071(0x3b03126f, float:0.002)
            float r15 = r15 * r0
            r19 = 1065353216(0x3f800000, float:1.0)
            float r5 = r15 + r19
            z0.E1 r0 = Rb.n.f17018n
            r9 = r24
            z0.P0 r9 = r0.b(r9)
            la.H r0 = new la.H
            r2 = r27
            r3 = r28
            r4 = r29
            r1 = r33
            r10 = r6
            r12 = r21
            r6 = r32
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r1 = 2133630130(0x7f2c9cb2, float:2.2944082E38)
            r2 = 1
            H0.h r0 = H0.i.c(r1, r2, r0, r11)
            r1 = 56
            p506z0.F.a(r9, r0, r11, r1)
            r11.Y(r2)
            r0 = 966999377(0x39a33d51, float:3.1135467E-4)
            r11.P(r0)
            if (r35 != 0) goto L300
            r0 = 1077936128(0x40400000, float:3.0)
            if (r33 == 0) goto L2ab
            goto L2b0
        L2ab:
            if (r32 == 0) goto L2ae
            goto L2b0
        L2ae:
            r0 = 1073741824(0x40000000, float:2.0)
        L2b0:
            if (r32 == 0) goto L2b5
            r1 = 1056964608(0x3f000000, float:0.5)
            goto L2b7
        L2b5:
            r1 = 1065353216(0x3f800000, float:1.0)
        L2b7:
            z0.T r2 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r2 = r11.y(r2)
            android.content.res.Configuration r2 = (android.content.res.Configuration) r2
            int r2 = r2.screenWidthDp
            float r2 = (float) r2
            float r2 = r2 * r1
            r1 = 1065353216(0x3f800000, float:1.0)
            float r0 = r0 + r1
            float r0 = r0 * r2
            r2 = r26
            O0.i r1 = S.C2062f1.e(r2, r1)
            O0.i r0 = S.C2062f1.f(r1, r0)
            r1 = 967037545(0x39a3d269, float:3.124655E-4)
            r11.P(r1)
            boolean r1 = r11.O(r12)
            r2 = r22
            boolean r4 = r11.f(r2)
            r1 = r1 | r4
            java.lang.Object r4 = r11.A()
            if (r1 != 0) goto L2ea
            if (r4 != r10) goto L2f2
        L2ea:
            la.k r4 = new la.k
            r4.<init>(r2, r12)
            r11.t(r4)
        L2f2:
            oi.l r4 = (p308oi.l) r4
            r15 = 0
            r11.Y(r15)
            O0.i r0 = S0.l.a(r0, r4)
            S.C2076l.a(r0, r11, r15)
            goto L301
        L300:
            r15 = 0
        L301:
            r11.Y(r15)
            r2 = 1
            r11.Y(r2)
        L308:
            z0.S0 r13 = r11.a0()
            if (r13 == 0) goto L32b
            la.l r0 = new la.l
            r1 = r27
            r2 = r28
            r3 = r29
            r6 = r32
            r9 = r35
            r10 = r36
            r11 = r37
            r12 = r39
            r4 = r7
            r5 = r8
            r7 = r33
            r8 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.f85921d = r0
        L32b:
            return
    }

    public static final void c(com.apple.android.music.profiles2.ArtistViewModel r48, com.apple.android.music.collection.mediaapi.controller.b r49, com.apple.android.music.mediaapi.models.MediaEntity r50, p242la.m2 r51, boolean r52, java.lang.String r53, java.lang.String r54, java.lang.String r55, p268mh.C5525w r56, p242la.C5328d r57, p506z0.InterfaceC6988n r58, int r59) {
            r1 = r48
            r2 = r50
            r4 = r51
            r0 = r52
            r7 = r54
            r15 = r55
            r3 = r57
            r5 = -1920872557(0xffffffff8d81cf93, float:-8.0002105E-31)
            r6 = r58
            z0.q r11 = r6.i(r5)
            boolean r5 = r11.C(r1)
            r6 = 2
            if (r5 == 0) goto L20
            r5 = 4
            goto L21
        L20:
            r5 = r6
        L21:
            r5 = r59 | r5
            r14 = r49
            boolean r8 = r11.C(r14)
            if (r8 == 0) goto L2e
            r8 = 32
            goto L30
        L2e:
            r8 = 16
        L30:
            r5 = r5 | r8
            boolean r8 = r11.C(r2)
            if (r8 == 0) goto L3a
            r8 = 256(0x100, float:3.59E-43)
            goto L3c
        L3a:
            r8 = 128(0x80, float:1.8E-43)
        L3c:
            r5 = r5 | r8
            boolean r8 = r11.O(r4)
            if (r8 == 0) goto L46
            r8 = 2048(0x800, float:2.87E-42)
            goto L48
        L46:
            r8 = 1024(0x400, float:1.435E-42)
        L48:
            r5 = r5 | r8
            boolean r8 = r11.c(r0)
            if (r8 == 0) goto L52
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L54
        L52:
            r8 = 8192(0x2000, float:1.148E-41)
        L54:
            r5 = r5 | r8
            r8 = r53
            boolean r10 = r11.O(r8)
            if (r10 == 0) goto L60
            r10 = 131072(0x20000, float:1.83671E-40)
            goto L62
        L60:
            r10 = 65536(0x10000, float:9.1835E-41)
        L62:
            r5 = r5 | r10
            boolean r10 = r11.O(r7)
            if (r10 == 0) goto L6c
            r10 = 1048576(0x100000, float:1.469368E-39)
            goto L6e
        L6c:
            r10 = 524288(0x80000, float:7.34684E-40)
        L6e:
            r5 = r5 | r10
            boolean r10 = r11.O(r15)
            if (r10 == 0) goto L78
            r10 = 8388608(0x800000, float:1.1754944E-38)
            goto L7a
        L78:
            r10 = 4194304(0x400000, float:5.877472E-39)
        L7a:
            r5 = r5 | r10
            r10 = r56
            boolean r16 = r11.O(r10)
            if (r16 == 0) goto L86
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto L88
        L86:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        L88:
            r5 = r5 | r16
            boolean r16 = r11.O(r3)
            if (r16 == 0) goto L93
            r16 = 536870912(0x20000000, float:1.0842022E-19)
            goto L95
        L93:
            r16 = 268435456(0x10000000, float:2.524355E-29)
        L95:
            r5 = r5 | r16
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r9 = r5 & r16
            r12 = 306783378(0x12492492, float:6.3469493E-28)
            if (r9 != r12) goto Lad
            boolean r9 = r11.j()
            if (r9 != 0) goto La8
            goto Lad
        La8:
            r11.I()
            goto L564
        Lad:
            boolean r7 = Rb.I.a(r11)
            z0.T r9 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r9 = r11.y(r9)
            android.content.res.Configuration r9 = (android.content.res.Configuration) r9
            int r9 = r9.orientation
            r13 = 0
            if (r9 != r6) goto Lc0
            r6 = 1
            goto Lc1
        Lc0:
            r6 = r13
        Lc1:
            if (r7 == 0) goto Lc7
            if (r6 == 0) goto Lc7
            r6 = 1
            goto Lc8
        Lc7:
            r6 = r13
        Lc8:
            java.lang.String r9 = r4.f64076a
            if (r9 == 0) goto Ld6
            boolean r20 = Gj.A.Q(r9)
            if (r20 == 0) goto Ld3
            goto Ld6
        Ld3:
            r20 = r13
            goto Ld8
        Ld6:
            r20 = 1
        Ld8:
            if (r7 == 0) goto Le7
            if (r0 == 0) goto Le4
            if (r9 == 0) goto Le4
            boolean r21 = Gj.A.Q(r9)
            if (r21 == 0) goto Le7
        Le4:
            r21 = 1
            goto Le9
        Le7:
            r21 = r13
        Le9:
            if (r7 != 0) goto Lfe
            if (r9 == 0) goto Lf3
            boolean r9 = Gj.A.Q(r9)
            if (r9 == 0) goto Lfe
        Lf3:
            if (r54 == 0) goto Lfb
            boolean r9 = Gj.A.Q(r54)
            if (r9 == 0) goto Lfe
        Lfb:
            r22 = 1
            goto L100
        Lfe:
            r22 = r13
        L100:
            r9 = 3
            U.L r9 = U.O.a(r13, r11, r9)
            z0.D1 r8 = Nj.K.h(r9, r11)
            r12 = 353151223(0x150ca8f7, float:2.8406065E-26)
            r11.P(r12)
            java.lang.Object r12 = r11.A()
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r12 != r13) goto L11f
            r12 = 0
            I.c r12 = I.C1235e.a(r12)
            r11.t(r12)
        L11f:
            I.c r12 = (I.C1231c) r12
            r0 = 0
            r11.Y(r0)
            la.x1 r0 = Nj.K.i(r9, r12, r11)
            r25 = r5
            r4 = 0
            r2 = 1
            long r4 = Rb.C1872a.a(r4, r11, r2)
            r23 = r12
            r12 = 0
            r26 = r13
            r13 = 4
            r24 = r6
            r27 = r9
            r6 = r23
            r17 = 67108864(0x4000000, float:1.5046328E-36)
            r18 = 2048(0x800, float:2.87E-42)
            r23 = r2
            r9 = r4
            r4 = r26
            r2 = 131072(0x20000, float:1.83671E-40)
            r5 = 0
            z0.D1 r9 = Nj.K.j(r8, r9, r11, r12, r13)
            androidx.lifecycle.g0 r10 = p393t3.a.a(r11)
            if (r10 == 0) goto L588
            boolean r12 = r10 instanceof androidx.lifecycle.InterfaceC2919q
            if (r12 == 0) goto L160
            r12 = r10
            androidx.lifecycle.q r12 = (androidx.lifecycle.InterfaceC2919q) r12
            s3.a r12 = r12.getDefaultViewModelCreationExtras()
            goto L162
        L160:
            s3.a$a r12 = p374s3.a.C0822a.f75177b
        L162:
            kotlin.jvm.internal.H r13 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.viewmodel.FloatingElementsViewModel> r2 = com.apple.android.music.viewmodel.FloatingElementsViewModel.class
            vi.d r2 = r13.b(r2)
            androidx.lifecycle.b0 r2 = p393t3.b.a(r2, r10, r12, r11)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r2 = (com.apple.android.music.viewmodel.FloatingElementsViewModel) r2
            r10 = 353193275(0x150d4d3b, float:2.8535647E-26)
            r11.P(r10)
            boolean r10 = r11.O(r9)
            boolean r12 = r11.C(r2)
            r10 = r10 | r12
            java.lang.Object r12 = r11.A()
            r13 = 0
            if (r10 != 0) goto L188
            if (r12 != r4) goto L190
        L188:
            la.I$a r12 = new la.I$a
            r12.<init>(r9, r2, r13)
            r11.t(r12)
        L190:
            oi.p r12 = (p308oi.p) r12
            r11.Y(r5)
            p506z0.V.f(r2, r9, r12, r11)
            r10 = 353225646(0x150dcbae, float:2.8635398E-26)
            r11.P(r10)
            boolean r10 = r11.C(r2)
            java.lang.Object r12 = r11.A()
            if (r10 != 0) goto L1aa
            if (r12 != r4) goto L1b4
        L1aa:
            Ba.c0 r12 = new Ba.c0
            r10 = 10
            r12.<init>(r2, r10)
            r11.t(r12)
        L1b4:
            oi.l r12 = (p308oi.l) r12
            r11.Y(r5)
            p506z0.V.c(r2, r12, r11)
            z0.E1 r2 = Rb.n.f17008c
            java.lang.Object r10 = r11.y(r2)
            bc.l r10 = (p036bc.l) r10
            float r10 = r10.f35817b
            r12 = 353239729(0x150e02b1, float:2.8678795E-26)
            r11.P(r12)
            if (r7 == 0) goto L1eb
            java.lang.Object r26 = r11.y(r2)
            r28 = 6
            r12 = r26
            bc.l r12 = (p036bc.l) r12
            oi.q<W8.c, z0.n, java.lang.Integer, W8.b> r12 = r12.f35816a
            W8.c r13 = W8.c.f24804a
            java.lang.Integer r5 = java.lang.Integer.valueOf(r28)
            java.lang.Object r5 = r12.invoke(r13, r11, r5)
            W8.b r5 = (W8.b) r5
            float r5 = r5.f24803c
            int r12 = (int) r5
            r5 = 0
            goto L1ef
        L1eb:
            r28 = 6
            r12 = r23
        L1ef:
            r11.Y(r5)
            java.lang.Object r5 = r11.y(r2)
            bc.l r5 = (p036bc.l) r5
            bc.z r5 = r5.f35812D
            int r5 = r5.f35869b
            r13 = 353254769(0x150e3d71, float:2.872514E-26)
            r11.P(r13)
            if (r7 == 0) goto L221
            java.lang.Object r13 = r11.y(r2)
            bc.l r13 = (p036bc.l) r13
            oi.q<W8.c, z0.n, java.lang.Integer, W8.b> r13 = r13.f35816a
            r29 = r5
            W8.c r5 = W8.c.f24810d
            r30 = r6
            java.lang.Integer r6 = java.lang.Integer.valueOf(r28)
            java.lang.Object r5 = r13.invoke(r5, r11, r6)
            W8.b r5 = (W8.b) r5
            float r5 = r5.f24803c
            int r5 = (int) r5
        L21f:
            r6 = 0
            goto L228
        L221:
            r29 = r5
            r30 = r6
            r5 = r23
            goto L21f
        L228:
            r11.Y(r6)
            if (r7 == 0) goto L234
            if (r24 != 0) goto L234
            java.lang.Integer r6 = java.lang.Integer.valueOf(r28)
            goto L235
        L234:
            r6 = 0
        L235:
            java.lang.Object r2 = r11.y(r2)
            bc.l r2 = (p036bc.l) r2
            float r2 = r2.f35823h
            java.util.Map r13 = r50.getViews()
            r28 = r2
            if (r13 == 0) goto L254
            java.lang.String r2 = "canvas"
            java.lang.Object r2 = r13.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L254
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            goto L255
        L254:
            r2 = 0
        L255:
            r13 = 353308011(0x150f0d6b, float:2.8889205E-26)
            r11.P(r13)
            r13 = 29360128(0x1c00000, float:7.052966E-38)
            r13 = r25 & r13
            r31 = r2
            r2 = 8388608(0x800000, float:1.1754944E-38)
            if (r13 != r2) goto L268
            r19 = r23
            goto L26a
        L268:
            r19 = 0
        L26a:
            r32 = 1879048192(0x70000000, float:1.5845633E29)
            r15 = r25 & r32
            r2 = 536870912(0x20000000, float:1.0842022E-19)
            if (r15 != r2) goto L275
            r16 = r23
            goto L277
        L275:
            r16 = 0
        L277:
            r16 = r19 | r16
            java.lang.Object r2 = r11.A()
            if (r16 != 0) goto L281
            if (r2 != r4) goto L28a
        L281:
            if (r55 != 0) goto L285
            r2 = 0
            goto L287
        L285:
            Sa.p r2 = r3.f63901j
        L287:
            r11.t(r2)
        L28a:
            oi.a r2 = (p308oi.a) r2
            r16 = r2
            r2 = 0
            r11.Y(r2)
            r2 = 353311940(0x150f1cc4, float:2.8901312E-26)
            r11.P(r2)
            r2 = 432(0x1b0, float:6.05E-43)
            if (r20 != 0) goto L2a7
            Ba.j0 r3 = Ba.j0.f1143a
            r33 = r15
            r15 = r27
            r3.g(r15, r11, r2)
        L2a5:
            r3 = 0
            goto L2ac
        L2a7:
            r33 = r15
            r15 = r27
            goto L2a5
        L2ac:
            r11.Y(r3)
            O0.i$a r3 = O0.i.a.f14365a
            r27 = r15
            r15 = 1065353216(0x3f800000, float:1.0)
            O0.i r34 = S.C2062f1.e(r3, r15)
            O0.i r2 = Kf.f.g(r34)
            r15 = 0
            O0.i r0 = p154h1.f.a(r2, r0, r15)
            O0.e r2 = O0.c.a.f14339a
            r15 = 0
            m1.a0 r2 = S.C2076l.d(r2, r15)
            r15 = r5
            r35 = r6
            long r5 = r11.f86140T
            int r5 = java.lang.Long.hashCode(r5)
            z0.J0 r6 = r11.T()
            O0.i r0 = O0.h.c(r0, r11)
            o1.g$a r36 = p291o1.InterfaceC5563g.f66765I
            r36.getClass()
            r36 = r3
            o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            r37 = r5
            boolean r5 = r11.f86139S
            if (r5 == 0) goto L2f0
            r11.H(r3)
            goto L2f3
        L2f0:
            r11.r()
        L2f3:
            o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r3, r11)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r6, r2, r11)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r37)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r2, r3)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r2, r11)
            S.q r0 = S.C2086q.f18836a
            z0.O0<androidx.lifecycle.C> r2 = p333q3.c.f69365a
            java.lang.Object r2 = r11.y(r2)
            androidx.lifecycle.C r2 = (androidx.lifecycle.C) r2
            androidx.lifecycle.u r2 = r2.getLifecycle()
            Qj.l0 r2 = r2.c()
            z0.t0 r2 = C4.f.c(r2, r11)
            Qj.x0 r3 = r1.isHostHiddenFlow()
            z0.t0 r3 = p333q3.b.c(r3, r11)
            Qj.x0 r5 = r1.isPlayerExpandedFlow()
            z0.t0 r5 = p333q3.b.c(r5, r11)
            r6 = -1220509642(0xffffffffb7408036, float:-1.1473943E-5)
            r11.P(r6)
            java.lang.Object r6 = r11.A()
            if (r6 != r4) goto L34e
            com.apple.android.music.player.c r6 = new com.apple.android.music.player.c
            r6.<init>(r3, r5, r2)
            z0.M r6 = C4.f.f(r6)
            r11.t(r6)
        L34e:
            z0.D1 r6 = (p506z0.D1) r6
            r5 = 0
            r11.Y(r5)
            int r2 = r25 >> 6
            r2 = r2 & 126(0x7e, float:1.77E-43)
            int r3 = r25 >> 12
            r3 = r3 & 896(0x380, float:1.256E-42)
            r2 = r2 | r3
            r3 = 32768(0x8000, float:4.5918E-41)
            r2 = r2 | r3
            int r3 = r25 << 3
            r3 = r3 & r32
            r2 = r2 | r3
            r3 = r51
            r14 = r2
            r5 = r8
            r38 = r10
            r39 = r12
            r44 = r13
            r41 = r15
            r45 = r16
            r10 = r22
            r8 = r24
            r43 = r28
            r40 = r29
            r1 = r31
            r42 = r35
            r46 = r36
            r26 = 0
            r2 = r50
            r16 = r0
            r0 = r4
            r12 = r6
            r15 = r9
            r13 = r11
            r9 = r21
            r6 = r30
            r4 = r54
            r11 = r56
            b(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r12 = r6
            r5 = r7
            r6 = r8
            r7 = r9
            r8 = r10
            r3 = r13
            O0.i r4 = r16.b()
            r9 = -1220464464(0xffffffffb74130b0, float:-1.1515032E-5)
            r3.P(r9)
            boolean r9 = r3.O(r15)
            java.lang.Object r10 = r3.A()
            if (r9 != 0) goto L3b3
            if (r10 != r0) goto L3bc
        L3b3:
            la.w r10 = new la.w
            r9 = 0
            r10.<init>(r15, r9)
            r3.t(r10)
        L3bc:
            oi.l r10 = (p308oi.l) r10
            r15 = 0
            r3.Y(r15)
            O0.i r4 = S0.l.a(r4, r10)
            E1.M.c(r4, r3)
            z0.E1 r4 = Rb.n.f17014i
            java.lang.Object r4 = r3.y(r4)
            N8.q r4 = (N8.q) r4
            N8.d r13 = r4.getMetricImpressionLogger()
            r4 = -1220455346(0xffffffffb741544e, float:-1.1523325E-5)
            r3.P(r4)
            boolean r1 = r3.O(r1)
            java.lang.Object r4 = r3.A()
            if (r1 != 0) goto L3e7
            if (r4 != r0) goto L40b
        L3e7:
            r49.getClass()
            com.apple.android.music.collection.mediaapi.controller.b$b r1 = com.apple.android.music.collection.mediaapi.controller.b.t(r2)
            if (r1 != 0) goto L3f3
            r1 = r26
            goto L407
        L3f3:
            int r1 = r1.f38579a
            if (r1 <= 0) goto L3fa
            java.lang.String r1 = "Nearby Shows"
            goto L3fc
        L3fa:
            java.lang.String r1 = "On Tour"
        L3fc:
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r1, r4)
            java.util.Map r1 = p042bi.G.o(r9)
        L407:
            r3.t(r1)
            r4 = r1
        L40b:
            r10 = r4
            java.util.Map r10 = (java.util.Map) r10
            r15 = 0
            r3.Y(r15)
            r1 = r46
            r4 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.e(r1, r4)
            r4 = -1220448988(0xffffffffb7416d24, float:-1.1529108E-5)
            r3.P(r4)
            boolean r4 = r3.C(r12)
            java.lang.Object r9 = r3.A()
            if (r4 != 0) goto L42c
            if (r9 != r0) goto L435
        L42c:
            la.x r9 = new la.x
            r4 = 0
            r9.<init>(r12, r4)
            r3.t(r9)
        L435:
            oi.l r9 = (p308oi.l) r9
            r15 = 0
            r3.Y(r15)
            O0.i r21 = V0.L.a(r1, r9)
            float r1 = p242la.I.f63563a
            if (r20 != 0) goto L45d
            if (r7 != 0) goto L45d
            r4 = 820935032(0x30ee7978, float:1.7351303E-9)
            r3.P(r4)
            Sb.v r4 = Sb.C2298v.f20504a
            r4.getClass()
            r4 = 54
            S.T0 r1 = Sb.C2298v.d(r1, r3, r4, r15)
            r3.Y(r15)
            r4 = 1
        L45a:
            r22 = r1
            goto L473
        L45d:
            r4 = 821050786(0x30f03da2, float:1.7479815E-9)
            r3.P(r4)
            Sb.v r4 = Sb.C2298v.f20504a
            r4.getClass()
            r4 = 1
            r9 = 432(0x1b0, float:6.05E-43)
            S.T0 r1 = Sb.C2298v.e(r15, r1, r3, r9, r4)
            r3.Y(r15)
            goto L45a
        L473:
            r1 = -1220435383(0xffffffffb741a249, float:-1.1541481E-5)
            r3.P(r1)
            r1 = r48
            boolean r9 = r3.C(r1)
            boolean r11 = r3.C(r2)
            r9 = r9 | r11
            r11 = 458752(0x70000, float:6.42848E-40)
            r11 = r25 & r11
            r12 = 131072(0x20000, float:1.83671E-40)
            if (r11 != r12) goto L48e
            r12 = r4
            goto L48f
        L48e:
            r12 = r15
        L48f:
            r9 = r9 | r12
            r11 = r25
            r12 = r11 & 7168(0x1c00, float:1.0045E-41)
            r14 = 2048(0x800, float:2.87E-42)
            if (r12 != r14) goto L49a
            r12 = r4
            goto L49b
        L49a:
            r12 = r15
        L49b:
            r9 = r9 | r12
            boolean r12 = r3.c(r5)
            r9 = r9 | r12
            boolean r12 = r3.c(r6)
            r9 = r9 | r12
            boolean r12 = r3.c(r7)
            r9 = r9 | r12
            boolean r12 = r3.c(r8)
            r9 = r9 | r12
            r14 = r44
            r12 = 8388608(0x800000, float:1.1754944E-38)
            if (r14 != r12) goto L4b8
            r12 = r4
            goto L4b9
        L4b8:
            r12 = r15
        L4b9:
            r9 = r9 | r12
            boolean r12 = r3.C(r10)
            r9 = r9 | r12
            r12 = 234881024(0xe000000, float:1.5777218E-30)
            r11 = r11 & r12
            r12 = 67108864(0x4000000, float:1.5046328E-36)
            if (r11 != r12) goto L4c8
            r12 = r4
            goto L4c9
        L4c8:
            r12 = r15
        L4c9:
            r9 = r9 | r12
            r12 = r45
            boolean r11 = r3.O(r12)
            r9 = r9 | r11
            boolean r11 = r3.C(r13)
            r9 = r9 | r11
            r14 = r33
            r11 = 536870912(0x20000000, float:1.0842022E-19)
            if (r14 != r11) goto L4de
            r11 = r4
            goto L4df
        L4de:
            r11 = r15
        L4df:
            r9 = r9 | r11
            r11 = r38
            boolean r14 = r3.d(r11)
            r9 = r9 | r14
            r14 = r39
            boolean r16 = r3.e(r14)
            r9 = r9 | r16
            r4 = r40
            boolean r16 = r3.e(r4)
            r9 = r9 | r16
            r15 = r41
            boolean r16 = r3.e(r15)
            r9 = r9 | r16
            r1 = r42
            boolean r16 = r3.O(r1)
            r9 = r9 | r16
            r35 = r1
            r1 = r43
            boolean r16 = r3.d(r1)
            r9 = r9 | r16
            r28 = r1
            java.lang.Object r1 = r3.A()
            if (r9 != 0) goto L51e
            if (r1 != r0) goto L51c
            goto L51e
        L51c:
            r11 = r3
            goto L542
        L51e:
            la.y r0 = new la.y
            r1 = r48
            r9 = r55
            r47 = r3
            r17 = r4
            r16 = r14
            r18 = r15
            r20 = r28
            r19 = r35
            r4 = r51
            r3 = r53
            r14 = r57
            r15 = r11
            r11 = r56
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r11 = r47
            r11.t(r0)
            r1 = r0
        L542:
            r14 = r1
            oi.l r14 = (p308oi.l) r14
            r15 = 0
            r11.Y(r15)
            r12 = 0
            r13 = 0
            r9 = 0
            r10 = 0
            r47 = r11
            r11 = 0
            r16 = 0
            r17 = 504(0x1f8, float:7.06E-43)
            r6 = r21
            r8 = r22
            r7 = r27
            r15 = r47
            U.C2403c.a(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r11 = r15
            r4 = 1
            r11.Y(r4)
        L564:
            z0.S0 r12 = r11.a0()
            if (r12 == 0) goto L587
            la.z r0 = new la.z
            r1 = r48
            r2 = r49
            r3 = r50
            r4 = r51
            r5 = r52
            r6 = r53
            r7 = r54
            r8 = r55
            r9 = r56
            r10 = r57
            r11 = r59
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.f85921d = r0
        L587:
            return
        L588:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
    }

    public static final void d(N8.d r10, com.apple.android.music.mediaapi.models.MediaEntity r11, java.util.Map<java.lang.String, java.lang.Boolean> r12, p506z0.InterfaceC6988n r13, int r14) {
            r0 = -1680496628(0xffffffff9bd5a80c, float:-3.5346492E-22)
            z0.q r7 = r13.i(r0)
            boolean r13 = r7.C(r10)
            if (r13 == 0) goto Lf
            r13 = 4
            goto L10
        Lf:
            r13 = 2
        L10:
            r13 = r13 | r14
            boolean r0 = r7.C(r11)
            if (r0 == 0) goto L1a
            r0 = 32
            goto L1c
        L1a:
            r0 = 16
        L1c:
            r13 = r13 | r0
            boolean r0 = r7.C(r12)
            if (r0 == 0) goto L26
            r0 = 256(0x100, float:3.59E-43)
            goto L28
        L26:
            r0 = 128(0x80, float:1.8E-43)
        L28:
            r13 = r13 | r0
            r0 = r13 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r0 != r1) goto L3e
            boolean r0 = r7.j()
            if (r0 != 0) goto L36
            goto L3e
        L36:
            r7.I()
            r5 = r10
            r10 = r11
            r3 = r12
            goto Lb2
        L3e:
            java.lang.String r0 = r11.getId()
            if (r0 != 0) goto L46
            java.lang.String r0 = ""
        L46:
            r2 = r0
            r0 = -730646147(0xffffffffd473397d, float:-4.1785662E12)
            r7.P(r0)
            boolean r0 = r7.C(r11)
            java.lang.Object r1 = r7.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != 0) goto L5b
            if (r1 != r3) goto L65
        L5b:
            F5.j r1 = new F5.j
            r0 = 9
            r1.<init>(r11, r0)
            r7.t(r1)
        L65:
            r0 = r1
            oi.a r0 = (p308oi.a) r0
            r8 = 0
            r7.Y(r8)
            r1 = -730643659(0xffffffffd4734335, float:-4.1792184E12)
            r7.P(r1)
            boolean r1 = r7.O(r2)
            boolean r4 = r7.C(r11)
            r1 = r1 | r4
            boolean r4 = r7.C(r12)
            r1 = r1 | r4
            boolean r4 = r7.C(r10)
            r1 = r1 | r4
            java.lang.Object r4 = r7.A()
            if (r1 != 0) goto L92
            if (r4 != r3) goto L8e
            goto L92
        L8e:
            r5 = r10
            r10 = r11
            r3 = r12
            goto La1
        L92:
            k8.o0 r1 = new k8.o0
            r6 = 1
            r5 = r10
            r3 = r11
            r4 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            r10 = r3
            r3 = r4
            r7.t(r1)
            r4 = r1
        La1:
            oi.a r4 = (p308oi.a) r4
            r7.Y(r8)
            r8 = r13 & 910(0x38e, float:1.275E-42)
            r9 = 32
            r6 = 0
            r1 = r5
            r5 = r4
            r4 = r0
            G.b.b(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r5 = r1
        Lb2:
            z0.S0 r11 = r7.a0()
            if (r11 == 0) goto Lbf
            la.A r12 = new la.A
            r12.<init>(r5, r10, r3, r14)
            r11.f85921d = r12
        Lbf:
            return
    }

    public static final void e(com.apple.android.music.mediaapi.models.MediaEntity r7, java.lang.String r8, java.lang.String r9, float r10, p506z0.InterfaceC6988n r11, int r12) {
            r0 = -789087148(0xffffffffd0f77c54, float:-3.3216963E10)
            z0.q r5 = r11.i(r0)
            boolean r11 = r5.C(r7)
            if (r11 == 0) goto Lf
            r11 = 4
            goto L10
        Lf:
            r11 = 2
        L10:
            r11 = r11 | r12
            boolean r0 = r5.O(r8)
            if (r0 == 0) goto L1a
            r0 = 32
            goto L1c
        L1a:
            r0 = 16
        L1c:
            r11 = r11 | r0
            boolean r0 = r5.O(r9)
            if (r0 == 0) goto L26
            r0 = 256(0x100, float:3.59E-43)
            goto L28
        L26:
            r0 = 128(0x80, float:1.8E-43)
        L28:
            r11 = r11 | r0
            boolean r0 = r5.d(r10)
            if (r0 == 0) goto L32
            r0 = 2048(0x800, float:2.87E-42)
            goto L34
        L32:
            r0 = 1024(0x400, float:1.435E-42)
        L34:
            r11 = r11 | r0
            r0 = r11 & 1171(0x493, float:1.641E-42)
            r1 = 1170(0x492, float:1.64E-42)
            if (r0 != r1) goto L4a
            boolean r0 = r5.j()
            if (r0 != 0) goto L42
            goto L4a
        L42:
            r5.I()
            r11 = r10
            r10 = r9
            r9 = r8
            r8 = r7
            goto L57
        L4a:
            r6 = r11 & 8190(0x1ffe, float:1.1477E-41)
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            p242la.C0.e(r1, r2, r3, r4, r5, r6)
            r8 = r1
            r9 = r2
            r10 = r3
            r11 = r4
        L57:
            z0.S0 r0 = r5.a0()
            if (r0 == 0) goto L64
            la.m r7 = new la.m
            r7.<init>(r8, r9, r10, r11, r12)
            r0.f85921d = r7
        L64:
            return
    }

    public static final void f(N8.d r16, java.lang.String r17, int r18, java.lang.String r19, p506z0.InterfaceC6988n r20, int r21) {
            r0 = r16
            r1 = r17
            r9 = r18
            r10 = r19
            r2 = 411036443(0x187feb1b, float:3.3076675E-24)
            r3 = r20
            z0.q r6 = r3.i(r2)
            boolean r2 = r6.C(r0)
            if (r2 == 0) goto L19
            r2 = 4
            goto L1a
        L19:
            r2 = 2
        L1a:
            r2 = r21 | r2
            boolean r3 = r6.O(r1)
            r4 = 32
            if (r3 == 0) goto L26
            r3 = r4
            goto L28
        L26:
            r3 = 16
        L28:
            r2 = r2 | r3
            boolean r3 = r6.e(r9)
            r5 = 256(0x100, float:3.59E-43)
            if (r3 == 0) goto L33
            r3 = r5
            goto L35
        L33:
            r3 = 128(0x80, float:1.8E-43)
        L35:
            r2 = r2 | r3
            boolean r3 = r6.O(r10)
            r7 = 2048(0x800, float:2.87E-42)
            if (r3 == 0) goto L40
            r3 = r7
            goto L42
        L40:
            r3 = 1024(0x400, float:1.435E-42)
        L42:
            r2 = r2 | r3
            r3 = r2 & 1171(0x493, float:1.641E-42)
            r8 = 1170(0x492, float:1.64E-42)
            if (r3 != r8) goto L55
            boolean r3 = r6.j()
            if (r3 != 0) goto L50
            goto L55
        L50:
            r6.I()
            goto Lc4
        L55:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r9)
            r8 = 556491177(0x212b61a9, float:5.8066306E-19)
            r6.P(r8)
            r8 = r2 & 896(0x380, float:1.256E-42)
            r11 = 0
            if (r8 != r5) goto L66
            r13 = 1
            goto L67
        L66:
            r13 = r11
        L67:
            r14 = r2 & 7168(0x1c00, float:1.0045E-41)
            if (r14 != r7) goto L6d
            r15 = 1
            goto L6e
        L6d:
            r15 = r11
        L6e:
            r13 = r13 | r15
            java.lang.Object r15 = r6.A()
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r13 != 0) goto L79
            if (r15 != r12) goto L81
        L79:
            la.t r15 = new la.t
            r15.<init>(r9, r10)
            r6.t(r15)
        L81:
            oi.a r15 = (p308oi.a) r15
            r6.Y(r11)
            r13 = 556493901(0x212b6c4d, float:5.808039E-19)
            r6.P(r13)
            r13 = r2 & 112(0x70, float:1.57E-43)
            if (r13 != r4) goto L92
            r4 = 1
            goto L93
        L92:
            r4 = r11
        L93:
            if (r8 != r5) goto L97
            r5 = 1
            goto L98
        L97:
            r5 = r11
        L98:
            r4 = r4 | r5
            if (r14 != r7) goto L9d
            r5 = 1
            goto L9e
        L9d:
            r5 = r11
        L9e:
            r4 = r4 | r5
            boolean r5 = r6.C(r0)
            r4 = r4 | r5
            java.lang.Object r5 = r6.A()
            if (r4 != 0) goto Lac
            if (r5 != r12) goto Lb4
        Lac:
            la.u r5 = new la.u
            r5.<init>(r9, r0, r1, r10)
            r6.t(r5)
        Lb4:
            r4 = r5
            oi.a r4 = (p308oi.a) r4
            r6.Y(r11)
            r7 = r2 & 1022(0x3fe, float:1.432E-42)
            r8 = 32
            r5 = 0
            r2 = r3
            r3 = r15
            G.b.b(r0, r1, r2, r3, r4, r5, r6, r7, r8)
        Lc4:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto Ld9
            la.v r0 = new la.v
            r1 = r16
            r2 = r17
            r5 = r21
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        Ld9:
            return
    }

    public static final void g(float r8, int r9, com.apple.android.music.mediaapi.models.MediaEntity r10, java.lang.String r11, p242la.i2 r12, p242la.m2 r13, p506z0.InterfaceC6988n r14) {
            r0 = 167280492(0x9f87f6c, float:5.9823655E-33)
            z0.q r7 = r14.i(r0)
            boolean r14 = r7.C(r10)
            if (r14 == 0) goto Lf
            r14 = 4
            goto L10
        Lf:
            r14 = 2
        L10:
            r14 = r14 | r9
            boolean r0 = r7.O(r13)
            if (r0 == 0) goto L1a
            r0 = 32
            goto L1c
        L1a:
            r0 = 16
        L1c:
            r14 = r14 | r0
            boolean r0 = r7.O(r11)
            if (r0 == 0) goto L26
            r0 = 256(0x100, float:3.59E-43)
            goto L28
        L26:
            r0 = 128(0x80, float:1.8E-43)
        L28:
            r14 = r14 | r0
            boolean r0 = r7.d(r8)
            if (r0 == 0) goto L32
            r0 = 16384(0x4000, float:2.2959E-41)
            goto L34
        L32:
            r0 = 8192(0x2000, float:1.148E-41)
        L34:
            r14 = r14 | r0
            r0 = r14 & 9363(0x2493, float:1.312E-41)
            r1 = 9362(0x2492, float:1.3119E-41)
            if (r0 != r1) goto L4b
            boolean r0 = r7.j()
            if (r0 != 0) goto L42
            goto L4b
        L42:
            r7.I()
            r1 = r8
            r14 = r13
            r13 = r12
            r12 = r11
            r11 = r10
            goto L66
        L4b:
            r0 = r14 & 126(0x7e, float:1.77E-43)
            r0 = r0 | 384(0x180, float:5.38E-43)
            int r1 = r14 << 3
            r1 = r1 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r1
            r1 = 57344(0xe000, float:8.0356E-41)
            r14 = r14 & r1
            r2 = r0 | r14
            r1 = r8
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            p242la.T0.g(r1, r2, r3, r4, r5, r6, r7)
            r11 = r3
            r12 = r4
            r13 = r5
            r14 = r6
        L66:
            z0.S0 r0 = r7.a0()
            if (r0 == 0) goto L75
            la.s r8 = new la.s
            r10 = r9
            r9 = r1
            r8.<init>(r9, r10, r11, r12, r13, r14)
            r0.f85921d = r8
        L75:
            return
    }

    public static final void h(com.apple.android.music.profiles2.ArtistViewModel r18, com.apple.android.music.mediaapi.models.MediaEntity r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, p308oi.a<kotlin.Unit> r23, p242la.C5328d r24, p506z0.InterfaceC6988n r25, int r26) {
            r1 = r18
            r2 = r19
            r0 = r24
            r3 = -2090157755(0xffffffff836ab945, float:-6.89791E-37)
            r4 = r25
            z0.q r12 = r4.i(r3)
            boolean r3 = r12.C(r1)
            if (r3 == 0) goto L17
            r3 = 4
            goto L18
        L17:
            r3 = 2
        L18:
            r3 = r26 | r3
            boolean r4 = r12.C(r2)
            if (r4 == 0) goto L23
            r4 = 32
            goto L25
        L23:
            r4 = 16
        L25:
            r3 = r3 | r4
            r4 = r20
            boolean r5 = r12.O(r4)
            if (r5 == 0) goto L31
            r5 = 256(0x100, float:3.59E-43)
            goto L33
        L31:
            r5 = 128(0x80, float:1.8E-43)
        L33:
            r3 = r3 | r5
            r5 = r21
            boolean r6 = r12.O(r5)
            if (r6 == 0) goto L3f
            r6 = 2048(0x800, float:2.87E-42)
            goto L41
        L3f:
            r6 = 1024(0x400, float:1.435E-42)
        L41:
            r3 = r3 | r6
            r7 = r22
            boolean r6 = r12.O(r7)
            if (r6 == 0) goto L4d
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L4f
        L4d:
            r6 = 8192(0x2000, float:1.148E-41)
        L4f:
            r3 = r3 | r6
            r11 = r23
            boolean r6 = r12.C(r11)
            if (r6 == 0) goto L5b
            r6 = 131072(0x20000, float:1.83671E-40)
            goto L5d
        L5b:
            r6 = 65536(0x10000, float:9.1835E-41)
        L5d:
            r3 = r3 | r6
            boolean r6 = r12.O(r0)
            r8 = 1048576(0x100000, float:1.469368E-39)
            if (r6 == 0) goto L68
            r6 = r8
            goto L6a
        L68:
            r6 = 524288(0x80000, float:7.34684E-40)
        L6a:
            r3 = r3 | r6
            r6 = 599187(0x92493, float:8.3964E-40)
            r6 = r6 & r3
            r9 = 599186(0x92492, float:8.39638E-40)
            if (r6 != r9) goto L80
            boolean r6 = r12.j()
            if (r6 != 0) goto L7b
            goto L80
        L7b:
            r12.I()
            goto L12f
        L80:
            z0.t0 r6 = m(r1, r12)
            r9 = r6
            boolean r6 = Rb.I.d(r12)
            java.lang.Object r9 = r9.getValue()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            r10 = -352120749(0xffffffffeb031053, float:-1.5844637E26)
            r12.P(r10)
            r10 = 3670016(0x380000, float:5.142788E-39)
            r10 = r10 & r3
            r13 = 0
            if (r10 != r8) goto La1
            r15 = 1
            goto La2
        La1:
            r15 = r13
        La2:
            boolean r16 = r12.C(r2)
            r15 = r15 | r16
            java.lang.Object r14 = r12.A()
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r15 != 0) goto Lb2
            if (r14 != r8) goto Lbb
        Lb2:
            Wb.k r14 = new Wb.k
            r15 = 1
            r14.<init>(r0, r15, r2)
            r12.t(r14)
        Lbb:
            oi.a r14 = (p308oi.a) r14
            r12.Y(r13)
            r15 = -352118797(0xffffffffeb0317f3, float:-1.5848238E26)
            r12.P(r15)
            r15 = 1048576(0x100000, float:1.469368E-39)
            if (r10 != r15) goto Lcc
            r15 = 1
            goto Lcd
        Lcc:
            r15 = r13
        Lcd:
            boolean r17 = r12.C(r2)
            r15 = r15 | r17
            java.lang.Object r13 = r12.A()
            if (r15 != 0) goto Ldb
            if (r13 != r8) goto Le4
        Ldb:
            com.apple.android.music.common.fragment.x r13 = new com.apple.android.music.common.fragment.x
            r15 = 1
            r13.<init>(r0, r15, r2)
            r12.t(r13)
        Le4:
            oi.a r13 = (p308oi.a) r13
            r15 = 0
            r12.Y(r15)
            r15 = -352116713(0xffffffffeb032017, float:-1.5852082E26)
            r12.P(r15)
            r15 = 1048576(0x100000, float:1.469368E-39)
            if (r10 != r15) goto Lf6
            r10 = 1
            goto Lf7
        Lf6:
            r10 = 0
        Lf7:
            boolean r15 = r12.C(r2)
            r10 = r10 | r15
            java.lang.Object r15 = r12.A()
            if (r10 != 0) goto L104
            if (r15 != r8) goto L10d
        L104:
            G5.k r15 = new G5.k
            r8 = 7
            r15.<init>(r0, r8, r2)
            r12.t(r15)
        L10d:
            r10 = r15
            oi.a r10 = (p308oi.a) r10
            r15 = 0
            r12.Y(r15)
            int r8 = r3 >> 3
            r8 = r8 & 1022(0x3fe, float:1.432E-42)
            r15 = 458752(0x70000, float:6.42848E-40)
            int r16 = r3 << 3
            r15 = r16 & r15
            r8 = r8 | r15
            int r3 = r3 << 12
            r15 = 1879048192(0x70000000, float:1.5845633E29)
            r3 = r3 & r15
            r3 = r3 | r8
            r8 = r13
            r13 = r3
            r3 = r4
            r4 = r5
            r5 = r9
            r9 = r8
            r8 = r14
            p242la.T0.e(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
        L12f:
            z0.S0 r9 = r12.a0()
            if (r9 == 0) goto L14a
            la.f r0 = new la.f
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r22
            r6 = r23
            r7 = r24
            r8 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L14a:
            return
    }

    public static final boolean i(com.apple.android.music.mediaapi.models.internals.Relationship r4) {
            r0 = 0
            if (r4 == 0) goto L1a
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            if (r4 == 0) goto L1a
            int r1 = r4.length
            r2 = r0
        Lb:
            if (r2 >= r1) goto L1a
            r3 = r4[r2]
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
            if (r3 == 0) goto L17
            r4 = 1
            return r4
        L17:
            int r2 = r2 + 1
            goto Lb
        L1a:
            return r0
    }

    public static final int j(int r1, int r2, java.lang.String r3, int r4) {
            int r0 = r3.hashCode()
            switch(r0) {
                case -1814238446: goto L25;
                case -1252115376: goto L1c;
                case -314540472: goto L12;
                case 1676075749: goto L8;
                default: goto L7;
            }
        L7:
            goto L2d
        L8:
            java.lang.String r1 = "ESSENTIALS"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L11
            goto L2d
        L11:
            return r4
        L12:
            java.lang.String r2 = "MORE_TO_HEAR"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L1b
            goto L2d
        L1b:
            return r1
        L1c:
            java.lang.String r1 = "nearby-upcoming-concerts"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L2f
            goto L2d
        L25:
            java.lang.String r1 = "ALL_UPCOMING_CONCERTS"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L2f
        L2d:
            r1 = 1
            return r1
        L2f:
            return r2
    }

    public static final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> k(com.apple.android.music.mediaapi.models.internals.Relationship r5) {
            if (r5 == 0) goto L20
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getEntities()
            if (r5 == 0) goto L20
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r5.length
            r2 = 0
        Lf:
            if (r2 >= r1) goto L1f
            r3 = r5[r2]
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r3.getAttributes()
            if (r4 == 0) goto L1c
            r0.add(r3)
        L1c:
            int r2 = r2 + 1
            goto Lf
        L1f:
            return r0
        L20:
            bi.x r5 = p042bi.x.f36258a
            return r5
    }

    public static final boolean l(com.apple.android.music.mediaapi.models.internals.Relationship r0, java.lang.String r1, int r2, int r3) {
            boolean r0 = p242la.C5335f0.A(r0)
            if (r0 != 0) goto Ld
            if (r1 != 0) goto Ld
            if (r3 <= r2) goto Lb
            goto Ld
        Lb:
            r0 = 0
            return r0
        Ld:
            r0 = 1
            return r0
    }

    public static final p506z0.InterfaceC7000t0 m(com.apple.android.music.profiles2.ArtistViewModel r1, p506z0.InterfaceC6988n r2) {
            java.lang.String r0 = "vm"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 1379397734(0x5237f066, float:1.9750306E11)
            r2.P(r0)
            Qj.x0 r1 = r1.isArtistFavoriteFlow()
            z0.t0 r1 = p333q3.b.c(r1, r2)
            r2.J()
            return r1
    }

    public static final java.lang.String n(int r1) {
            java.lang.String r0 = "featured/TOP_SONGS#"
            java.lang.String r1 = F9.c.a(r1, r0)
            return r1
    }
}
