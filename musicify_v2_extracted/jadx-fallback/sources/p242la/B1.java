package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B1 {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistSpotlightKt$rememberSpotlightActionState$1$1", f = "ArtistSpotlight.kt", l = {177}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Sb.C2214i5 f63487b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Integer> f63488c;

        /* JADX INFO: renamed from: la.B1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0753a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Integer> f63489a;

            public C0753a(p506z0.InterfaceC7000t0<java.lang.Integer> r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f63489a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    java.lang.Number r1 = (java.lang.Number) r1
                    int r1 = r1.intValue()
                    r2 = 100
                    if (r1 == r2) goto L16
                    r2 = 4
                    if (r1 == r2) goto L16
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                    z0.t0<java.lang.Integer> r0 = r0.f63489a
                    r0.setValue(r1)
                L16:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public a(Sb.C2214i5 r1, p506z0.InterfaceC7000t0<java.lang.Integer> r2, kotlin.coroutines.Continuation<? super la.B1.a> r3) {
                r0 = this;
                r0.f63487b = r1
                r0.f63488c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                la.B1$a r2 = new la.B1$a
                Sb.i5 r0 = r1.f63487b
                z0.t0<java.lang.Integer> r1 = r1.f63488c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                la.B1$a r0 = (la.B1.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f63486a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L35
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                G5.d r5 = new G5.d
                Sb.i5 r1 = r4.f63487b
                r3 = 8
                r5.<init>(r1, r3)
                Qj.m0 r5 = C4.f.l(r5)
                la.B1$a$a r1 = new la.B1$a$a
                z0.t0<java.lang.Integer> r3 = r4.f63488c
                r1.<init>(r3)
                r4.f63486a = r2
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L35
                return r0
            L35:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public static final void a(p242la.M1 r20, p268mh.C5525w r21, p506z0.InterfaceC6988n r22, int r23) {
            r0 = r20
            r3 = r21
            r10 = r23
            java.lang.String r1 = "spotlightCallbacks"
            kotlin.jvm.internal.l.g(r0, r1)
            r1 = 1232132356(0x4970d904, float:986512.25)
            r2 = r22
            z0.q r8 = r2.i(r1)
            boolean r1 = r8.O(r0)
            r2 = 4
            if (r1 == 0) goto L1d
            r1 = r2
            goto L1e
        L1d:
            r1 = 2
        L1e:
            r1 = r1 | r10
            boolean r4 = r8.O(r3)
            if (r4 == 0) goto L28
            r4 = 32
            goto L2a
        L28:
            r4 = 16
        L2a:
            r1 = r1 | r4
            r4 = r1 & 19
            r5 = 18
            if (r4 != r5) goto L3d
            boolean r4 = r8.j()
            if (r4 != 0) goto L38
            goto L3d
        L38:
            r8.I()
            goto L126
        L3d:
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = r0.f63644a
            if (r4 == 0) goto L46
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            goto L47
        L46:
            r4 = 0
        L47:
            if (r4 == 0) goto L135
            java.lang.Object r5 = p042bi.n.S(r4)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            if (r5 != 0) goto L53
            goto L135
        L53:
            z0.E1 r6 = p312p1.C5675o0.l
            java.lang.Object r6 = r8.y(r6)
            d1.a r6 = (p069d1.a) r6
            r7 = -576223258(0xffffffffdda787e6, float:-1.5089838E18)
            r8.P(r7)
            boolean r7 = r8.O(r4)
            java.lang.Object r9 = r8.A()
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != 0) goto L6f
            if (r9 != r11) goto L76
        L6f:
            java.util.List r9 = p042bi.n.m0(r4)
            r8.t(r9)
        L76:
            java.util.List r9 = (java.util.List) r9
            r12 = 0
            r8.Y(r12)
            O0.i$a r13 = O0.i.a.f14365a
            r4 = -576208891(0xffffffffdda7c005, float:-1.5109584E18)
            r8.P(r4)
            java.lang.Object r4 = r8.A()
            if (r4 != r11) goto L8e
            Q.l r4 = J3.C1344j.c(r8)
        L8e:
            r14 = r4
            Q.k r14 = (Q.k) r14
            r8.Y(r12)
            r4 = -576215102(0xffffffffdda7a7c2, float:-1.5101047E18)
            r8.P(r4)
            boolean r4 = r8.C(r6)
            r7 = r1 & 14
            if (r7 != r2) goto La5
            r16 = 1
            goto La7
        La5:
            r16 = r12
        La7:
            r4 = r4 | r16
            boolean r16 = r8.C(r9)
            r4 = r4 | r16
            java.lang.Object r15 = r8.A()
            if (r4 != 0) goto Lb7
            if (r15 != r11) goto Lc0
        Lb7:
            b0.P1 r15 = new b0.P1
            r4 = 3
            r15.<init>(r6, r0, r9, r4)
            r8.t(r15)
        Lc0:
            r17 = r15
            oi.a r17 = (p308oi.a) r17
            r8.Y(r12)
            r4 = -576219076(0xffffffffdda7983c, float:-1.5095585E18)
            r8.P(r4)
            if (r7 != r2) goto Ld1
            r15 = 1
            goto Ld2
        Ld1:
            r15 = r12
        Ld2:
            boolean r2 = r8.C(r9)
            r2 = r2 | r15
            java.lang.Object r4 = r8.A()
            if (r2 != 0) goto Ldf
            if (r4 != r11) goto Le8
        Ldf:
            Sb.X r4 = new Sb.X
            r2 = 3
            r4.<init>(r0, r2, r9)
            r8.t(r4)
        Le8:
            r18 = r4
            oi.a r18 = (p308oi.a) r18
            r8.Y(r12)
            r15 = 0
            r16 = 0
            r19 = 444(0x1bc, float:6.22E-43)
            O0.i r2 = K.U.d(r13, r14, r15, r16, r17, r18, r19)
            boolean r4 = r5 instanceof com.apple.android.music.mediaapi.models.Concert
            if (r4 == 0) goto L10d
            r1 = -682488449(0xffffffffd7520d7f, float:-2.309554E14)
            r8.P(r1)
            com.apple.android.music.mediaapi.models.Concert r5 = (com.apple.android.music.mediaapi.models.Concert) r5
            java.lang.String r1 = r0.f63645b
            b(r5, r2, r1, r8, r12)
            r8.Y(r12)
            goto L126
        L10d:
            r4 = -682375299(0xffffffffd753c77d, float:-2.3285375E14)
            r8.P(r4)
            int r1 = r1 << 3
            r9 = r1 & 896(0x380, float:1.256E-42)
            r1 = r5
            Rb.A r5 = r0.f63646c
            R4.i r6 = r0.f63649f
            G5.f r7 = r0.f63650g
            java.lang.String r4 = r0.f63645b
            c(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r8.Y(r12)
        L126:
            z0.S0 r1 = r8.a0()
            if (r1 == 0) goto L143
            Sb.a2 r2 = new Sb.a2
            r4 = 3
            r2.<init>(r10, r4, r0, r3)
            r1.f85921d = r2
            return
        L135:
            z0.S0 r1 = r8.a0()
            if (r1 == 0) goto L143
            Z2.k r2 = new Z2.k
            r4 = 2
            r2.<init>(r10, r4, r0, r3)
            r1.f85921d = r2
        L143:
            return
    }

    public static final void b(com.apple.android.music.mediaapi.models.Concert r16, O0.i r17, java.lang.String r18, p506z0.InterfaceC6988n r19, int r20) {
            r1 = r16
            r0 = r17
            r3 = r18
            r4 = r20
            r2 = 111065139(0x69eb833, float:5.970365E-35)
            r5 = r19
            z0.q r12 = r5.i(r2)
            boolean r2 = r12.C(r1)
            if (r2 == 0) goto L19
            r2 = 4
            goto L1a
        L19:
            r2 = 2
        L1a:
            r2 = r2 | r4
            boolean r5 = r12.O(r0)
            if (r5 == 0) goto L24
            r5 = 32
            goto L26
        L24:
            r5 = 16
        L26:
            r2 = r2 | r5
            boolean r5 = r12.O(r3)
            if (r5 == 0) goto L30
            r5 = 256(0x100, float:3.59E-43)
            goto L32
        L30:
            r5 = 128(0x80, float:1.8E-43)
        L32:
            r2 = r2 | r5
            r5 = r2 & 147(0x93, float:2.06E-43)
            r6 = 146(0x92, float:2.05E-43)
            if (r5 != r6) goto L47
            boolean r5 = r12.j()
            if (r5 != 0) goto L40
            goto L47
        L40:
            r12.I()
            r14 = r1
            r15 = r4
            goto Le2
        L47:
            java.time.LocalDateTime r5 = r1.getStartLocalDateTime()
            if (r5 != 0) goto L5b
            z0.S0 r2 = r12.a0()
            if (r2 == 0) goto Lef
            la.y1 r5 = new la.y1
            r5.<init>(r1, r0, r3, r4)
            r2.f85921d = r5
            return
        L5b:
            java.time.ZoneId r6 = r1.getZoneId()
            if (r6 != 0) goto L72
            z0.S0 r6 = r12.a0()
            if (r6 == 0) goto Lef
            Ua.V r0 = new Ua.V
            r5 = 1
            r2 = r17
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
            return
        L72:
            r14 = r1
            r15 = r4
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r14.getVenue()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r14.getArtist()
            r3 = 0
            if (r1 == 0) goto L94
            java.lang.String r4 = r1.getArtworkBGColor()
            if (r4 == 0) goto L94
            int r4 = com.apple.android.music.utils.F.o(r4)
            long r7 = F3.m.c(r4)
            V0.y r4 = new V0.y
            r4.<init>(r7)
            r7 = r4
            goto L95
        L94:
            r7 = r3
        L95:
            java.time.ZonedDateTime r4 = r5.atZone(r6)
            java.time.Instant r4 = r4.toInstant()
            java.util.Date r4 = java.util.Date.from(r4)
            r8 = r2
            java.lang.String r2 = com.google.android.gms.internal.measurement.C4609h0.f(r14)
            if (r0 == 0) goto Lad
            java.lang.String r0 = r0.getTitle()
            goto Lae
        Lad:
            r0 = r3
        Lae:
            z0.E1 r9 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r9 = r12.y(r9)
            android.content.Context r9 = (android.content.Context) r9
            kotlin.jvm.internal.l.d(r4)
            java.lang.String r4 = com.apple.android.music.utils.J.t(r9, r4, r6)
            if (r1 == 0) goto Lc3
            java.lang.String r3 = r1.getImageUrl()
        Lc3:
            r6 = r3
            if (r1 == 0) goto Lcb
            float r1 = r1.getImageAspectRatio()
            goto Lcd
        Lcb:
            r1 = 1065353216(0x3f800000, float:1.0)
        Lcd:
            a0.g r9 = p003a0.h.f28635a
            int r11 = com.apple.android.music.utils.C4170q0.c(r14)
            int r3 = r8 >> 3
            r13 = r3 & 126(0x7e, float:1.77E-43)
            r10 = 0
            r3 = r0
            r8 = r1
            r0 = r17
            r1 = r18
            p221k8.V1.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r3 = r1
        Le2:
            z0.S0 r1 = r12.a0()
            if (r1 == 0) goto Lef
            la.z1 r2 = new la.z1
            r2.<init>(r14, r0, r3, r15)
            r1.f85921d = r2
        Lef:
            return
    }

    public static final void c(com.apple.android.music.mediaapi.models.MediaEntity r17, O0.i r18, p268mh.C5525w r19, java.lang.String r20, Rb.A r21, R4.i r22, G5.f r23, p506z0.InterfaceC6988n r24, int r25) {
            r0 = r17
            r10 = r20
            r11 = r21
            r12 = r22
            r13 = r25
            r1 = -2036795013(0xffffffff8698f97b, float:-5.7542624E-35)
            r2 = r24
            z0.q r8 = r2.i(r1)
            r1 = r13 & 6
            if (r1 != 0) goto L22
            boolean r1 = r8.C(r0)
            if (r1 == 0) goto L1f
            r1 = 4
            goto L20
        L1f:
            r1 = 2
        L20:
            r1 = r1 | r13
            goto L23
        L22:
            r1 = r13
        L23:
            r2 = r13 & 48
            if (r2 != 0) goto L36
            r2 = r18
            boolean r3 = r8.O(r2)
            if (r3 == 0) goto L32
            r3 = 32
            goto L34
        L32:
            r3 = 16
        L34:
            r1 = r1 | r3
            goto L38
        L36:
            r2 = r18
        L38:
            r3 = r13 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L4b
            r3 = r19
            boolean r4 = r8.O(r3)
            if (r4 == 0) goto L47
            r4 = 256(0x100, float:3.59E-43)
            goto L49
        L47:
            r4 = 128(0x80, float:1.8E-43)
        L49:
            r1 = r1 | r4
            goto L4d
        L4b:
            r3 = r19
        L4d:
            r4 = r13 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L5d
            boolean r4 = r8.O(r10)
            if (r4 == 0) goto L5a
            r4 = 2048(0x800, float:2.87E-42)
            goto L5c
        L5a:
            r4 = 1024(0x400, float:1.435E-42)
        L5c:
            r1 = r1 | r4
        L5d:
            r4 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r4 != 0) goto L6d
            boolean r4 = r8.O(r11)
            if (r4 == 0) goto L6a
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L6c
        L6a:
            r4 = 8192(0x2000, float:1.148E-41)
        L6c:
            r1 = r1 | r4
        L6d:
            r4 = 196608(0x30000, float:2.75506E-40)
            r4 = r4 & r13
            r5 = 131072(0x20000, float:1.83671E-40)
            if (r4 != 0) goto L7f
            boolean r4 = r8.C(r12)
            if (r4 == 0) goto L7c
            r4 = r5
            goto L7e
        L7c:
            r4 = 65536(0x10000, float:9.1835E-41)
        L7e:
            r1 = r1 | r4
        L7f:
            r4 = 1572864(0x180000, float:2.204052E-39)
            r4 = r4 & r13
            r7 = r23
            if (r4 != 0) goto L92
            boolean r4 = r8.C(r7)
            if (r4 == 0) goto L8f
            r4 = 1048576(0x100000, float:1.469368E-39)
            goto L91
        L8f:
            r4 = 524288(0x80000, float:7.34684E-40)
        L91:
            r1 = r1 | r4
        L92:
            r4 = 599187(0x92493, float:8.3964E-40)
            r4 = r4 & r1
            r6 = 599186(0x92492, float:8.39638E-40)
            if (r4 != r6) goto La6
            boolean r4 = r8.j()
            if (r4 != 0) goto La2
            goto La6
        La2:
            r8.I()
            goto L101
        La6:
            z0.E1 r4 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r4 = r8.y(r4)
            android.content.Context r4 = (android.content.Context) r4
            r6 = r1 & 14
            Sb.i5 r6 = g(r0, r8, r6)
            boolean r9 = Rb.I.a(r8)
            java.lang.String r9 = d(r4, r0, r10, r11, r9)
            java.lang.String r4 = e(r4, r0, r11)
            r14 = 1835713008(0x6d6ac1f0, float:4.5408718E27)
            r8.P(r14)
            r14 = 458752(0x70000, float:6.42848E-40)
            r14 = r14 & r1
            r15 = 0
            if (r14 != r5) goto Lce
            r5 = 1
            goto Lcf
        Lce:
            r5 = r15
        Lcf:
            java.lang.Object r14 = r8.A()
            if (r5 != 0) goto Ld9
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r14 != r5) goto Le2
        Ld9:
            Sb.j0 r14 = new Sb.j0
            r5 = 7
            r14.<init>(r12, r5)
            r8.t(r14)
        Le2:
            oi.l r14 = (p308oi.l) r14
            r8.Y(r15)
            r5 = r1 & 126(0x7e, float:1.77E-43)
            int r15 = r1 << 12
            r16 = 3670016(0x380000, float:5.142788E-39)
            r15 = r15 & r16
            r5 = r5 | r15
            r15 = 234881024(0xe000000, float:1.5777218E-30)
            int r1 = r1 << 6
            r1 = r1 & r15
            r1 = r1 | r5
            r5 = r9
            r9 = r1
            r1 = r2
            r2 = r5
            r5 = r3
            r3 = r4
            r4 = r6
            r6 = r14
            Vb.C2576h.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
        L101:
            z0.S0 r9 = r8.a0()
            if (r9 == 0) goto L11a
            la.A1 r0 = new la.A1
            r1 = r17
            r2 = r18
            r3 = r19
            r7 = r23
            r4 = r10
            r5 = r11
            r6 = r12
            r8 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L11a:
            return
    }

    public static final java.lang.String d(android.content.Context r4, com.apple.android.music.mediaapi.models.MediaEntity r5, java.lang.String r6, Rb.A r7, boolean r8) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "shelf"
            kotlin.jvm.internal.l.g(r7, r0)
            boolean r0 = r5 instanceof com.apple.android.music.mediaapi.models.Album
            if (r0 == 0) goto L43
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r7 = r7.f16964b
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "albums"
            java.lang.Object r1 = r7.get(r0)
            java.util.List r1 = (java.util.List) r1
            r2 = 1
            if (r1 == 0) goto L29
            java.lang.String r3 = "artist-notes"
            boolean r1 = r1.contains(r3)
            if (r1 != r2) goto L29
            goto L39
        L29:
            java.lang.Object r7 = r7.get(r0)
            java.util.List r7 = (java.util.List) r7
            if (r7 == 0) goto L3c
            java.lang.String r0 = "short-editorial-notes"
            boolean r7 = r7.contains(r0)
            if (r7 != r2) goto L3c
        L39:
            if (r8 == 0) goto L8c
            goto L8a
        L3c:
            ai.t r6 = p223ka.d.f62653a
            java.lang.String r4 = ka.d.a.e(r4, r5)
            return r4
        L43:
            boolean r7 = r5 instanceof com.apple.android.music.mediaapi.models.UploadedVideo
            if (r7 == 0) goto L6a
            java.util.Map r4 = r5.getRelationships()
            if (r4 == 0) goto L8a
            java.lang.String r5 = "curator"
            java.lang.Object r4 = r4.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            if (r4 == 0) goto L8a
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            if (r4 == 0) goto L8a
            java.lang.Object r4 = p042bi.n.S(r4)
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            if (r4 == 0) goto L8a
            java.lang.String r4 = r4.getTitle()
            return r4
        L6a:
            boolean r7 = r5 instanceof com.apple.android.music.mediaapi.models.MusicVideo
            if (r7 == 0) goto L75
            ai.t r6 = p223ka.d.f62653a
            java.lang.String r4 = ka.d.a.e(r4, r5)
            return r4
        L75:
            boolean r4 = r5 instanceof com.apple.android.music.mediaapi.models.RadioStation
            if (r4 == 0) goto L8c
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r5.getAttributes()
            if (r4 == 0) goto L8a
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r4 = r4.getEditorialNotes()
            if (r4 == 0) goto L8a
            java.lang.String r4 = r4.getStandard()
            return r4
        L8a:
            r4 = 0
            return r4
        L8c:
            return r6
    }

    public static final java.lang.String e(android.content.Context r5, com.apple.android.music.mediaapi.models.MediaEntity r6, Rb.A r7) {
            java.lang.String r0 = "shelf"
            kotlin.jvm.internal.l.g(r7, r0)
            boolean r0 = r6 instanceof com.apple.android.music.mediaapi.models.Album
            r1 = 0
            if (r0 == 0) goto L79
            java.lang.String r0 = "<this>"
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r7 = r7.f16964b
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "albums"
            java.lang.Object r2 = r7.get(r0)
            java.util.List r2 = (java.util.List) r2
            r3 = 1
            if (r2 == 0) goto L2f
            java.lang.String r4 = "artist-notes"
            boolean r2 = r2.contains(r4)
            if (r2 != r3) goto L2f
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r6.getAttributes()
            if (r5 == 0) goto Lf8
            java.lang.String r5 = r5.getArtistName()
            return r5
        L2f:
            java.lang.Object r7 = r7.get(r0)
            java.util.List r7 = (java.util.List) r7
            if (r7 == 0) goto L50
            java.lang.String r0 = "short-editorial-notes"
            boolean r7 = r7.contains(r0)
            if (r7 != r3) goto L50
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r6.getAttributes()
            if (r5 == 0) goto Lf8
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r5 = r5.getEditorialNotes()
            if (r5 == 0) goto Lf8
            java.lang.String r5 = r5.getShort()
            return r5
        L50:
            com.apple.android.music.mediaapi.models.Album r6 = (com.apple.android.music.mediaapi.models.Album) r6
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r6.getAttributes()
            if (r7 == 0) goto L72
            java.lang.Integer r7 = r7.getAvailableTrackCount()
            if (r7 == 0) goto L72
            int r6 = r7.intValue()
            android.content.res.Resources r5 = r5.getResources()
            r0 = 2131886129(0x7f120031, float:1.9406828E38)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r5 = r5.getQuantityString(r0, r6, r7)
            return r5
        L72:
            ai.t r7 = p223ka.d.f62653a
            java.lang.String r5 = ka.d.a.i(r5, r6)
            return r5
        L79:
            boolean r7 = r6 instanceof com.apple.android.music.mediaapi.models.UploadedVideo
            if (r7 == 0) goto L8c
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r6.getAttributes()
            if (r5 == 0) goto L87
            java.lang.Long r1 = r5.getDurationInMilliseconds()
        L87:
            java.lang.String r5 = f(r1)
            return r5
        L8c:
            boolean r7 = r6 instanceof com.apple.android.music.mediaapi.models.MusicVideo
            if (r7 == 0) goto L9f
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r6.getAttributes()
            if (r5 == 0) goto L9a
            java.lang.Long r1 = r5.getDurationInMillis()
        L9a:
            java.lang.String r5 = f(r1)
            return r5
        L9f:
            boolean r7 = r6 instanceof com.apple.android.music.mediaapi.models.RadioStation
            if (r7 == 0) goto Ld9
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r6.getAttributes()
            if (r7 == 0) goto Lc0
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r7 = r7.getEditorialNotes()
            if (r7 == 0) goto Lc0
            java.lang.String r7 = r7.getShort()
            if (r7 == 0) goto Lc0
            boolean r0 = Gj.A.Q(r7)
            if (r0 != 0) goto Lbc
            r1 = r7
        Lbc:
            if (r1 != 0) goto Lbf
            goto Lc0
        Lbf:
            return r1
        Lc0:
            com.apple.android.music.mediaapi.models.RadioStation r6 = (com.apple.android.music.mediaapi.models.RadioStation) r6
            boolean r6 = r6.isVideo()
            if (r6 == 0) goto Lcc
            r6 = 2132019920(0x7f140ad0, float:1.9678189E38)
            goto Lcf
        Lcc:
            r6 = 2132019290(0x7f14085a, float:1.967691E38)
        Lcf:
            java.lang.String r5 = r5.getString(r6)
            java.lang.String r6 = "getString(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            return r5
        Ld9:
            boolean r5 = r6 instanceof com.apple.android.music.mediaapi.models.AppleCurator
            if (r5 != 0) goto Le7
            boolean r5 = r6 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r5 == 0) goto Le2
            goto Le7
        Le2:
            java.lang.String r5 = r6.getSubtitle()
            return r5
        Le7:
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r6.getAttributes()
            if (r5 == 0) goto Lf8
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r5 = r5.getEditorialNotes()
            if (r5 == 0) goto Lf8
            java.lang.String r5 = r5.getShort()
            return r5
        Lf8:
            return r1
    }

    public static final java.lang.String f(java.lang.Long r4) {
            if (r4 == 0) goto L15
            long r0 = r4.longValue()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r2 = 1000(0x3e8, float:1.401E-42)
            long r2 = (long) r2
            long r0 = r0 / r2
            int r0 = (int) r0
            java.lang.String r4 = Bj.a.d(r0, r4)
            return r4
        L15:
            r4 = 0
            return r4
    }

    public static final Sb.C2214i5 g(com.apple.android.music.mediaapi.models.MediaEntity r7, p506z0.InterfaceC6988n r8, int r9) {
            r0 = -125480435(0xfffffffff885520d, float:-2.163249E34)
            r8.P(r0)
            boolean r0 = r7 instanceof com.apple.android.music.mediaapi.models.Playlist
            r1 = 0
            if (r0 != 0) goto L1c
            boolean r0 = r7 instanceof com.apple.android.music.mediaapi.models.Album
            if (r0 != 0) goto L1c
            boolean r0 = r7 instanceof com.apple.android.music.mediaapi.models.MusicVideo
            if (r0 != 0) goto L1c
            boolean r0 = r7 instanceof com.apple.android.music.mediaapi.models.Movie
            if (r0 == 0) goto L18
            goto L1c
        L18:
            r8.J()
            return r1
        L1c:
            java.lang.String r0 = r7.getId()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r2 = 314343713(0x12bc8121, float:1.1896301E-27)
            r8.P(r2)
            java.lang.Object r2 = r8.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r3) goto L3b
            b9.o r2 = new b9.o
            r4 = 3
            r2.<init>(r4)
            r8.t(r2)
        L3b:
            oi.a r2 = (p308oi.a) r2
            r8.J()
            r4 = 48
            java.lang.Object r0 = L0.d.d(r0, r2, r8, r4)
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            r2 = 314359491(0x12bcbec3, float:1.1911494E-27)
            r8.P(r2)
            java.lang.Object r2 = r8.A()
            if (r2 != r3) goto L7e
            M0.g r2 = M0.g.a.a()
            if (r2 == 0) goto L5f
            oi.l r4 = r2.e()
            goto L60
        L5f:
            r4 = r1
        L60:
            M0.g r5 = M0.g.a.b(r2)
            java.lang.Object r6 = r0.getValue()     // Catch: java.lang.Throwable -> L79
            java.lang.Number r6 = (java.lang.Number) r6     // Catch: java.lang.Throwable -> L79
            int r6 = r6.intValue()     // Catch: java.lang.Throwable -> L79
            M0.g.a.d(r2, r5, r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            r8.t(r2)
            goto L7e
        L79:
            r7 = move-exception
            M0.g.a.d(r2, r5, r4)
            throw r7
        L7e:
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r8.J()
            r9 = r9 & 14
            r9 = r9 | 432(0x1b0, float:6.05E-43)
            r4 = 0
            Sb.i5 r9 = p423ue.a.l(r7, r2, r8, r9, r4)
            java.lang.String r7 = r7.getId()
            r2 = 314380788(0x12bd11f4, float:1.1932003E-27)
            r8.P(r2)
            boolean r2 = r8.O(r9)
            boolean r4 = r8.O(r0)
            r2 = r2 | r4
            java.lang.Object r4 = r8.A()
            if (r2 != 0) goto Lab
            if (r4 != r3) goto Lb3
        Lab:
            la.B1$a r4 = new la.B1$a
            r4.<init>(r9, r0, r1)
            r8.t(r4)
        Lb3:
            oi.p r4 = (p308oi.p) r4
            r8.J()
            p506z0.V.f(r9, r7, r4, r8)
            r8.J()
            return r9
    }
}
