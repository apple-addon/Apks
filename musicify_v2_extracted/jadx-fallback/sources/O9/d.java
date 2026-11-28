package O9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends Zb.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f14809a = 0;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.newtab.NewTabLockupFactory$Lockup$1$1", f = "NewTabLockupFactory.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.EditorialElement f14810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ O9.d f14811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f14812c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f14813d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f14814e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f14815f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f14816g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ boolean f14817h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ N8.d f14818j;

        public a(com.apple.android.music.mediaapi.models.EditorialElement r1, O9.d r2, com.apple.android.music.mediaapi.models.MediaEntity r3, int r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, boolean r8, N8.d r9, kotlin.coroutines.Continuation r10) {
                r0 = this;
                r0.f14810a = r1
                r0.f14811b = r2
                r0.f14812c = r3
                r0.f14813d = r4
                r0.f14814e = r5
                r0.f14815f = r6
                r0.f14816g = r7
                r0.f14817h = r8
                r0.f14818j = r9
                r1 = 2
                r0.<init>(r1, r10)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r12, kotlin.coroutines.Continuation<?> r13) {
                r11 = this;
                O9.d$a r0 = new O9.d$a
                com.apple.android.music.mediaapi.models.MediaEntity r3 = r11.f14812c
                java.lang.String r6 = r11.f14815f
                java.lang.String r7 = r11.f14816g
                com.apple.android.music.mediaapi.models.EditorialElement r1 = r11.f14810a
                O9.d r2 = r11.f14811b
                int r4 = r11.f14813d
                java.lang.String r5 = r11.f14814e
                boolean r8 = r11.f14817h
                N8.d r9 = r11.f14818j
                r10 = r13
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                O9.d$a r0 = (O9.d.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r15)
                com.apple.android.music.mediaapi.models.EditorialElement r15 = r14.f14810a
                java.lang.String r0 = r15.getId()
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r14.f14812c
                O9.d r2 = r14.f14811b
                r2.getClass()
                java.lang.String r2 = Zb.f.c(r1)
                int r3 = r15.getContentType()
                java.lang.String r4 = r15.getKind()
                r11 = 0
                r12 = 0
                int r1 = r14.f14813d
                java.lang.String r5 = r14.f14814e
                java.lang.String r6 = r14.f14815f
                java.lang.String r7 = r14.f14816g
                boolean r8 = r14.f14817h
                r9 = 0
                N8.d r10 = r14.f14818j
                r13 = 6656(0x1a00, float:9.327E-42)
                Rb.I.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.newtab.NewTabLockupFactory$Lockup$2$1", f = "NewTabLockupFactory.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.EditorialElement f14819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ O9.d f14820b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f14821c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f14822d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f14823e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f14824f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f14825g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ boolean f14826h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ N8.d f14827j;

        public b(com.apple.android.music.mediaapi.models.EditorialElement r1, O9.d r2, com.apple.android.music.mediaapi.models.MediaEntity r3, int r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, boolean r8, N8.d r9, kotlin.coroutines.Continuation r10) {
                r0 = this;
                r0.f14819a = r1
                r0.f14820b = r2
                r0.f14821c = r3
                r0.f14822d = r4
                r0.f14823e = r5
                r0.f14824f = r6
                r0.f14825g = r7
                r0.f14826h = r8
                r0.f14827j = r9
                r1 = 2
                r0.<init>(r1, r10)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r12, kotlin.coroutines.Continuation<?> r13) {
                r11 = this;
                O9.d$b r0 = new O9.d$b
                com.apple.android.music.mediaapi.models.MediaEntity r3 = r11.f14821c
                java.lang.String r6 = r11.f14824f
                java.lang.String r7 = r11.f14825g
                com.apple.android.music.mediaapi.models.EditorialElement r1 = r11.f14819a
                O9.d r2 = r11.f14820b
                int r4 = r11.f14822d
                java.lang.String r5 = r11.f14823e
                boolean r8 = r11.f14826h
                N8.d r9 = r11.f14827j
                r10 = r13
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                O9.d$b r0 = (O9.d.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r15)
                com.apple.android.music.mediaapi.models.EditorialElement r15 = r14.f14819a
                java.lang.String r0 = r15.getId()
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r14.f14821c
                O9.d r2 = r14.f14820b
                r2.getClass()
                java.lang.String r2 = Zb.f.c(r1)
                int r3 = r15.getContentType()
                java.lang.String r4 = r15.getKind()
                r11 = 0
                r12 = 0
                int r1 = r14.f14822d
                java.lang.String r5 = r14.f14823e
                java.lang.String r6 = r14.f14824f
                java.lang.String r7 = r14.f14825g
                boolean r8 = r14.f14826h
                r9 = 0
                N8.d r10 = r14.f14827j
                r13 = 6656(0x1a00, float:9.327E-42)
                Rb.I.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    @Override // Zb.f, Zb.g
    public final void a(O0.i r42, int r43, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r44, W8.d r45, boolean r46, java.lang.String r47, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> r48, p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r49, boolean r50, p506z0.InterfaceC6988n r51, int r52) {
            r41 = this;
            r2 = r41
            r4 = r43
            r3 = r44
            r7 = r48
            r8 = r49
            r10 = r51
            java.lang.String r0 = "modifier"
            r1 = r42
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "gridType"
            r5 = r45
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "onClicked"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "onLongClicked"
            kotlin.jvm.internal.l.g(r8, r0)
            r0 = -1198759190(0xffffffffb88c62ea, float:-6.6941444E-5)
            r10.P(r0)
            java.lang.Object r0 = r3.get(r4)
            r9 = r0
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            boolean r0 = r9 instanceof com.apple.android.music.mediaapi.models.EditorialElement
            if (r0 == 0) goto L5dd
            r0 = -791985689(0xffffffffd0cb41e7, float:-2.728075E10)
            r10.P(r0)
            r0 = r3
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r3 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r0, r1)
            r3.<init>(r1)
            java.util.Iterator r0 = r0.iterator()
        L52:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L82
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            java.util.Map r5 = r1.getRelationships()
            if (r5 == 0) goto L7e
            java.lang.String r11 = "contents"
            java.lang.Object r5 = r5.get(r11)
            com.apple.android.music.mediaapi.models.internals.Relationship r5 = (com.apple.android.music.mediaapi.models.internals.Relationship) r5
            if (r5 == 0) goto L7e
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getEntities()
            if (r5 == 0) goto L7e
            java.lang.Object r5 = p042bi.n.S(r5)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            if (r5 != 0) goto L7d
            goto L7e
        L7d:
            r1 = r5
        L7e:
            r3.add(r1)
            goto L52
        L82:
            java.lang.Object r0 = r3.get(r4)
            r5 = r0
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            java.lang.String r0 = r9.getImageUrl()
            r11 = 2
            r12 = 0
            r13 = 0
            r14 = 1
            if (r0 != 0) goto La1
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r0 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.SUBSCRIPTION_HERO
            java.lang.String r0 = com.apple.android.music.mediaapi.models.MediaEntity.getEditorialArtworkImageUrl$default(r5, r0, r13, r11, r12)
            if (r0 != 0) goto La1
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r0 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.SUBSCRIPTION_COVER
            java.lang.String r0 = r5.getEditorialArtworkImageUrl(r0, r14)
        La1:
            r15 = r0
            java.lang.String r0 = r5.getArtworkBGColor()
            if (r0 == 0) goto Lb6
            int r0 = com.apple.android.music.utils.F.o(r0)
            long r0 = F3.m.c(r0)
            V0.y r13 = new V0.y
            r13.<init>(r0)
            goto Lb7
        Lb6:
            r13 = r12
        Lb7:
            z0.E1 r0 = p312p1.C5675o0.l
            java.lang.Object r0 = r10.y(r0)
            d1.a r0 = (p069d1.a) r0
            O0.i$a r16 = O0.i.a.f14365a
            r1 = 528677884(0x1f82fbfc, float:5.5474015E-20)
            r10.P(r1)
            java.lang.Object r1 = r10.A()
            r23 = r9
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r9) goto Ld5
            Q.l r1 = H4.b.b(r10)
        Ld5:
            r17 = r1
            Q.k r17 = (Q.k) r17
            r10.J()
            r1 = 528671045(0x1f82e145, float:5.542982E-20)
            r10.P(r1)
            boolean r1 = r10.C(r0)
            r18 = 29360128(0x1c00000, float:7.052966E-38)
            r18 = r52 & r18
            r19 = 12582912(0xc00000, float:1.7632415E-38)
            r12 = r18 ^ r19
            r11 = 8388608(0x800000, float:1.1754944E-38)
            if (r12 <= r11) goto Lf8
            boolean r12 = r10.O(r8)
            if (r12 != 0) goto Lfc
        Lf8:
            r12 = r52 & r19
            if (r12 != r11) goto Lfe
        Lfc:
            r11 = r14
            goto Lff
        Lfe:
            r11 = 0
        Lff:
            r1 = r1 | r11
            r11 = r52 & 112(0x70, float:1.57E-43)
            r11 = r11 ^ 48
            r12 = 32
            if (r11 <= r12) goto L10e
            boolean r18 = r10.e(r4)
            if (r18 != 0) goto L111
        L10e:
            r46 = r14
            goto L114
        L111:
            r46 = r14
            goto L118
        L114:
            r14 = r52 & 48
            if (r14 != r12) goto L11b
        L118:
            r14 = r46
            goto L11c
        L11b:
            r14 = 0
        L11c:
            r1 = r1 | r14
            boolean r14 = r10.C(r3)
            r1 = r1 | r14
            java.lang.Object r14 = r10.A()
            if (r1 != 0) goto L12a
            if (r14 != r9) goto L132
        L12a:
            O9.b r14 = new O9.b
            r14.<init>(r0, r8, r4, r3)
            r10.t(r14)
        L132:
            r20 = r14
            oi.a r20 = (p308oi.a) r20
            r10.J()
            r0 = 528665904(0x1f82cd30, float:5.5396596E-20)
            r10.P(r0)
            r0 = 3670016(0x380000, float:5.142788E-39)
            r0 = r52 & r0
            r1 = 1572864(0x180000, float:2.204052E-39)
            r0 = r0 ^ r1
            r8 = 1048576(0x100000, float:1.469368E-39)
            if (r0 <= r8) goto L150
            boolean r0 = r10.O(r7)
            if (r0 != 0) goto L154
        L150:
            r0 = r52 & r1
            if (r0 != r8) goto L157
        L154:
            r0 = r46
            goto L158
        L157:
            r0 = 0
        L158:
            if (r11 <= r12) goto L160
            boolean r1 = r10.e(r4)
            if (r1 != 0) goto L164
        L160:
            r1 = r52 & 48
            if (r1 != r12) goto L167
        L164:
            r1 = r46
            goto L168
        L167:
            r1 = 0
        L168:
            r0 = r0 | r1
            boolean r1 = r10.C(r3)
            r0 = r0 | r1
            r1 = 1879048192(0x70000000, float:1.5845633E29)
            r1 = r52 & r1
            r30 = 805306368(0x30000000, float:4.656613E-10)
            r8 = r1 ^ r30
            r14 = 536870912(0x20000000, float:1.0842022E-19)
            if (r8 <= r14) goto L180
            boolean r1 = r10.O(r2)
            if (r1 != 0) goto L184
        L180:
            r1 = r52 & r30
            if (r1 != r14) goto L187
        L184:
            r1 = r46
            goto L188
        L187:
            r1 = 0
        L188:
            r0 = r0 | r1
            boolean r1 = r10.C(r5)
            r0 = r0 | r1
            java.lang.Object r1 = r10.A()
            if (r0 != 0) goto L199
            if (r1 != r9) goto L197
            goto L199
        L197:
            r3 = r5
            goto L1aa
        L199:
            O9.c r0 = new O9.c
            r1 = r4
            r4 = r2
            r2 = r1
            r1 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r3 = r4
            r4 = r2
            r2 = r3
            r3 = r5
            r10.t(r0)
            r1 = r0
        L1aa:
            r21 = r1
            oi.a r21 = (p308oi.a) r21
            r10.J()
            r18 = 0
            r19 = 0
            r22 = 444(0x1bc, float:6.22E-43)
            O0.i r7 = K.U.d(r16, r17, r18, r19, r20, r21, r22)
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r23.getAttributes()
            if (r0 == 0) goto L1d0
            java.lang.String r0 = r0.getEditorialElementKind()
            if (r0 == 0) goto L1d0
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L1d1
        L1d0:
            r0 = 0
        L1d1:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r3.getAttributes()
            if (r1 == 0) goto L1eb
            java.util.Map r1 = r1.getEditorialVideo()
            if (r1 == 0) goto L1eb
            boolean r1 = r1.isEmpty()
            r1 = r1 ^ 1
            r5 = r46
            if (r1 != r5) goto L1e9
            r1 = r5
            goto L1ee
        L1e9:
            r1 = 0
            goto L1ee
        L1eb:
            r5 = r46
            goto L1e9
        L1ee:
            z0.E1 r5 = Rb.n.f17014i
            java.lang.Object r5 = r10.y(r5)
            N8.q r5 = (N8.q) r5
            N8.d r5 = r5.getMetricImpressionLogger()
            r31 = 458752(0x70000, float:6.42848E-40)
            r32 = 196608(0x30000, float:2.75506E-40)
            r50 = r9
            if (r0 != 0) goto L203
            goto L20b
        L203:
            int r9 = r0.intValue()
            r12 = 317(0x13d, float:4.44E-43)
            if (r9 == r12) goto L216
        L20b:
            if (r0 != 0) goto L20e
            goto L22d
        L20e:
            int r9 = r0.intValue()
            r12 = 320(0x140, float:4.48E-43)
            if (r9 != r12) goto L22d
        L216:
            r0 = r8
            r8 = r1
            r1 = r0
            r9 = r5
            r0 = r7
            r21 = r11
            r6 = r13
            r24 = r14
            r5 = r15
            r7 = 32
            r14 = 131072(0x20000, float:1.83671E-40)
            r33 = 0
            r15 = r50
            r13 = r2
            r11 = r10
            goto L376
        L22d:
            if (r0 != 0) goto L232
        L22f:
            r11 = r10
            goto L36b
        L232:
            int r0 = r0.intValue()
            r9 = 394(0x18a, float:5.52E-43)
            if (r0 != r9) goto L22f
            r0 = -788644478(0xffffffffd0fe3d82, float:-3.412355E10)
            r10.P(r0)
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r23.getAttributes()
            if (r0 == 0) goto L24c
            java.lang.String r0 = r0.getDesignTag()
            if (r0 != 0) goto L256
        L24c:
            java.lang.String r0 = r3.getShortName()
            if (r0 != 0) goto L256
            java.lang.String r0 = r3.getTitle()
        L256:
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r23.getAttributes()
            if (r9 == 0) goto L261
            java.lang.String r12 = r9.getDesignBadge()
            goto L262
        L261:
            r12 = 0
        L262:
            z0.E1 r9 = Rb.n.f17008c
            java.lang.Object r9 = r10.y(r9)
            bc.l r9 = (p036bc.l) r9
            float r9 = r9.f35830p
            boolean r18 = r3.isExplicit()
            boolean r19 = r23.isFavorite()
            int r20 = com.apple.android.music.utils.C4170q0.c(r3)
            r25 = 0
            r27 = 0
            r16 = r9
            r17 = 32
            r9 = 0
            r21 = r11
            r11 = 0
            r22 = r8
            r8 = r12
            r12 = 0
            r24 = r14
            r14 = 0
            r26 = r17
            r17 = 0
            r28 = r21
            r21 = 0
            r29 = r22
            r22 = 0
            r33 = r23
            r23 = 0
            r34 = r24
            r24 = 0
            r35 = r28
            r28 = 0
            r36 = r29
            r29 = 509108(0x7c4b4, float:7.13412E-40)
            r42 = r15
            r15 = r13
            r13 = r42
            r38 = r50
            r42 = r5
            r26 = r10
            r6 = r34
            r5 = r35
            r10 = r0
            r34 = r1
            r0 = r33
            r1 = r36
            r33 = 0
            Vb.x0.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            r11 = r26
            java.lang.String r12 = r0.getId()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r4)
            r7 = 528774369(0x1f8474e1, float:5.6097534E-20)
            r11.P(r7)
            boolean r7 = r11.C(r0)
            if (r1 <= r6) goto L2df
            boolean r1 = r11.O(r2)
            if (r1 != 0) goto L2e3
        L2df:
            r1 = r52 & r30
            if (r1 != r6) goto L2e5
        L2e3:
            r1 = 1
            goto L2e7
        L2e5:
            r1 = r33
        L2e7:
            r1 = r1 | r7
            boolean r6 = r11.C(r3)
            r1 = r1 | r6
            r7 = 32
            if (r5 <= r7) goto L2f7
            boolean r5 = r11.e(r4)
            if (r5 != 0) goto L2fb
        L2f7:
            r5 = r52 & 48
            if (r5 != r7) goto L2fd
        L2fb:
            r5 = 1
            goto L2ff
        L2fd:
            r5 = r33
        L2ff:
            r1 = r1 | r5
            boolean r5 = r11.O(r10)
            r1 = r1 | r5
            r5 = r52 & r31
            r5 = r5 ^ r32
            r14 = 131072(0x20000, float:1.83671E-40)
            r6 = r47
            if (r5 <= r14) goto L315
            boolean r7 = r11.O(r6)
            if (r7 != 0) goto L319
        L315:
            r7 = r52 & r32
            if (r7 != r14) goto L31b
        L319:
            r7 = 1
            goto L31d
        L31b:
            r7 = r33
        L31d:
            r1 = r1 | r7
            if (r5 <= r14) goto L326
            boolean r5 = r11.O(r6)
            if (r5 != 0) goto L32a
        L326:
            r5 = r52 & r32
            if (r5 != r14) goto L32d
        L32a:
            r37 = 1
            goto L32f
        L32d:
            r37 = r33
        L32f:
            r1 = r1 | r37
            r8 = r34
            boolean r5 = r11.c(r8)
            r1 = r1 | r5
            r9 = r42
            boolean r5 = r11.C(r9)
            r1 = r1 | r5
            java.lang.Object r5 = r11.A()
            if (r1 != 0) goto L349
            r15 = r38
            if (r5 != r15) goto L35c
        L349:
            r23 = r0
            O9.d$b r0 = new O9.d$b
            r5 = r10
            r10 = 0
            r1 = r23
            com.apple.android.music.mediaapi.models.EditorialElement r1 = (com.apple.android.music.mediaapi.models.EditorialElement) r1
            r7 = r47
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.t(r0)
            r5 = r0
        L35c:
            oi.p r5 = (p308oi.p) r5
            r11.J()
            p506z0.V.f(r12, r13, r5, r11)
            r11.J()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto L5d9
        L36b:
            r0 = -787160291(0xffffffffd114e31d, float:-3.9966593E10)
            r11.P(r0)
            r11.J()
            goto L5d9
        L376:
            r2 = -790318695(0xffffffffd0e4b199, float:-3.0694754E10)
            r11.P(r2)
            int r2 = r3.getContentType()
            r4 = 3
            r10 = 27
            r12 = 14
            if (r2 == r4) goto L398
            r4 = 5
            if (r2 == r4) goto L398
            r4 = 1
            if (r2 == r4) goto L398
            r4 = 42
            if (r2 == r4) goto L398
            r4 = 2
            if (r2 == r4) goto L398
            if (r2 == r12) goto L398
            if (r2 != r10) goto L39a
        L398:
            r4 = 0
            goto L3a3
        L39a:
            kotlin.Pair r2 = new kotlin.Pair
            r4 = 0
            r2.<init>(r4, r4)
            r42 = r5
            goto L3c6
        L3a3:
            java.lang.String r2 = r3.getImageUrl()
            java.lang.String r16 = r3.getArtworkBGColor()
            if (r16 == 0) goto L3bd
            int r16 = com.apple.android.music.utils.F.o(r16)
            r42 = r5
            long r4 = F3.m.c(r16)
            V0.y r7 = new V0.y
            r7.<init>(r4)
            goto L3c0
        L3bd:
            r42 = r5
            r7 = 0
        L3c0:
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r2, r7)
            r2 = r4
        L3c6:
            java.lang.Object r4 = r2.component1()
            r7 = r4
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r2 = r2.component2()
            V0.y r2 = (V0.C2558y) r2
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r23.getAttributes()
            if (r4 == 0) goto L3e2
            java.lang.String r4 = r4.getDesignTag()
            if (r4 != 0) goto L3e0
            goto L3e2
        L3e0:
            r5 = r4
            goto L3e7
        L3e2:
            java.lang.String r4 = r3.getTitle()
            goto L3e0
        L3e7:
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r23.getAttributes()
            if (r4 == 0) goto L3f2
            java.lang.String r4 = r4.getDesignBadge()
            goto L3f3
        L3f2:
            r4 = 0
        L3f3:
            int r14 = r3.getContentType()
            r10 = 30
            if (r14 != r10) goto L424
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r3.getAttributes()
            if (r10 == 0) goto L40d
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r10 = r10.getEditorialNotes()
            if (r10 == 0) goto L40d
            java.lang.String r10 = r10.getTagline()
            if (r10 != 0) goto L4ee
        L40d:
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r3.getAttributes()
            if (r10 == 0) goto L421
            java.lang.String[] r10 = r10.getGenreNames()
            if (r10 == 0) goto L421
            java.lang.Object r10 = p042bi.n.S(r10)
            java.lang.String r10 = (java.lang.String) r10
            goto L4ee
        L421:
            r10 = 0
            goto L4ee
        L424:
            r10 = 6
            if (r14 != r10) goto L43b
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r3.getAttributes()
            if (r10 == 0) goto L421
            java.lang.String[] r10 = r10.getGenreNames()
            if (r10 == 0) goto L421
            java.lang.Object r10 = p042bi.n.S(r10)
            java.lang.String r10 = (java.lang.String) r10
            goto L4ee
        L43b:
            r10 = 9
            if (r14 != r10) goto L463
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r3.getAttributes()
            if (r10 == 0) goto L451
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r10 = r10.getEditorialNotes()
            if (r10 == 0) goto L451
            java.lang.String r10 = r10.getTagline()
            if (r10 != 0) goto L4ee
        L451:
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r3.getAttributes()
            if (r10 == 0) goto L421
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r10 = r10.getEditorialNotes()
            if (r10 == 0) goto L421
            java.lang.String r10 = r10.getStandard()
            goto L4ee
        L463:
            r10 = 33
            if (r14 != r10) goto L48b
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r3.getAttributes()
            if (r10 == 0) goto L479
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r10 = r10.getEditorialNotes()
            if (r10 == 0) goto L479
            java.lang.String r10 = r10.getTagline()
            if (r10 != 0) goto L4ee
        L479:
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r3.getAttributes()
            if (r10 == 0) goto L421
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r10 = r10.getEditorialNotes()
            if (r10 == 0) goto L421
            java.lang.String r10 = r10.getShort()
            goto L4ee
        L48b:
            r10 = 11
            if (r14 == r10) goto L4cc
            r10 = 12
            if (r14 != r10) goto L494
            goto L4cc
        L494:
            r10 = 8
            if (r14 == r10) goto L4a7
            r10 = 2
            if (r14 == r10) goto L4a7
            if (r14 == r12) goto L4a7
            r10 = 27
            if (r14 != r10) goto L4a2
            goto L4a7
        L4a2:
            java.lang.String r10 = r3.getSubtitle()
            goto L4ee
        L4a7:
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r3.getAttributes()
            if (r10 == 0) goto L4b3
            java.lang.String r10 = r10.getArtistName()
            if (r10 != 0) goto L4ee
        L4b3:
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r3.getAttributes()
            if (r10 == 0) goto L4be
            java.lang.String r10 = r10.getUploadingArtistName()
            goto L4bf
        L4be:
            r10 = 0
        L4bf:
            if (r10 != 0) goto L4ee
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r3.getAttributes()
            if (r10 == 0) goto L421
            java.lang.String r10 = r10.getUploadingBrandName()
            goto L4ee
        L4cc:
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r3.getAttributes()
            if (r10 == 0) goto L4de
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r10 = r10.getEditorialNotes()
            if (r10 == 0) goto L4de
            java.lang.String r10 = r10.getTagline()
            if (r10 != 0) goto L4ee
        L4de:
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r3.getAttributes()
            if (r10 == 0) goto L421
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r10 = r10.getEditorialNotes()
            if (r10 == 0) goto L421
            java.lang.String r10 = r10.getShort()
        L4ee:
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r3.getAttributes()
            if (r12 == 0) goto L501
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r12 = r12.getEditorialNotes()
            if (r12 == 0) goto L501
            java.lang.String r12 = r12.getShort()
        L4fe:
            r14 = r3
            r3 = r10
            goto L503
        L501:
            r12 = 0
            goto L4fe
        L503:
            int r10 = com.apple.android.music.utils.C4170q0.c(r14)
            r17 = r9
            r9 = 0
            r36 = r1
            r1 = r4
            r4 = r12
            r12 = 0
            r39 = r8
            r16 = r14
            r50 = r15
            r40 = r17
            r15 = r24
            r14 = r36
            r37 = 1
            r8 = r2
            r2 = r5
            r5 = r42
            Vb.q0.b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r5 = r2
            java.lang.String r12 = r23.getId()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r43)
            r1 = 528724609(0x1f83b281, float:5.577597E-20)
            r11.P(r1)
            r1 = r23
            boolean r2 = r11.C(r1)
            if (r14 <= r15) goto L541
            boolean r3 = r11.O(r13)
            if (r3 != 0) goto L545
        L541:
            r3 = r52 & r30
            if (r3 != r15) goto L548
        L545:
            r3 = r37
            goto L54a
        L548:
            r3 = r33
        L54a:
            r2 = r2 | r3
            r3 = r16
            boolean r4 = r11.C(r3)
            r2 = r2 | r4
            r4 = r21
            r7 = 32
            if (r4 <= r7) goto L561
            r4 = r43
            boolean r6 = r11.e(r4)
            if (r6 != 0) goto L567
            goto L563
        L561:
            r4 = r43
        L563:
            r6 = r52 & 48
            if (r6 != r7) goto L56a
        L567:
            r6 = r37
            goto L56c
        L56a:
            r6 = r33
        L56c:
            r2 = r2 | r6
            boolean r6 = r11.O(r5)
            r2 = r2 | r6
            r6 = r52 & r31
            r6 = r6 ^ r32
            r14 = 131072(0x20000, float:1.83671E-40)
            r7 = r47
            if (r6 <= r14) goto L582
            boolean r8 = r11.O(r7)
            if (r8 != 0) goto L586
        L582:
            r8 = r52 & r32
            if (r8 != r14) goto L589
        L586:
            r8 = r37
            goto L58b
        L589:
            r8 = r33
        L58b:
            r2 = r2 | r8
            if (r6 <= r14) goto L594
            boolean r6 = r11.O(r7)
            if (r6 != 0) goto L59b
        L594:
            r6 = r52 & r32
            if (r6 != r14) goto L599
            goto L59b
        L599:
            r37 = r33
        L59b:
            r2 = r2 | r37
            r8 = r39
            boolean r6 = r11.c(r8)
            r2 = r2 | r6
            r9 = r40
            boolean r6 = r11.C(r9)
            r2 = r2 | r6
            java.lang.Object r6 = r11.A()
            if (r2 != 0) goto L5b5
            r15 = r50
            if (r6 != r15) goto L5b7
        L5b5:
            r2 = r0
            goto L5b9
        L5b7:
            r13 = r0
            goto L5cc
        L5b9:
            O9.d$a r0 = new O9.d$a
            r10 = 0
            com.apple.android.music.mediaapi.models.EditorialElement r1 = (com.apple.android.music.mediaapi.models.EditorialElement) r1
            r7 = r47
            r6 = r13
            r13 = r2
            r2 = r6
            r6 = r47
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.t(r0)
            r6 = r0
        L5cc:
            oi.p r6 = (p308oi.p) r6
            r11.J()
            p506z0.V.f(r12, r13, r6, r11)
            r11.J()
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L5d9:
            r11.J()
            goto L5ff
        L5dd:
            r11 = r10
            r0 = -787018156(0xffffffffd1170e54, float:-4.054878E10)
            r11.P(r0)
            r0 = 2147483646(0x7ffffffe, float:NaN)
            r0 = r52 & r0
            r2 = r43
            r6 = r47
            r7 = r48
            r9 = r50
            r4 = r5
            r5 = r46
            r11 = r0
            r0 = r41
            super.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r51.J()
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L5ff:
            r51.J()
            return
    }
}
