package Zb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class f implements Zb.g {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.lockupfactory.BaseLockupFactory$Lockup$4", f = "BaseLockupFactory.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f28274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f28275b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Zb.f f28276c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<java.lang.String> f28277d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<java.lang.String> f28278e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f28279f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ N8.d f28280g;

        public a(java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, Zb.f r3, kotlin.jvm.internal.F<java.lang.String> r4, kotlin.jvm.internal.F<java.lang.String> r5, int r6, N8.d r7, kotlin.coroutines.Continuation<? super Zb.f.a> r8) {
                r0 = this;
                r0.f28274a = r1
                r0.f28275b = r2
                r0.f28276c = r3
                r0.f28277d = r4
                r0.f28278e = r5
                r0.f28279f = r6
                r0.f28280g = r7
                r1 = 2
                r0.<init>(r1, r8)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
                r9 = this;
                Zb.f$a r0 = new Zb.f$a
                int r6 = r9.f28279f
                N8.d r7 = r9.f28280g
                java.lang.String r1 = r9.f28274a
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r9.f28275b
                Zb.f r3 = r9.f28276c
                kotlin.jvm.internal.F<java.lang.String> r4 = r9.f28277d
                kotlin.jvm.internal.F<java.lang.String> r5 = r9.f28278e
                r8 = r11
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Zb.f$a r0 = (Zb.f.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r15)
                com.apple.android.music.mediaapi.models.MediaEntity r15 = r14.f28275b
                java.lang.String r0 = r15.getId()
                Zb.f r1 = r14.f28276c
                r1.getClass()
                java.lang.String r2 = Zb.f.c(r15)
                int r3 = r15.getContentType()
                java.lang.String r4 = r15.getKind()
                java.lang.String r5 = r15.getTitle()
                kotlin.jvm.internal.F<java.lang.String> r15 = r14.f28277d
                T r15 = r15.f62969a
                r11 = r15
                java.lang.String r11 = (java.lang.String) r11
                kotlin.jvm.internal.F<java.lang.String> r15 = r14.f28278e
                T r15 = r15.f62969a
                r12 = r15
                java.lang.String r12 = (java.lang.String) r12
                r9 = 0
                N8.d r10 = r14.f28280g
                int r1 = r14.f28279f
                java.lang.String r6 = r14.f28274a
                r8 = 0
                r13 = 512(0x200, float:7.17E-43)
                r7 = r6
                Rb.I.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    public f() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.lang.String c(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r1 = r1 instanceof com.apple.android.music.mediaapi.models.LinkMediaEntity
            if (r1 == 0) goto Lc
            java.lang.String r1 = "link"
            return r1
        Lc:
            java.lang.String r1 = "ShelfItem"
            return r1
    }

    @Override // Zb.g
    public void a(O0.i r33, int r34, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r35, W8.d r36, boolean r37, java.lang.String r38, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> r39, p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r40, boolean r41, p506z0.InterfaceC6988n r42, int r43) {
            r32 = this;
            r5 = r32
            r6 = r34
            r4 = r35
            r2 = r39
            r7 = r40
            r13 = r42
            java.lang.String r0 = "modifier"
            r14 = r33
            kotlin.jvm.internal.l.g(r14, r0)
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "gridType"
            r1 = r36
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "onClicked"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "onLongClicked"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = 1935869719(0x73630717, float:1.7986987E31)
            r13.P(r0)
            java.lang.Object r0 = r4.get(r6)
            r8 = r0
            com.apple.android.music.mediaapi.models.MediaEntity r8 = (com.apple.android.music.mediaapi.models.MediaEntity) r8
            z0.E1 r0 = p312p1.C5675o0.l
            java.lang.Object r0 = r13.y(r0)
            d1.a r0 = (p069d1.a) r0
            java.lang.String r1 = r8.getType()
            java.lang.String r3 = r8.getArtworkBGColor()
            if (r3 == 0) goto L57
            int r3 = com.apple.android.music.utils.F.o(r3)
            long r10 = F3.m.c(r3)
            V0.y r3 = new V0.y
            r3.<init>(r10)
            r10 = r3
            goto L58
        L57:
            r10 = 0
        L58:
            kotlin.jvm.internal.F r11 = new kotlin.jvm.internal.F
            r11.<init>()
            kotlin.jvm.internal.F r12 = new kotlin.jvm.internal.F
            r12.<init>()
            r3 = -1366480797(0xffffffffae8d2863, float:-6.419112E-11)
            r13.P(r3)
            java.lang.Object r3 = r13.A()
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r15) goto L74
            Q.l r3 = H4.b.b(r13)
        L74:
            r16 = r3
            Q.k r16 = (Q.k) r16
            r13.J()
            r3 = -1366486919(0xffffffffae8d1079, float:-6.414864E-11)
            r13.P(r3)
            boolean r3 = r13.C(r0)
            r17 = 29360128(0x1c00000, float:7.052966E-38)
            r17 = r43 & r17
            r21 = 12582912(0xc00000, float:1.7632415E-38)
            r9 = r17 ^ r21
            r22 = r8
            r8 = 8388608(0x800000, float:1.1754944E-38)
            r24 = 1
            if (r9 <= r8) goto L9b
            boolean r17 = r13.O(r7)
            if (r17 != 0) goto L9e
        L9b:
            r17 = r3
            goto La1
        L9e:
            r17 = r3
            goto La5
        La1:
            r3 = r43 & r21
            if (r3 != r8) goto La8
        La5:
            r3 = r24
            goto La9
        La8:
            r3 = 0
        La9:
            r3 = r17 | r3
            r17 = r43 & 112(0x70, float:1.57E-43)
            r8 = r17 ^ 48
            r25 = r10
            r10 = 32
            if (r8 <= r10) goto Lbf
            boolean r17 = r13.e(r6)
            if (r17 != 0) goto Lbc
            goto Lbf
        Lbc:
            r17 = r3
            goto Lc5
        Lbf:
            r17 = r3
            r3 = r43 & 48
            if (r3 != r10) goto Lc8
        Lc5:
            r3 = r24
            goto Lc9
        Lc8:
            r3 = 0
        Lc9:
            r3 = r17 | r3
            boolean r17 = r13.C(r4)
            r3 = r3 | r17
            java.lang.Object r10 = r13.A()
            if (r3 != 0) goto Ld9
            if (r10 != r15) goto Le1
        Ld9:
            Zb.a r10 = new Zb.a
            r10.<init>(r0, r7, r6, r4)
            r13.t(r10)
        Le1:
            r18 = r10
            oi.a r18 = (p308oi.a) r18
            r13.J()
            r0 = -1366493060(0xffffffffae8cf87c, float:-6.4106026E-11)
            r13.P(r0)
            boolean r0 = r13.O(r1)
            r10 = 3670016(0x380000, float:5.142788E-39)
            r3 = r43 & r10
            r17 = 1572864(0x180000, float:2.204052E-39)
            r3 = r3 ^ r17
            r26 = r10
            r10 = 1048576(0x100000, float:1.469368E-39)
            if (r3 <= r10) goto L106
            boolean r3 = r13.O(r2)
            if (r3 != 0) goto L10a
        L106:
            r3 = r43 & r17
            if (r3 != r10) goto L10d
        L10a:
            r3 = r24
            goto L10e
        L10d:
            r3 = 0
        L10e:
            r0 = r0 | r3
            r3 = 32
            if (r8 <= r3) goto L119
            boolean r10 = r13.e(r6)
            if (r10 != 0) goto L11d
        L119:
            r10 = r43 & 48
            if (r10 != r3) goto L120
        L11d:
            r3 = r24
            goto L121
        L120:
            r3 = 0
        L121:
            r0 = r0 | r3
            boolean r3 = r13.C(r4)
            r0 = r0 | r3
            r10 = 1879048192(0x70000000, float:1.5845633E29)
            r3 = r43 & r10
            r17 = 805306368(0x30000000, float:4.656613E-10)
            r3 = r3 ^ r17
            r27 = r10
            r10 = 536870912(0x20000000, float:1.0842022E-19)
            if (r3 <= r10) goto L13b
            boolean r3 = r13.O(r5)
            if (r3 != 0) goto L13f
        L13b:
            r3 = r43 & r17
            if (r3 != r10) goto L142
        L13f:
            r3 = r24
            goto L143
        L142:
            r3 = 0
        L143:
            r0 = r0 | r3
            java.lang.Object r3 = r13.A()
            if (r0 != 0) goto L14c
            if (r3 != r15) goto L156
        L14c:
            Zb.b r0 = new Zb.b
            r3 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            r13.t(r0)
            r3 = r0
        L156:
            r19 = r3
            oi.a r19 = (p308oi.a) r19
            r13.J()
            r3 = r16
            r16 = 0
            r17 = 0
            r20 = 444(0x1bc, float:6.22E-43)
            r0 = r15
            r15 = r3
            O0.i r2 = K.U.d(r14, r15, r16, r17, r18, r19, r20)
            com.apple.android.music.mediaapi.models.Type r3 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r3 = r3.getType()
            boolean r3 = kotlin.jvm.internal.l.c(r1, r3)
            if (r3 == 0) goto L1f3
            r0 = 588945110(0x231a96d6, float:8.3802975E-18)
            r13.P(r0)
            if (r41 == 0) goto L1bb
            r0 = 588975366(0x231b0d06, float:8.405325E-18)
            r13.P(r0)
            java.lang.String r1 = r22.getTitle()
            java.lang.String r4 = r22.getImageUrl()
            a0.g r7 = p003a0.h.f28635a
            boolean r10 = r22.isFavorite()
            r0 = r11
            int r11 = com.apple.android.music.utils.C4170q0.c(r22)
            int r3 = r43 << 15
            r14 = r3 & r27
            r8 = 0
            r5 = r12
            r12 = 1
            r3 = r0
            r0 = r2
            r2 = 0
            r6 = r3
            r3 = 0
            r9 = r6
            r6 = 0
            r15 = 384(0x180, float:5.38E-43)
            r16 = 332(0x14c, float:4.65E-43)
            r29 = r5
            r28 = r9
            r33 = r22
            r5 = r25
            r9 = r37
            Vb.L.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r13.J()
            goto L1ec
        L1bb:
            r0 = r2
            r28 = r11
            r29 = r12
            r33 = r22
            r8 = r25
            r1 = 589548184(0x2323ca98, float:8.879149E-18)
            r13.P(r1)
            java.lang.String r2 = r33.getTitle()
            java.lang.String r3 = r33.getImageUrl()
            int r7 = com.apple.android.music.utils.C4170q0.c(r33)
            r5 = r8
            boolean r8 = r33.isFavorite()
            r12 = 0
            r14 = 0
            r1 = 0
            r4 = r5
            r5 = 0
            r6 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r15 = 7778(0x1e62, float:1.09E-41)
            Vb.C2564b.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r13.J()
        L1ec:
            r13.J()
        L1ef:
            r30 = r33
            goto L5fb
        L1f3:
            r28 = r11
            r29 = r12
            r33 = r22
            r5 = r25
            com.apple.android.music.mediaapi.models.Type r3 = com.apple.android.music.mediaapi.models.Type.SONGS
            java.lang.String r3 = r3.getType()
            boolean r3 = kotlin.jvm.internal.l.c(r1, r3)
            if (r3 == 0) goto L2d7
            r1 = 590043657(0x232b5a09, float:9.288994E-18)
            r13.P(r1)
            java.lang.String r3 = r33.getTitle()
            java.lang.String r1 = r33.getSubtitle()
            java.lang.String r10 = r33.getImageUrl()
            boolean r12 = r33.isFavorite()
            boolean r11 = r33.isExplicit()
            r14 = r2
            java.lang.String r2 = r33.getId()
            gc.d r15 = p144gc.d.d()
            z0.E1 r6 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r6 = r13.y(r6)
            android.content.Context r6 = (android.content.Context) r6
            r15.getClass()
            boolean r6 = p144gc.d.c(r6)
            r6 = r6 ^ 1
            r15 = r33
            boolean r6 = p338q8.G0.F(r15, r6)
            int r16 = com.apple.android.music.utils.C4170q0.c(r15)
            r33 = r1
            Sb.W4 r1 = new Sb.W4
            r36 = r2
            r39 = r3
            r2 = 0
            r3 = 6
            Sb.i5 r3 = p423ue.a.l(r15, r2, r13, r2, r3)
            int r2 = r15.getContentType()
            r1.<init>(r3, r2)
            r2 = -1366416463(0xffffffffae8e23b1, float:-6.4637524E-11)
            r13.P(r2)
            r2 = 8388608(0x800000, float:1.1754944E-38)
            if (r9 <= r2) goto L26a
            boolean r3 = r13.O(r7)
            if (r3 != 0) goto L26e
        L26a:
            r3 = r43 & r21
            if (r3 != r2) goto L273
        L26e:
            r2 = r24
        L270:
            r3 = 32
            goto L275
        L273:
            r2 = 0
            goto L270
        L275:
            if (r8 <= r3) goto L280
            r8 = r34
            boolean r9 = r13.e(r8)
            if (r9 != 0) goto L286
            goto L282
        L280:
            r8 = r34
        L282:
            r9 = r43 & 48
            if (r9 != r3) goto L289
        L286:
            r23 = r24
            goto L28b
        L289:
            r23 = 0
        L28b:
            r2 = r2 | r23
            boolean r3 = r13.C(r4)
            r2 = r2 | r3
            java.lang.Object r3 = r13.A()
            if (r2 != 0) goto L29a
            if (r3 != r0) goto L2a2
        L29a:
            Zb.c r3 = new Zb.c
            r3.<init>(r8, r4, r7)
            r13.t(r3)
        L2a2:
            oi.a r3 = (p308oi.a) r3
            r13.J()
            int r0 = r43 >> 9
            r20 = r0 & 112(0x70, float:1.57E-43)
            r7 = r10
            r10 = 0
            r19 = 0
            r17 = r1
            r1 = 0
            r4 = r5
            r5 = 0
            r0 = r14
            r14 = r6
            r6 = 0
            r9 = 0
            r21 = 263778(0x40662, float:3.69632E-40)
            r2 = r36
            r8 = r4
            r18 = r13
            r30 = r15
            r15 = r16
            r4 = r33
            r16 = r3
            r13 = r11
            r11 = r37
            r3 = r39
            Vb.J0.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r13 = r18
            r13.J()
            goto L5fb
        L2d7:
            r30 = r33
            r14 = r2
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.CONCERTS
            java.lang.String r2 = r2.getType()
            boolean r2 = kotlin.jvm.internal.l.c(r1, r2)
            if (r2 == 0) goto L3ba
            r1 = 591244566(0x233dad16, float:1.0282363E-17)
            r13.P(r1)
            r11 = r30
            boolean r1 = r11 instanceof com.apple.android.music.mediaapi.models.Concert
            if (r1 != 0) goto L2f9
            r13.J()
            r13.J()
            return
        L2f9:
            r1 = r11
            com.apple.android.music.mediaapi.models.Concert r1 = (com.apple.android.music.mediaapi.models.Concert) r1
            r2 = r1
            java.time.LocalDateTime r1 = r2.getStartLocalDateTime()
            if (r1 != 0) goto L30a
            r13.J()
            r13.J()
            return
        L30a:
            java.time.DayOfWeek r3 = r1.getDayOfWeek()
            java.time.format.TextStyle r5 = java.time.format.TextStyle.FULL_STANDALONE
            java.util.Locale r6 = java.util.Locale.getDefault()
            java.lang.String r3 = r3.getDisplayName(r5, r6)
            z0.E1 r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r5 = r13.y(r5)
            android.content.Context r5 = (android.content.Context) r5
            r6 = 0
            java.lang.String r5 = com.apple.android.music.utils.C4153i.o(r5, r1, r6)
            com.apple.android.music.mediaapi.models.MediaEntity r10 = r2.getVenue()
            if (r10 == 0) goto L33c
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r10.getAttributes()
            if (r10 == 0) goto L33c
            com.apple.android.music.mediaapi.models.internals.StructuredAddress r10 = r10.getStructuredAddress()
            if (r10 == 0) goto L33c
            java.lang.String r10 = r10.getCity()
            goto L33d
        L33c:
            r10 = 0
        L33d:
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.getVenue()
            if (r2 == 0) goto L34d
            java.lang.String r2 = r2.getTitle()
            r31 = r3
            r3 = r2
            r2 = r31
            goto L34f
        L34d:
            r2 = r3
            r3 = 0
        L34f:
            boolean r12 = r32.b()
            r15 = -1366373327(0xffffffffae8ecc31, float:-6.493684E-11)
            r13.P(r15)
            r15 = 8388608(0x800000, float:1.1754944E-38)
            if (r9 <= r15) goto L363
            boolean r9 = r13.O(r7)
            if (r9 != 0) goto L367
        L363:
            r9 = r43 & r21
            if (r9 != r15) goto L36c
        L367:
            r9 = r24
        L369:
            r15 = 32
            goto L36e
        L36c:
            r9 = r6
            goto L369
        L36e:
            if (r8 <= r15) goto L379
            r8 = r34
            boolean r16 = r13.e(r8)
            if (r16 != 0) goto L37f
            goto L37b
        L379:
            r8 = r34
        L37b:
            r6 = r43 & 48
            if (r6 != r15) goto L382
        L37f:
            r23 = r24
            goto L384
        L382:
            r23 = 0
        L384:
            r6 = r9 | r23
            boolean r9 = r13.C(r4)
            r6 = r6 | r9
            java.lang.Object r9 = r13.A()
            if (r6 != 0) goto L393
            if (r9 != r0) goto L39c
        L393:
            Zb.d r9 = new Zb.d
            r0 = 0
            r9.<init>(r7, r8, r4, r0)
            r13.t(r9)
        L39c:
            oi.a r9 = (p308oi.a) r9
            r13.J()
            r0 = 6
            int r0 = r43 << 6
            r0 = r0 & r26
            r6 = r37
            r4 = r2
            r2 = r10
            r7 = r12
            r10 = r0
            r12 = r8
            r8 = r9
            r9 = r13
            r0 = r14
            p221k8.Z1.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r13.J()
            r30 = r11
            goto L5fb
        L3ba:
            r12 = r34
            r11 = r30
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.STATIONS
            java.lang.String r2 = r2.getType()
            boolean r2 = kotlin.jvm.internal.l.c(r1, r2)
            if (r2 == 0) goto L50e
            r1 = 592300550(0x234dca06, float:1.1155852E-17)
            r13.P(r1)
            if (r41 == 0) goto L47b
            r1 = 592323676(0x234e245c, float:1.1174982E-17)
            r13.P(r1)
            java.lang.String r1 = p300oa.g.a(r11)
            r2 = r28
            r2.f62969a = r1
            java.lang.String r1 = p300oa.g.b(r11)
            r3 = r29
            r3.f62969a = r1
            java.lang.String r1 = p300oa.g.c(r11)
            T r6 = r3.f62969a
            java.lang.String r6 = (java.lang.String) r6
            T r10 = r2.f62969a
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r15 = r11.getImageUrl()
            r16 = r10
            int r10 = com.apple.android.music.utils.C4170q0.c(r11)
            r17 = r14
            boolean r14 = r11.isExplicit()
            r33 = r1
            r1 = -1366340231(0xffffffffae8f4d79, float:-6.516649E-11)
            r13.P(r1)
            r1 = 8388608(0x800000, float:1.1754944E-38)
            if (r9 <= r1) goto L416
            boolean r9 = r13.O(r7)
            if (r9 != 0) goto L41a
        L416:
            r9 = r43 & r21
            if (r9 != r1) goto L41f
        L41a:
            r1 = r24
        L41c:
            r9 = 32
            goto L421
        L41f:
            r1 = 0
            goto L41c
        L421:
            if (r8 <= r9) goto L429
            boolean r8 = r13.e(r12)
            if (r8 != 0) goto L42d
        L429:
            r8 = r43 & 48
            if (r8 != r9) goto L430
        L42d:
            r8 = r24
            goto L431
        L430:
            r8 = 0
        L431:
            r1 = r1 | r8
            boolean r8 = r13.C(r4)
            r1 = r1 | r8
            java.lang.Object r8 = r13.A()
            if (r1 != 0) goto L43f
            if (r8 != r0) goto L448
        L43f:
            Zb.e r8 = new Zb.e
            r0 = 0
            r8.<init>(r7, r12, r4, r0)
            r13.t(r8)
        L448:
            oi.a r8 = (p308oi.a) r8
            r13.J()
            int r0 = r43 << 15
            r0 = r0 & r27
            r22 = r11
            r11 = r8
            r8 = 0
            r13 = 0
            r29 = r3
            r3 = 0
            r4 = r2
            r2 = r6
            r6 = 0
            r7 = 0
            r12 = r16
            r16 = r0
            r0 = r17
            r17 = 3072(0xc00, float:4.305E-42)
            r18 = 456(0x1c8, float:6.39E-43)
            r1 = r33
            r9 = r37
            r28 = r4
            r4 = r15
            r33 = r22
            r15 = r42
            Vb.D.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r13 = r15
            r13.J()
            goto L509
        L47b:
            r33 = r11
            r0 = r14
            r1 = 593282258(0x235cc4d2, float:1.1967902E-17)
            r13.P(r1)
            java.lang.String r3 = r33.getTitle()
            r1 = -233105471(0xfffffffff21b17c1, float:-3.0719292E30)
            r13.P(r1)
            java.lang.String r1 = r33.getSubtitle()
            if (r1 != 0) goto L4ca
            r1 = 1922064422(0x72906026, float:5.719306E30)
            r13.P(r1)
            r2 = r33
            boolean r1 = r2 instanceof com.apple.android.music.mediaapi.models.RadioStation
            if (r1 == 0) goto L4a4
            r8 = r2
            com.apple.android.music.mediaapi.models.RadioStation r8 = (com.apple.android.music.mediaapi.models.RadioStation) r8
            goto L4a5
        L4a4:
            r8 = 0
        L4a5:
            if (r8 == 0) goto L4b2
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r8.getAttributes()
            if (r1 == 0) goto L4b2
            java.lang.String r1 = r1.getStreamingRadioSubType()
            goto L4b3
        L4b2:
            r1 = 0
        L4b3:
            if (r1 == 0) goto L4be
            int r1 = r1.length()
            if (r1 != 0) goto L4bc
            goto L4be
        L4bc:
            r9 = 0
            goto L4c5
        L4be:
            r1 = 2132019290(0x7f14085a, float:1.967691E38)
            java.lang.String r9 = O1.q.s(r13, r1)
        L4c5:
            r13.J()
            r4 = r9
            goto L4cd
        L4ca:
            r2 = r33
            r4 = r1
        L4cd:
            r13.J()
            java.lang.String r6 = r2.getImageUrl()
            float r9 = r2.getImageAspectRatio()
            int r13 = com.apple.android.music.utils.C4170q0.c(r2)
            boolean r11 = r2.isExplicit()
            boolean r12 = r2.isFavorite()
            r18 = 0
            r20 = 0
            r1 = 0
            r22 = r2
            r2 = 0
            r8 = r5
            r5 = 0
            r7 = 0
            r10 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r21 = 0
            r30 = r22
            r22 = 509094(0x7c4a6, float:7.13393E-40)
            r19 = r42
            r33 = r30
            Vb.x0.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r13 = r19
            r13.J()
        L509:
            r13.J()
            goto L1ef
        L50e:
            r33 = r11
            r0 = r14
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.APPLE_CURATORS
            java.lang.String r2 = r2.getType()
            boolean r2 = kotlin.jvm.internal.l.c(r1, r2)
            if (r2 != 0) goto L577
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.CURATORS
            java.lang.String r2 = r2.getType()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L52a
            goto L577
        L52a:
            r1 = 595306589(0x237ba85d, float:1.36423896E-17)
            r13.P(r1)
            java.lang.String r3 = r33.getTitle()
            r1 = r32
            r2 = r33
            java.lang.String r4 = r1.d(r2)
            java.lang.String r6 = r2.getImageUrl()
            float r9 = r2.getImageAspectRatio()
            int r13 = com.apple.android.music.utils.C4170q0.c(r2)
            boolean r11 = r2.isExplicit()
            boolean r12 = r2.isFavorite()
            r18 = 0
            r20 = 0
            r1 = 0
            r22 = r2
            r2 = 0
            r8 = r5
            r5 = 0
            r7 = 0
            r10 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r21 = 0
            r30 = r22
            r22 = 509094(0x7c4a6, float:7.13393E-40)
            r19 = r42
            r33 = r30
            Vb.x0.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r13 = r19
            r13.J()
            goto L5fb
        L577:
            r1 = 594042347(0x23685deb, float:1.2596633E-17)
            r13.P(r1)
            if (r41 == 0) goto L5af
            r1 = 594066310(0x2368bb86, float:1.2616455E-17)
            r13.P(r1)
            java.lang.String r1 = r33.getTitle()
            java.lang.String r4 = r33.getImageUrl()
            a0.g r7 = p003a0.h.f28635a
            boolean r10 = r33.isFavorite()
            int r11 = com.apple.android.music.utils.C4170q0.c(r33)
            int r2 = r43 << 15
            r14 = r2 & r27
            r8 = 0
            r12 = 1
            r2 = 0
            r3 = 0
            r6 = 0
            r15 = 384(0x180, float:5.38E-43)
            r16 = 332(0x14c, float:4.65E-43)
            r9 = r37
            Vb.L.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r13.J()
            r30 = r33
            goto L5f8
        L5af:
            r1 = 594645421(0x237191ad, float:1.3095484E-17)
            r13.P(r1)
            java.lang.String r3 = r33.getTitle()
            r1 = r32
            r2 = r33
            java.lang.String r4 = r1.d(r2)
            java.lang.String r6 = r2.getImageUrl()
            float r9 = r2.getImageAspectRatio()
            int r13 = com.apple.android.music.utils.C4170q0.c(r2)
            boolean r11 = r2.isExplicit()
            boolean r12 = r2.isFavorite()
            r18 = 0
            r20 = 0
            r1 = 0
            r22 = r2
            r2 = 0
            r8 = r5
            r5 = 0
            r7 = 0
            r10 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r21 = 0
            r30 = r22
            r22 = 509094(0x7c4a6, float:7.13393E-40)
            r19 = r42
            Vb.x0.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r13 = r19
            r13.J()
        L5f8:
            r13.J()
        L5fb:
            boolean r0 = r32.e()
            if (r0 == 0) goto L62e
            z0.E1 r0 = Rb.n.f17014i
            java.lang.Object r0 = r13.y(r0)
            N8.q r0 = (N8.q) r0
            N8.d r7 = r0.getMetricImpressionLogger()
            java.lang.String r9 = r30.getId()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r34)
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r41)
            Zb.f$a r0 = new Zb.f$a
            r8 = 0
            r3 = r32
            r6 = r34
            r1 = r38
            r4 = r28
            r5 = r29
            r2 = r30
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            p506z0.V.e(r9, r10, r11, r0, r13)
        L62e:
            r13.J()
            return
    }

    public boolean b() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String d(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            java.lang.String r0 = r1.getSubtitle()
            return r0
    }

    public boolean e() {
            r0 = this;
            r0 = 1
            return r0
    }
}
