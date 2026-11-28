package Rb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class z extends Zb.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f17072a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.PathRoomLockupFactory$Lockup$2$1", f = "PathRoomLockupFactory.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f17073a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f17074b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Rb.z f17075c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f17076d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ N8.d f17077e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f17078f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f17079g;

        public a(java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, Rb.z r3, int r4, N8.d r5, java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation<? super Rb.z.a> r8) {
                r0 = this;
                r0.f17073a = r1
                r0.f17074b = r2
                r0.f17075c = r3
                r0.f17076d = r4
                r0.f17077e = r5
                r0.f17078f = r6
                r0.f17079g = r7
                r1 = 2
                r0.<init>(r1, r8)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
                r9 = this;
                Rb.z$a r0 = new Rb.z$a
                java.lang.String r6 = r9.f17078f
                java.lang.String r7 = r9.f17079g
                java.lang.String r1 = r9.f17073a
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r9.f17074b
                Rb.z r3 = r9.f17075c
                int r4 = r9.f17076d
                N8.d r5 = r9.f17077e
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
                Rb.z$a r0 = (Rb.z.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r15)
                com.apple.android.music.mediaapi.models.MediaEntity r15 = r14.f17074b
                java.lang.String r0 = r15.getId()
                Rb.z r1 = r14.f17075c
                r1.getClass()
                java.lang.String r2 = Zb.f.c(r15)
                int r3 = r15.getContentType()
                java.lang.String r4 = r15.getKind()
                java.lang.String r5 = r15.getTitle()
                java.lang.String r11 = r14.f17078f
                java.lang.String r12 = r14.f17079g
                int r1 = r14.f17076d
                java.lang.String r6 = r14.f17073a
                r8 = 0
                r9 = 0
                N8.d r10 = r14.f17077e
                r13 = 512(0x200, float:7.17E-43)
                r7 = r6
                Rb.I.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    public z(boolean r1) {
            r0 = this;
            r0.<init>()
            r0.f17072a = r1
            return
    }

    @Override // Zb.f, Zb.g
    public final void a(O0.i r33, int r34, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r35, W8.d r36, boolean r37, java.lang.String r38, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> r39, p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r40, boolean r41, p506z0.InterfaceC6988n r42, int r43) {
            r32 = this;
            r5 = r32
            r4 = r34
            r3 = r35
            r7 = r39
            r8 = r40
            r10 = r42
            java.lang.String r0 = "modifier"
            r6 = r33
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "gridType"
            r9 = r36
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "onClicked"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "onLongClicked"
            kotlin.jvm.internal.l.g(r8, r0)
            r0 = 1645523423(0x6214b1df, float:6.857338E20)
            r10.P(r0)
            java.lang.Object r0 = r3.get(r4)
            r11 = r0
            com.apple.android.music.mediaapi.models.MediaEntity r11 = (com.apple.android.music.mediaapi.models.MediaEntity) r11
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r0 = r10.y(r0)
            r12 = r0
            android.content.Context r12 = (android.content.Context) r12
            z0.E1 r0 = p312p1.C5675o0.l
            java.lang.Object r0 = r10.y(r0)
            d1.a r0 = (p069d1.a) r0
            java.lang.String r1 = r11.getType()
            java.lang.String r2 = r11.getArtworkBGColor()
            if (r2 == 0) goto L60
            int r2 = com.apple.android.music.utils.F.o(r2)
            long r14 = F3.m.c(r2)
            V0.y r2 = new V0.y
            r2.<init>(r14)
            r14 = r2
            goto L61
        L60:
            r14 = 0
        L61:
            O0.i$a r15 = O0.i.a.f14365a
            r2 = -144642520(0xfffffffff760ee28, float:-4.5621284E33)
            r10.P(r2)
            java.lang.Object r2 = r10.A()
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r6) goto L75
            Q.l r2 = H4.b.b(r10)
        L75:
            r16 = r2
            Q.k r16 = (Q.k) r16
            r10.J()
            r2 = -144648642(0xfffffffff760d63e, float:-4.5602338E33)
            r10.P(r2)
            boolean r2 = r10.C(r0)
            r17 = 29360128(0x1c00000, float:7.052966E-38)
            r17 = r43 & r17
            r22 = 12582912(0xc00000, float:1.7632415E-38)
            r13 = r17 ^ r22
            r9 = 8388608(0x800000, float:1.1754944E-38)
            r23 = r14
            if (r13 <= r9) goto L9a
            boolean r17 = r10.O(r8)
            if (r17 != 0) goto L9e
        L9a:
            r14 = r43 & r22
            if (r14 != r9) goto La0
        L9e:
            r14 = 1
            goto La1
        La0:
            r14 = 0
        La1:
            r2 = r2 | r14
            r14 = r43 & 112(0x70, float:1.57E-43)
            r14 = r14 ^ 48
            r9 = 32
            if (r14 <= r9) goto Lb0
            boolean r17 = r10.e(r4)
            if (r17 != 0) goto Lb3
        Lb0:
            r17 = r2
            goto Lb6
        Lb3:
            r17 = r2
            goto Lba
        Lb6:
            r2 = r43 & 48
            if (r2 != r9) goto Lbc
        Lba:
            r2 = 1
            goto Lbd
        Lbc:
            r2 = 0
        Lbd:
            r2 = r17 | r2
            boolean r17 = r10.C(r3)
            r2 = r2 | r17
            java.lang.Object r9 = r10.A()
            if (r2 != 0) goto Lcd
            if (r9 != r6) goto Ld5
        Lcd:
            Rb.w r9 = new Rb.w
            r9.<init>(r0, r8, r4, r3)
            r10.t(r9)
        Ld5:
            r19 = r9
            oi.a r19 = (p308oi.a) r19
            r10.J()
            r0 = -144654783(0xfffffffff760be41, float:-4.5583332E33)
            r10.P(r0)
            boolean r0 = r10.O(r1)
            r2 = 3670016(0x380000, float:5.142788E-39)
            r2 = r43 & r2
            r9 = 1572864(0x180000, float:2.204052E-39)
            r2 = r2 ^ r9
            r17 = r9
            r9 = 1048576(0x100000, float:1.469368E-39)
            if (r2 <= r9) goto Lf9
            boolean r2 = r10.O(r7)
            if (r2 != 0) goto Lfd
        Lf9:
            r2 = r43 & r17
            if (r2 != r9) goto Lff
        Lfd:
            r2 = 1
            goto L100
        Lff:
            r2 = 0
        L100:
            r0 = r0 | r2
            r2 = 32
            if (r14 <= r2) goto L10b
            boolean r9 = r10.e(r4)
            if (r9 != 0) goto L10f
        L10b:
            r9 = r43 & 48
            if (r9 != r2) goto L111
        L10f:
            r2 = 1
            goto L112
        L111:
            r2 = 0
        L112:
            r0 = r0 | r2
            boolean r2 = r10.C(r3)
            r0 = r0 | r2
            r9 = 1879048192(0x70000000, float:1.5845633E29)
            r2 = r43 & r9
            r27 = 805306368(0x30000000, float:4.656613E-10)
            r2 = r2 ^ r27
            r7 = 536870912(0x20000000, float:1.0842022E-19)
            if (r2 <= r7) goto L12a
            boolean r17 = r10.O(r5)
            if (r17 != 0) goto L12d
        L12a:
            r28 = r9
            goto L130
        L12d:
            r28 = r9
            goto L134
        L130:
            r9 = r43 & r27
            if (r9 != r7) goto L136
        L134:
            r9 = 1
            goto L137
        L136:
            r9 = 0
        L137:
            r0 = r0 | r9
            java.lang.Object r9 = r10.A()
            if (r0 != 0) goto L144
            if (r9 != r6) goto L141
            goto L144
        L141:
            r0 = r9
            r9 = r2
            goto L152
        L144:
            Rb.x r0 = new Rb.x
            r9 = r4
            r4 = r3
            r3 = r9
            r9 = r2
            r2 = r39
            r0.<init>(r1, r2, r3, r4, r5)
            r10.t(r0)
        L152:
            r20 = r0
            oi.a r20 = (p308oi.a) r20
            r10.J()
            r17 = 0
            r18 = 0
            r21 = 444(0x1bc, float:6.22E-43)
            O0.i r0 = K.U.d(r15, r16, r17, r18, r19, r20, r21)
            java.lang.String r1 = r11.getType()
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.STATIONS
            java.lang.String r2 = r2.getType()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L3dc
            r1 = -188739340(0xfffffffff4c010f4, float:-1.2173643E32)
            r10.P(r1)
            java.lang.String r15 = p300oa.g.b(r11)
            java.lang.String r1 = "context"
            kotlin.jvm.internal.l.g(r12, r1)
            if (r41 == 0) goto L18c
            java.lang.String r1 = p300oa.g.a(r11)
        L188:
            r7 = r1
        L189:
            r12 = 0
            goto L27f
        L18c:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r11.getAttributes()
            if (r1 == 0) goto L197
            java.lang.String r1 = r1.getStreamingRadioSubType()
            goto L198
        L197:
            r1 = 0
        L198:
            java.lang.String r2 = "Episode"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L27c
            r1 = 0
            r2 = 1
            com.apple.android.music.model.CollectionItemView r3 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r11, r1, r2, r1)
            boolean r1 = r3 instanceof com.apple.android.music.model.RadioShow
            if (r1 == 0) goto L1c9
            com.apple.android.music.model.RadioShow r3 = (com.apple.android.music.model.RadioShow) r3
            java.util.Date r1 = r3.getStartTime()
            java.util.Date r3 = r3.getEndTime()
            java.util.Locale r4 = java.util.Locale.US
            java.util.Locale r5 = java.util.Locale.getDefault()
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            r5 = 16384(0x4000, float:2.2959E-41)
            int[] r5 = new int[]{r5}
            java.lang.String r1 = com.apple.android.music.utils.L0.d(r1, r3, r4, r5)
            goto L188
        L1c9:
            boolean r1 = r3 instanceof com.apple.android.music.model.RadioStation
            if (r1 == 0) goto L270
            r1 = r3
            com.apple.android.music.model.RadioStation r1 = (com.apple.android.music.model.RadioStation) r1
            com.apple.android.music.model.AirTime r4 = r1.getAirTime()
            if (r4 == 0) goto L1f5
            com.apple.android.music.model.AirTime r4 = r1.getAirTime()
            int r5 = com.apple.android.music.utils.J.f51137b
            if (r4 == 0) goto L1e3
            java.lang.String r5 = r4.getStart()     // Catch: java.lang.Exception -> L1f0
            goto L1e4
        L1e3:
            r5 = 0
        L1e4:
            java.time.Instant r5 = java.time.Instant.parse(r5)     // Catch: java.lang.Exception -> L1f0
            java.util.Date r5 = java.util.Date.from(r5)     // Catch: java.lang.Exception -> L1f0
            kotlin.jvm.internal.l.d(r5)     // Catch: java.lang.Exception -> L1f0
            goto L1f6
        L1f0:
            if (r4 == 0) goto L1f5
            r4.getStart()
        L1f5:
            r5 = 0
        L1f6:
            java.lang.String r4 = r1.getDescription()
            int r2 = r1.getEpisodeNumber()
            r7 = -1
            r36 = r1
            java.lang.String r1 = "toUpperCase(...)"
            r39 = r3
            java.lang.String r3 = "getDefault(...)"
            if (r2 == r7) goto L232
            int r2 = r36.getEpisodeNumber()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r4 = 2132018347(0x7f1404ab, float:1.9674998E38)
            java.lang.String r2 = r12.getString(r4, r2)
            java.lang.String r4 = "getString(...)"
            kotlin.jvm.internal.l.f(r2, r4)
            java.util.Locale r4 = java.util.Locale.getDefault()
            kotlin.jvm.internal.l.f(r4, r3)
            java.lang.String r2 = r2.toUpperCase(r4)
            kotlin.jvm.internal.l.f(r2, r1)
        L22f:
            r7 = r2
            goto L189
        L232:
            if (r5 == 0) goto L24a
            com.apple.android.music.utils.J$a r2 = com.apple.android.music.utils.J.a.MONTH_DAY_YEAR
            r7 = 0
            java.lang.String r2 = com.apple.android.music.utils.J.s(r12, r5, r2, r7)
            java.util.Locale r4 = java.util.Locale.getDefault()
            kotlin.jvm.internal.l.f(r4, r3)
            java.lang.String r2 = r2.toUpperCase(r4)
            kotlin.jvm.internal.l.f(r2, r1)
            goto L22f
        L24a:
            r7 = 0
            if (r4 == 0) goto L26e
            boolean r2 = android.text.TextUtils.isEmpty(r4)
            if (r2 != 0) goto L26e
            com.apple.android.music.utils.i r2 = com.apple.android.music.utils.C4153i.f51285a
            r12 = 0
            android.text.Spanned r2 = android.text.Html.fromHtml(r4, r12)
            java.lang.String r2 = r2.toString()
            java.util.Locale r4 = java.util.Locale.getDefault()
            kotlin.jvm.internal.l.f(r4, r3)
            java.lang.String r2 = r2.toUpperCase(r4)
            kotlin.jvm.internal.l.f(r2, r1)
            r7 = r2
            goto L27f
        L26e:
            r12 = 0
            goto L274
        L270:
            r39 = r3
            r7 = 0
            goto L26e
        L274:
            if (r39 == 0) goto L27f
            java.lang.String r1 = r39.getSecondarySubTitle()
            r7 = r1
            goto L27f
        L27c:
            r7 = 0
            goto L189
        L27f:
            z0.E1 r1 = Rb.n.f17008c
            java.lang.Object r1 = r10.y(r1)
            bc.l r1 = (p036bc.l) r1
            float r2 = r1.f35817b
            r4 = 0
            r5 = 0
            r3 = 0
            r1 = r6
            r6 = 14
            r12 = r35
            r36 = r7
            r17 = r9
            r25 = 1
            r7 = r34
            r9 = r1
            r1 = r33
            O0.i r1 = S.O0.j(r1, r2, r3, r4, r5, r6)
            O0.i r0 = r1.d1(r0)
            java.lang.String r1 = p300oa.g.c(r11)
            java.lang.String r4 = r11.getImageUrl()
            int r2 = com.apple.android.music.utils.C4170q0.c(r11)
            boolean r3 = r11.isExplicit()
            r5 = -144608586(0xfffffffff76172b6, float:-4.5726305E33)
            r10.P(r5)
            r5 = 8388608(0x800000, float:1.1754944E-38)
            if (r13 <= r5) goto L2c4
            boolean r6 = r10.O(r8)
            if (r6 != 0) goto L2c8
        L2c4:
            r6 = r43 & r22
            if (r6 != r5) goto L2cd
        L2c8:
            r5 = r25
        L2ca:
            r6 = 32
            goto L2cf
        L2cd:
            r5 = 0
            goto L2ca
        L2cf:
            if (r14 <= r6) goto L2d7
            boolean r13 = r10.e(r7)
            if (r13 != 0) goto L2db
        L2d7:
            r13 = r43 & 48
            if (r13 != r6) goto L2de
        L2db:
            r13 = r25
            goto L2df
        L2de:
            r13 = 0
        L2df:
            r5 = r5 | r13
            boolean r13 = r10.C(r12)
            r5 = r5 | r13
            java.lang.Object r13 = r10.A()
            if (r5 != 0) goto L2ed
            if (r13 != r9) goto L2f5
        L2ed:
            Rb.y r13 = new Rb.y
            r13.<init>(r7, r12, r8)
            r10.t(r13)
        L2f5:
            oi.a r13 = (p308oi.a) r13
            r10.J()
            int r5 = r43 << 15
            r5 = r5 & r28
            r8 = 0
            r12 = r11
            r11 = r13
            r13 = 0
            r18 = r14
            r14 = r3
            r3 = 0
            r26 = r6
            r6 = 0
            r7 = 0
            r19 = r17
            r17 = 0
            r20 = r18
            r18 = 8648(0x21c8, float:1.2118E-41)
            r33 = r10
            r10 = r2
            r2 = r15
            r15 = r33
            r16 = r5
            r29 = r9
            r33 = r12
            r31 = r19
            r30 = r20
            r5 = r23
            r24 = 0
            r12 = r36
            r9 = r37
            Vb.D.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r7 = r2
            r6 = r12
            r10 = r15
            z0.E1 r0 = Rb.n.f17014i
            java.lang.Object r0 = r10.y(r0)
            N8.q r0 = (N8.q) r0
            N8.d r5 = r0.getMetricImpressionLogger()
            java.lang.String r9 = r33.getId()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r34)
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r41)
            r0 = -144598822(0xfffffffff76198da, float:-4.5756523E33)
            r10.P(r0)
            r0 = 458752(0x70000, float:6.42848E-40)
            r0 = r43 & r0
            r1 = 196608(0x30000, float:2.75506E-40)
            r0 = r0 ^ r1
            r2 = 131072(0x20000, float:1.83671E-40)
            if (r0 <= r2) goto L362
            r0 = r38
            boolean r3 = r10.O(r0)
            if (r3 != 0) goto L368
            goto L364
        L362:
            r0 = r38
        L364:
            r1 = r43 & r1
            if (r1 != r2) goto L36d
        L368:
            r14 = r25
        L36a:
            r2 = r33
            goto L370
        L36d:
            r14 = r24
            goto L36a
        L370:
            boolean r1 = r10.C(r2)
            r1 = r1 | r14
            r3 = r31
            r4 = 536870912(0x20000000, float:1.0842022E-19)
            if (r3 <= r4) goto L384
            r3 = r32
            boolean r8 = r10.O(r3)
            if (r8 != 0) goto L38a
            goto L386
        L384:
            r3 = r32
        L386:
            r8 = r43 & r27
            if (r8 != r4) goto L38d
        L38a:
            r14 = r25
            goto L38f
        L38d:
            r14 = r24
        L38f:
            r1 = r1 | r14
            r4 = r30
            r8 = 32
            if (r4 <= r8) goto L39f
            r4 = r34
            boolean r13 = r10.e(r4)
            if (r13 != 0) goto L3a5
            goto L3a1
        L39f:
            r4 = r34
        L3a1:
            r13 = r43 & 48
            if (r13 != r8) goto L3a8
        L3a5:
            r14 = r25
            goto L3aa
        L3a8:
            r14 = r24
        L3aa:
            r1 = r1 | r14
            boolean r8 = r10.C(r5)
            r1 = r1 | r8
            boolean r8 = r10.O(r6)
            r1 = r1 | r8
            boolean r8 = r10.O(r7)
            r1 = r1 | r8
            java.lang.Object r8 = r10.A()
            if (r1 != 0) goto L3c4
            r1 = r29
            if (r8 != r1) goto L3d0
        L3c4:
            Rb.z$a r0 = new Rb.z$a
            r8 = 0
            r1 = r38
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r10.t(r0)
            r8 = r0
        L3d0:
            oi.p r8 = (p308oi.p) r8
            r10.J()
            p506z0.V.e(r9, r11, r12, r8, r10)
            r10.J()
            goto L400
        L3dc:
            r12 = r35
            r0 = -186819014(0xfffffffff4dd5e3a, float:-1.40308685E32)
            r10.P(r0)
            r0 = 2147483646(0x7ffffffe, float:NaN)
            r11 = r43 & r0
            r0 = r32
            r1 = r33
            r2 = r34
            r4 = r36
            r5 = r37
            r6 = r38
            r7 = r39
            r9 = r41
            r3 = r12
            super.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r42.J()
        L400:
            r42.J()
            return
    }

    @Override // Zb.f
    public final java.lang.String d(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            boolean r1 = r1.f17072a
            if (r1 == 0) goto L27
            java.lang.String r1 = r2.getType()
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.ALBUMS
            java.lang.String r0 = r0.getType()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
            if (r1 == 0) goto L27
            ai.t r1 = p223ka.d.f62653a
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r2.getAttributes()
            if (r1 == 0) goto L21
            java.util.Date r1 = r1.getReleaseDate()
            goto L22
        L21:
            r1 = 0
        L22:
            java.lang.String r1 = ka.d.a.f(r1)
            return r1
        L27:
            java.lang.String r1 = r2.getSubtitle()
            return r1
    }
}
