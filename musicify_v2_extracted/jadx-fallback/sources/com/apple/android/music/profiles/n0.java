package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class n0 extends Zb.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.Set<java.lang.String> f47801a = null;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.ProfileLockupFactory$Lockup$1$1", f = "ProfileLockupFactory.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f47802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.n0 f47803b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f47804c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f47805d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ N8.d f47806e;

        public a(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.profiles.n0 r2, int r3, java.lang.String r4, N8.d r5, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles.n0.a> r6) {
                r0 = this;
                r0.f47802a = r1
                r0.f47803b = r2
                r0.f47804c = r3
                r0.f47805d = r4
                r0.f47806e = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                com.apple.android.music.profiles.n0$a r0 = new com.apple.android.music.profiles.n0$a
                java.lang.String r4 = r7.f47805d
                N8.d r5 = r7.f47806e
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r7.f47802a
                com.apple.android.music.profiles.n0 r2 = r7.f47803b
                int r3 = r7.f47804c
                r6 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.profiles.n0$a r0 = (com.apple.android.music.profiles.n0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r15)
                com.apple.android.music.mediaapi.models.MediaEntity r15 = r14.f47802a
                java.lang.String r0 = r15.getId()
                java.util.Set<java.lang.String> r1 = com.apple.android.music.profiles.n0.f47801a
                com.apple.android.music.profiles.n0 r1 = r14.f47803b
                r1.getClass()
                java.lang.String r2 = Zb.f.c(r15)
                int r3 = r15.getContentType()
                java.lang.String r4 = r15.getKind()
                java.lang.String r5 = r15.getTitle()
                N8.d r10 = r14.f47806e
                r11 = 0
                r12 = 0
                int r1 = r14.f47804c
                java.lang.String r6 = r14.f47805d
                r7 = 0
                r8 = 0
                r9 = 0
                r13 = 6784(0x1a80, float:9.506E-42)
                Rb.I.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    static {
            java.lang.String r0 = "latest-releases"
            java.util.Set r0 = G.b.m(r0)
            com.apple.android.music.profiles.n0.f47801a = r0
            return
    }

    @Override // Zb.f, Zb.g
    public final void a(O0.i r31, int r32, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r33, W8.d r34, boolean r35, java.lang.String r36, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> r37, p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r38, boolean r39, p506z0.InterfaceC6988n r40, int r41) {
            r30 = this;
            r2 = r32
            r3 = r33
            r7 = r37
            r8 = r38
            r10 = r40
            java.lang.String r0 = "modifier"
            r1 = r31
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "gridType"
            r4 = r34
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "onClicked"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "onLongClicked"
            kotlin.jvm.internal.l.g(r8, r0)
            r0 = 724058291(0x2b2840b3, float:5.977538E-13)
            r10.P(r0)
            java.lang.Object r0 = r3.get(r2)
            r13 = r0
            com.apple.android.music.mediaapi.models.MediaEntity r13 = (com.apple.android.music.mediaapi.models.MediaEntity) r13
            boolean r14 = r13 instanceof com.apple.android.music.mediaapi.models.EditorialElement
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            r16 = 1879048192(0x70000000, float:1.5845633E29)
            java.lang.String r0 = "contents"
            r17 = 805306368(0x30000000, float:4.656613E-10)
            if (r14 == 0) goto L30a
            r11 = 1263193280(0x4b4accc0, float:1.3290688E7)
            r10.P(r11)
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r13.getAttributes()
            if (r11 == 0) goto L5b
            java.lang.String r11 = r11.getEditorialElementKind()
            if (r11 == 0) goto L5b
            int r11 = java.lang.Integer.parseInt(r11)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            goto L5c
        L5b:
            r11 = 0
        L5c:
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r5 = new java.util.ArrayList
            r9 = 10
            int r9 = p042bi.p.A(r3, r9)
            r5.<init>(r9)
            java.util.Iterator r3 = r3.iterator()
        L6d:
            boolean r9 = r3.hasNext()
            if (r9 == 0) goto La6
            java.lang.Object r9 = r3.next()
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            boolean r6 = r9 instanceof com.apple.android.music.mediaapi.models.EditorialElement
            if (r6 == 0) goto L81
            r6 = r9
            com.apple.android.music.mediaapi.models.EditorialElement r6 = (com.apple.android.music.mediaapi.models.EditorialElement) r6
            goto L82
        L81:
            r6 = 0
        L82:
            if (r6 == 0) goto La2
            java.util.Map r6 = r6.getRelationships()
            if (r6 == 0) goto La2
            java.lang.Object r6 = r6.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r6 = (com.apple.android.music.mediaapi.models.internals.Relationship) r6
            if (r6 == 0) goto La2
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getEntities()
            if (r6 == 0) goto La2
            java.lang.Object r6 = p042bi.n.S(r6)
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            if (r6 != 0) goto La1
            goto La2
        La1:
            r9 = r6
        La2:
            r5.add(r9)
            goto L6d
        La6:
            java.lang.Object r3 = r5.get(r2)
            r6 = r3
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            r9 = 320(0x140, float:4.48E-43)
            r3 = 317(0x13d, float:4.44E-43)
            if (r11 != 0) goto Lb4
            goto Lba
        Lb4:
            int r12 = r11.intValue()
            if (r12 == r3) goto Lc3
        Lba:
            if (r11 != 0) goto Lbd
            goto Lcd
        Lbd:
            int r12 = r11.intValue()
            if (r12 != r9) goto Lcd
        Lc3:
            r12 = 32
            r21 = r0
            r4 = r5
            r0 = r8
            r8 = r7
            r7 = r30
            goto Lf6
        Lcd:
            r3 = 1265601763(0x4b6f8ce3, float:1.5699171E7)
            r10.P(r3)
            r3 = 2147482750(0x7ffffc7e, float:NaN)
            r11 = r41 & r3
            r6 = r36
            r9 = r39
            r21 = r0
            r3 = r5
            r12 = 32
            r0 = r30
            r5 = r35
            r0.f(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r7 = r0
            r10.J()
            r18 = r13
            r13 = 536870912(0x20000000, float:1.0842022E-19)
            r19 = 1
            r20 = 0
            goto L302
        Lf6:
            r1 = 1263686180(0x4b525224, float:1.3783588E7)
            r10.P(r1)
            z0.E1 r1 = p312p1.C5675o0.l
            java.lang.Object r1 = r10.y(r1)
            d1.a r1 = (p069d1.a) r1
            java.lang.String r5 = r6.getArtworkBGColor()
            if (r5 == 0) goto L11c
            int r5 = com.apple.android.music.utils.F.o(r5)
            r18 = r4
            long r3 = F3.m.c(r5)
            V0.y r5 = new V0.y
            r5.<init>(r3)
            r22 = r5
            goto L120
        L11c:
            r18 = r4
            r22 = 0
        L120:
            O0.i$a r23 = O0.i.a.f14365a
            r3 = -236306267(0xfffffffff1ea40a5, float:-2.3199246E30)
            r10.P(r3)
            java.lang.Object r3 = r10.A()
            if (r3 != r15) goto L132
            Q.l r3 = H4.b.b(r10)
        L132:
            r24 = r3
            Q.k r24 = (Q.k) r24
            r10.J()
            r3 = -236314106(0xfffffffff1ea2206, float:-2.31874E30)
            r10.P(r3)
            boolean r3 = r10.C(r1)
            r4 = 29360128(0x1c00000, float:7.052966E-38)
            r4 = r41 & r4
            r5 = 12582912(0xc00000, float:1.7632415E-38)
            r4 = r4 ^ r5
            r31 = r5
            r5 = 8388608(0x800000, float:1.1754944E-38)
            if (r4 <= r5) goto L156
            boolean r4 = r10.O(r0)
            if (r4 != 0) goto L15a
        L156:
            r4 = r41 & r31
            if (r4 != r5) goto L15c
        L15a:
            r4 = 1
            goto L15d
        L15c:
            r4 = 0
        L15d:
            r3 = r3 | r4
            r4 = r41 & 112(0x70, float:1.57E-43)
            r4 = r4 ^ 48
            if (r4 <= r12) goto L16a
            boolean r5 = r10.e(r2)
            if (r5 != 0) goto L16e
        L16a:
            r5 = r41 & 48
            if (r5 != r12) goto L170
        L16e:
            r5 = 1
            goto L171
        L170:
            r5 = 0
        L171:
            r3 = r3 | r5
            r5 = r18
            boolean r18 = r10.C(r5)
            r3 = r3 | r18
            java.lang.Object r9 = r10.A()
            if (r3 != 0) goto L187
            if (r9 != r15) goto L183
            goto L187
        L183:
            r3 = r5
            r0 = r9
            r9 = r4
            goto L198
        L187:
            com.apple.android.music.profiles.g0 r0 = new com.apple.android.music.profiles.g0
            r3 = r5
            r5 = 0
            r9 = r4
            r4 = r3
            r3 = r2
            r2 = r38
            r0.<init>(r1, r2, r3, r4, r5)
            r2 = r3
            r3 = r4
            r10.t(r0)
        L198:
            r27 = r0
            oi.a r27 = (p308oi.a) r27
            r10.J()
            r0 = -236320023(0xfffffffff1ea0ae9, float:-2.3178458E30)
            r10.P(r0)
            r0 = 3670016(0x380000, float:5.142788E-39)
            r0 = r41 & r0
            r1 = 1572864(0x180000, float:2.204052E-39)
            r0 = r0 ^ r1
            r4 = 1048576(0x100000, float:1.469368E-39)
            if (r0 <= r4) goto L1b6
            boolean r0 = r10.O(r8)
            if (r0 != 0) goto L1ba
        L1b6:
            r0 = r41 & r1
            if (r0 != r4) goto L1bc
        L1ba:
            r0 = 1
            goto L1bd
        L1bc:
            r0 = 0
        L1bd:
            if (r9 <= r12) goto L1c5
            boolean r1 = r10.e(r2)
            if (r1 != 0) goto L1c9
        L1c5:
            r1 = r41 & 48
            if (r1 != r12) goto L1cb
        L1c9:
            r9 = 1
            goto L1cc
        L1cb:
            r9 = 0
        L1cc:
            r0 = r0 | r9
            boolean r1 = r10.C(r3)
            r0 = r0 | r1
            r1 = r41 & r16
            r1 = r1 ^ r17
            r9 = 536870912(0x20000000, float:1.0842022E-19)
            if (r1 <= r9) goto L1e0
            boolean r1 = r10.O(r7)
            if (r1 != 0) goto L1e4
        L1e0:
            r1 = r41 & r17
            if (r1 != r9) goto L1e6
        L1e4:
            r1 = 1
            goto L1e7
        L1e6:
            r1 = 0
        L1e7:
            r0 = r0 | r1
            boolean r1 = r10.C(r6)
            r0 = r0 | r1
            java.lang.Object r1 = r10.A()
            if (r0 != 0) goto L1f8
            if (r1 != r15) goto L1f6
            goto L1f8
        L1f6:
            r5 = r6
            goto L204
        L1f8:
            com.apple.android.music.profiles.h0 r0 = new com.apple.android.music.profiles.h0
            r5 = r6
            r4 = r7
            r1 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r10.t(r0)
            r1 = r0
        L204:
            r28 = r1
            oi.a r28 = (p308oi.a) r28
            r10.J()
            r25 = 0
            r26 = 0
            r29 = 444(0x1bc, float:6.22E-43)
            O0.i r0 = K.U.d(r23, r24, r25, r26, r27, r28, r29)
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r13.getAttributes()
            if (r1 == 0) goto L220
            java.lang.String r1 = r1.getDesignBadge()
            goto L221
        L220:
            r1 = 0
        L221:
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r13.getAttributes()
            if (r2 == 0) goto L22d
            java.lang.String r2 = r2.getDesignTag()
            if (r2 != 0) goto L231
        L22d:
            java.lang.String r2 = r5.getTitle()
        L231:
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r13.getAttributes()
            if (r3 == 0) goto L23c
            java.lang.String r3 = r3.getDesignTag()
            goto L23d
        L23c:
            r3 = 0
        L23d:
            if (r3 != 0) goto L244
            java.lang.String r3 = r5.getSubtitle()
            goto L245
        L244:
            r3 = 0
        L245:
            java.lang.String r4 = r5.getType()
            com.apple.android.music.mediaapi.models.Type r6 = com.apple.android.music.mediaapi.models.Type.STATIONS
            java.lang.String r6 = r6.getType()
            boolean r4 = kotlin.jvm.internal.l.c(r4, r6)
            if (r4 == 0) goto L289
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r13.getAttributes()
            if (r4 == 0) goto L260
            java.lang.String r4 = r4.getDesignTag()
            goto L261
        L260:
            r4 = 0
        L261:
            if (r4 != 0) goto L29a
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r5.getAttributes()
            if (r4 == 0) goto L26e
            java.lang.String r4 = r4.getKind()
            goto L26f
        L26e:
            r4 = 0
        L26f:
            java.lang.String r6 = "editorial"
            boolean r4 = kotlin.jvm.internal.l.c(r4, r6)
            if (r4 == 0) goto L278
            goto L29a
        L278:
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r5.getAttributes()
            if (r4 == 0) goto L29a
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r4 = r4.getEditorialNotes()
            if (r4 == 0) goto L29a
            java.lang.String r4 = r4.getShort()
            goto L29b
        L289:
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r5.getAttributes()
            if (r4 == 0) goto L29a
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r4 = r4.getEditorialNotes()
            if (r4 == 0) goto L29a
            java.lang.String r4 = r4.getShort()
            goto L29b
        L29a:
            r4 = 0
        L29b:
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r6 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.SUBSCRIPTION_HERO
            r7 = 2
            r8 = 0
            r9 = 0
            java.lang.String r6 = com.apple.android.music.mediaapi.models.MediaEntity.getEditorialArtworkImageUrl$default(r5, r6, r8, r7, r9)
            if (r6 != 0) goto L2ac
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r6 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.SUBSCRIPTION_COVER
            java.lang.String r6 = com.apple.android.music.mediaapi.models.MediaEntity.getEditorialArtworkImageUrl$default(r5, r6, r8, r7, r9)
        L2ac:
            if (r11 != 0) goto L2af
            goto L2b7
        L2af:
            int r8 = r11.intValue()
            r9 = 317(0x13d, float:4.44E-43)
            if (r8 == r9) goto L2c3
        L2b7:
            if (r11 != 0) goto L2bb
        L2b9:
            r9 = 1
            goto L2de
        L2bb:
            int r8 = r11.intValue()
            r9 = 320(0x140, float:4.48E-43)
            if (r8 != r9) goto L2b9
        L2c3:
            int r8 = r5.getContentType()
            r9 = 1
            if (r8 == r9) goto L2e0
            if (r8 == r7) goto L2e0
            r7 = 3
            if (r8 == r7) goto L2e0
            r7 = 5
            if (r8 == r7) goto L2e0
            r7 = 14
            if (r8 == r7) goto L2e0
            r7 = 27
            if (r8 == r7) goto L2e0
            r7 = 42
            if (r8 == r7) goto L2e0
        L2de:
            r7 = 0
            goto L2e4
        L2e0:
            java.lang.String r7 = r5.getImageUrl()
        L2e4:
            int r5 = com.apple.android.music.utils.C4170q0.c(r5)
            r19 = r9
            r9 = 0
            r18 = r12
            r12 = 0
            r8 = r22
            r11 = r10
            r18 = r13
            r13 = 536870912(0x20000000, float:1.0842022E-19)
            r20 = 0
            r10 = r5
            r5 = r6
            r6 = r22
            Vb.q0.b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r10 = r11
            r10.J()
        L302:
            r10.J()
            r0 = r30
            r2 = r32
            goto L337
        L30a:
            r21 = r0
            r18 = r13
            r13 = 536870912(0x20000000, float:1.0842022E-19)
            r19 = 1
            r20 = 0
            r0 = 1266105947(0x4b773e5b, float:1.6203355E7)
            r10.P(r0)
            r0 = 2147483646(0x7ffffffe, float:NaN)
            r11 = r41 & r0
            r0 = r30
            r1 = r31
            r2 = r32
            r4 = r34
            r5 = r35
            r6 = r36
            r7 = r37
            r8 = r38
            r9 = r39
            r0.f(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r10.J()
        L337:
            z0.E1 r1 = Rb.n.f17014i
            java.lang.Object r1 = r10.y(r1)
            N8.q r1 = (N8.q) r1
            N8.d r5 = r1.getMetricImpressionLogger()
            if (r5 == 0) goto L3e9
            if (r14 == 0) goto L365
            java.util.Map r1 = r18.getRelationships()
            if (r1 == 0) goto L365
            r3 = r21
            java.lang.Object r1 = r1.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L365
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
            if (r1 == 0) goto L365
            java.lang.Object r1 = p042bi.n.S(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            if (r1 != 0) goto L367
        L365:
            r1 = r18
        L367:
            java.lang.String r7 = r1.getId()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            r3 = -236221805(0xfffffffff1eb8a93, float:-2.3326881E30)
            r10.P(r3)
            boolean r3 = r10.C(r1)
            r4 = r41 & r16
            r4 = r4 ^ r17
            if (r4 <= r13) goto L385
            boolean r4 = r10.O(r0)
            if (r4 != 0) goto L389
        L385:
            r4 = r41 & r17
            if (r4 != r13) goto L38c
        L389:
            r12 = r19
            goto L38e
        L38c:
            r12 = r20
        L38e:
            r3 = r3 | r12
            r4 = r41 & 112(0x70, float:1.57E-43)
            r4 = r4 ^ 48
            r12 = 32
            if (r4 <= r12) goto L39d
            boolean r4 = r10.e(r2)
            if (r4 != 0) goto L3a1
        L39d:
            r4 = r41 & 48
            if (r4 != r12) goto L3a4
        L3a1:
            r12 = r19
            goto L3a6
        L3a4:
            r12 = r20
        L3a6:
            r3 = r3 | r12
            r4 = 458752(0x70000, float:6.42848E-40)
            r4 = r41 & r4
            r6 = 196608(0x30000, float:2.75506E-40)
            r4 = r4 ^ r6
            r9 = 131072(0x20000, float:1.83671E-40)
            if (r4 <= r9) goto L3bb
            r4 = r36
            boolean r11 = r10.O(r4)
            if (r11 != 0) goto L3c1
            goto L3bd
        L3bb:
            r4 = r36
        L3bd:
            r6 = r41 & r6
            if (r6 != r9) goto L3c4
        L3c1:
            r12 = r19
            goto L3c6
        L3c4:
            r12 = r20
        L3c6:
            r3 = r3 | r12
            boolean r6 = r10.C(r5)
            r3 = r3 | r6
            java.lang.Object r6 = r10.A()
            if (r3 != 0) goto L3d4
            if (r6 != r15) goto L3e1
        L3d4:
            com.apple.android.music.profiles.n0$a r0 = new com.apple.android.music.profiles.n0$a
            r6 = 0
            r3 = r2
            r2 = r30
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r10.t(r0)
            r6 = r0
        L3e1:
            oi.p r6 = (p308oi.p) r6
            r10.J()
            p506z0.V.f(r7, r8, r6, r10)
        L3e9:
            r10.J()
            return
    }

    public final void f(O0.i r37, int r38, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r39, W8.d r40, boolean r41, java.lang.String r42, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> r43, p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r44, boolean r45, p506z0.InterfaceC6988n r46, int r47) {
            r36 = this;
            r2 = r38
            r3 = r39
            r6 = r42
            r8 = r44
            r9 = r45
            r12 = r47
            r0 = -2006311137(0xffffffff886a1f1f, float:-7.0453396E-34)
            r1 = r46
            z0.q r10 = r1.i(r0)
            r0 = r12 & 6
            r11 = r37
            if (r0 != 0) goto L26
            boolean r0 = r10.O(r11)
            if (r0 == 0) goto L23
            r0 = 4
            goto L24
        L23:
            r0 = 2
        L24:
            r0 = r0 | r12
            goto L27
        L26:
            r0 = r12
        L27:
            r1 = r12 & 48
            if (r1 != 0) goto L37
            boolean r1 = r10.e(r2)
            if (r1 == 0) goto L34
            r1 = 32
            goto L36
        L34:
            r1 = 16
        L36:
            r0 = r0 | r1
        L37:
            r1 = r12 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L47
            boolean r1 = r10.C(r3)
            if (r1 == 0) goto L44
            r1 = 256(0x100, float:3.59E-43)
            goto L46
        L44:
            r1 = 128(0x80, float:1.8E-43)
        L46:
            r0 = r0 | r1
        L47:
            r1 = r12 & 3072(0xc00, float:4.305E-42)
            r14 = r40
            if (r1 != 0) goto L59
            boolean r1 = r10.O(r14)
            if (r1 == 0) goto L56
            r1 = 2048(0x800, float:2.87E-42)
            goto L58
        L56:
            r1 = 1024(0x400, float:1.435E-42)
        L58:
            r0 = r0 | r1
        L59:
            r1 = r12 & 24576(0x6000, float:3.4438E-41)
            r15 = r41
            if (r1 != 0) goto L6b
            boolean r1 = r10.c(r15)
            if (r1 == 0) goto L68
            r1 = 16384(0x4000, float:2.2959E-41)
            goto L6a
        L68:
            r1 = 8192(0x2000, float:1.148E-41)
        L6a:
            r0 = r0 | r1
        L6b:
            r1 = 196608(0x30000, float:2.75506E-40)
            r1 = r1 & r12
            if (r1 != 0) goto L7c
            boolean r1 = r10.O(r6)
            if (r1 == 0) goto L79
            r1 = 131072(0x20000, float:1.83671E-40)
            goto L7b
        L79:
            r1 = 65536(0x10000, float:9.1835E-41)
        L7b:
            r0 = r0 | r1
        L7c:
            r1 = 1572864(0x180000, float:2.204052E-39)
            r1 = r1 & r12
            if (r1 != 0) goto L90
            r1 = r43
            boolean r5 = r10.C(r1)
            if (r5 == 0) goto L8c
            r5 = 1048576(0x100000, float:1.469368E-39)
            goto L8e
        L8c:
            r5 = 524288(0x80000, float:7.34684E-40)
        L8e:
            r0 = r0 | r5
            goto L92
        L90:
            r1 = r43
        L92:
            r5 = 12582912(0xc00000, float:1.7632415E-38)
            r5 = r5 & r12
            if (r5 != 0) goto La3
            boolean r5 = r10.C(r8)
            if (r5 == 0) goto La0
            r5 = 8388608(0x800000, float:1.1754944E-38)
            goto La2
        La0:
            r5 = 4194304(0x400000, float:5.877472E-39)
        La2:
            r0 = r0 | r5
        La3:
            r5 = 100663296(0x6000000, float:2.4074124E-35)
            r5 = r5 & r12
            if (r5 != 0) goto Lb4
            boolean r5 = r10.c(r9)
            if (r5 == 0) goto Lb1
            r5 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lb3
        Lb1:
            r5 = 33554432(0x2000000, float:9.403955E-38)
        Lb3:
            r0 = r0 | r5
        Lb4:
            r5 = 805306368(0x30000000, float:4.656613E-10)
            r5 = r5 & r12
            if (r5 != 0) goto Lcb
            r5 = r36
            boolean r17 = r10.O(r5)
            if (r17 == 0) goto Lc4
            r17 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lc6
        Lc4:
            r17 = 268435456(0x10000000, float:2.524355E-29)
        Lc6:
            r0 = r0 | r17
        Lc8:
            r17 = r0
            goto Lce
        Lcb:
            r5 = r36
            goto Lc8
        Lce:
            r0 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r17 & r0
            r4 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r4) goto Le4
            boolean r0 = r10.j()
            if (r0 != 0) goto Ldf
            goto Le4
        Ldf:
            r10.I()
            goto L406
        Le4:
            java.lang.Object r0 = r3.get(r2)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            java.lang.String r5 = r0.getType()
            java.util.Set<java.lang.String> r4 = com.apple.android.music.profiles.n0.f47801a
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            boolean r19 = p042bi.v.T(r4, r6)
            java.lang.String r4 = r0.getArtworkBGColor()
            r20 = 0
            if (r4 == 0) goto L110
            int r4 = com.apple.android.music.utils.F.o(r4)
            long r13 = F3.m.c(r4)
            V0.y r4 = new V0.y
            r4.<init>(r13)
            r18 = r4
        L10d:
            r4 = 536870912(0x20000000, float:1.0842022E-19)
            goto L113
        L110:
            r18 = r20
            goto L10d
        L113:
            z0.E1 r13 = p312p1.C5675o0.l
            java.lang.Object r13 = r10.y(r13)
            d1.a r13 = (p069d1.a) r13
            z0.E1 r14 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r14 = r10.y(r14)
            android.content.Context r14 = (android.content.Context) r14
            O0.i$a r22 = O0.i.a.f14365a
            r14 = 1908273373(0x71bdf0dd, float:1.8810833E30)
            r10.P(r14)
            java.lang.Object r14 = r10.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r14 != r7) goto L137
            Q.l r14 = J3.C1344j.c(r10)
        L137:
            r23 = r14
            Q.k r23 = (Q.k) r23
            r14 = 0
            r10.Y(r14)
            r4 = 1908267251(0x71bdd8f3, float:1.8801582E30)
            r10.P(r4)
            boolean r4 = r10.C(r13)
            r25 = 29360128(0x1c00000, float:7.052966E-38)
            r14 = r17 & r25
            r31 = 1
            r25 = r0
            r0 = 8388608(0x800000, float:1.1754944E-38)
            if (r14 != r0) goto L158
            r0 = r31
            goto L159
        L158:
            r0 = 0
        L159:
            r0 = r0 | r4
            r4 = r17 & 112(0x70, float:1.57E-43)
            r26 = r0
            r0 = 32
            if (r4 != r0) goto L165
            r0 = r31
            goto L166
        L165:
            r0 = 0
        L166:
            r0 = r26 | r0
            boolean r26 = r10.C(r3)
            r0 = r0 | r26
            r26 = r0
            java.lang.Object r0 = r10.A()
            if (r26 != 0) goto L178
            if (r0 != r7) goto L180
        L178:
            com.apple.android.music.profiles.i0 r0 = new com.apple.android.music.profiles.i0
            r0.<init>(r13, r8, r2, r3)
            r10.t(r0)
        L180:
            r26 = r0
            oi.a r26 = (p308oi.a) r26
            r0 = 0
            r10.Y(r0)
            r0 = 1908263156(0x71bdc8f4, float:1.8795393E30)
            r10.P(r0)
            r0 = 3670016(0x380000, float:5.142788E-39)
            r0 = r17 & r0
            r13 = 1048576(0x100000, float:1.469368E-39)
            if (r0 != r13) goto L19b
            r0 = r31
        L198:
            r13 = 32
            goto L19d
        L19b:
            r0 = 0
            goto L198
        L19d:
            if (r4 != r13) goto L1a2
            r13 = r31
            goto L1a3
        L1a2:
            r13 = 0
        L1a3:
            r0 = r0 | r13
            boolean r13 = r10.C(r3)
            r0 = r0 | r13
            r16 = 1879048192(0x70000000, float:1.5845633E29)
            r13 = r17 & r16
            r27 = r0
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            if (r13 != r0) goto L1b6
            r0 = r31
            goto L1b7
        L1b6:
            r0 = 0
        L1b7:
            r0 = r27 | r0
            boolean r13 = r10.O(r5)
            r0 = r0 | r13
            java.lang.Object r13 = r10.A()
            if (r0 != 0) goto L1cc
            if (r13 != r7) goto L1c7
            goto L1cc
        L1c7:
            r6 = r4
            r0 = r13
            r13 = r25
            goto L1d9
        L1cc:
            com.apple.android.music.profiles.j0 r0 = new com.apple.android.music.profiles.j0
            r6 = r4
            r13 = r25
            r4 = r36
            r0.<init>(r1, r2, r3, r4, r5)
            r10.t(r0)
        L1d9:
            r27 = r0
            oi.a r27 = (p308oi.a) r27
            r0 = 0
            r10.Y(r0)
            r24 = 0
            r25 = 0
            r28 = 444(0x1bc, float:6.22E-43)
            O0.i r0 = K.U.d(r22, r23, r24, r25, r26, r27, r28)
            com.apple.android.music.mediaapi.models.Type r1 = com.apple.android.music.mediaapi.models.Type.ALBUMS
            java.lang.String r1 = r1.getType()
            boolean r1 = kotlin.jvm.internal.l.c(r5, r1)
            if (r1 == 0) goto L2c6
            r1 = -972813937(0xffffffffc604098f, float:-8450.39)
            r10.P(r1)
            if (r19 == 0) goto L279
            r1 = -972726269(0xffffffffc6056003, float:-8536.003)
            r10.P(r1)
            java.lang.String r1 = r13.getTitle()
            java.lang.String r15 = r13.getSubtitle()
            r4 = r17
            java.lang.String r17 = r13.getImageUrl()
            r5 = 4
            float r5 = (float) r5
            a0.g r20 = p003a0.h.a(r5)
            int r23 = com.apple.android.music.utils.C4170q0.c(r13)
            r5 = 1908305299(0x71be6d93, float:1.8859078E30)
            r10.P(r5)
            r5 = 8388608(0x800000, float:1.1754944E-38)
            if (r14 != r5) goto L22c
            r5 = r31
        L229:
            r13 = 32
            goto L22e
        L22c:
            r5 = 0
            goto L229
        L22e:
            if (r6 != r13) goto L231
            goto L233
        L231:
            r31 = 0
        L233:
            r5 = r5 | r31
            boolean r6 = r10.C(r3)
            r5 = r5 | r6
            java.lang.Object r6 = r10.A()
            if (r5 != 0) goto L242
            if (r6 != r7) goto L24b
        L242:
            com.apple.android.music.profiles.k0 r6 = new com.apple.android.music.profiles.k0
            r5 = 0
            r6.<init>(r2, r5, r8, r3)
            r10.t(r6)
        L24b:
            r24 = r6
            oi.a r24 = (p308oi.a) r24
            r5 = 0
            r10.Y(r5)
            int r4 = r4 << 15
            r4 = r4 & r16
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            r26 = 0
            r27 = 0
            java.lang.String r16 = ""
            r19 = 0
            r21 = 0
            r25 = 0
            r30 = 0
            r31 = 28992(0x7140, float:4.0626E-41)
            r22 = r41
            r13 = r0
            r14 = r1
            r29 = r4
            r0 = r5
            r28 = r10
            Vb.D.a(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            r10.Y(r0)
            goto L2c1
        L279:
            r1 = r13
            r21 = r18
            r13 = r0
            r0 = 0
            r4 = -971921602(0xffffffffc611a73e, float:-9321.811)
            r10.P(r4)
            java.lang.String r16 = r1.getTitle()
            java.lang.String r17 = r1.getSubtitle()
            java.lang.String r19 = r1.getImageUrl()
            float r22 = r1.getImageAspectRatio()
            int r26 = com.apple.android.music.utils.C4170q0.c(r1)
            boolean r24 = r1.isExplicit()
            boolean r25 = r1.isFavorite()
            r31 = 0
            r33 = 0
            r14 = 0
            r15 = 0
            r18 = 0
            r20 = 0
            r23 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r34 = 0
            r35 = 509094(0x7c4a6, float:7.13393E-40)
            r32 = r10
            Vb.x0.a(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            r10.Y(r0)
        L2c1:
            r10.Y(r0)
            goto L406
        L2c6:
            r1 = r13
            r4 = r17
            r13 = r0
            r0 = 0
            com.apple.android.music.mediaapi.models.Type r15 = com.apple.android.music.mediaapi.models.Type.STATIONS
            java.lang.String r15 = r15.getType()
            boolean r5 = kotlin.jvm.internal.l.c(r5, r15)
            if (r5 == 0) goto L3e8
            r5 = -971163497(0xffffffffc61d3897, float:-10062.147)
            r10.P(r5)
            if (r9 == 0) goto L350
            r5 = -971140650(0xffffffffc61d91d6, float:-10084.459)
            r10.P(r5)
            java.lang.String r5 = p300oa.g.c(r1)
            java.lang.String r15 = p300oa.g.b(r1)
            java.lang.String r25 = p300oa.g.a(r1)
            java.lang.String r17 = r1.getImageUrl()
            int r23 = com.apple.android.music.utils.C4170q0.c(r1)
            boolean r27 = r1.isExplicit()
            r1 = 1908358803(0x71bf3e93, float:1.8939931E30)
            r10.P(r1)
            r1 = 8388608(0x800000, float:1.1754944E-38)
            if (r14 != r1) goto L30c
            r14 = r31
        L309:
            r1 = 32
            goto L30e
        L30c:
            r14 = r0
            goto L309
        L30e:
            if (r6 != r1) goto L311
            goto L313
        L311:
            r31 = r0
        L313:
            r1 = r14 | r31
            boolean r6 = r10.C(r3)
            r1 = r1 | r6
            java.lang.Object r6 = r10.A()
            if (r1 != 0) goto L322
            if (r6 != r7) goto L32a
        L322:
            com.apple.android.music.profiles.l0 r6 = new com.apple.android.music.profiles.l0
            r6.<init>(r2, r3, r8)
            r10.t(r6)
        L32a:
            r24 = r6
            oi.a r24 = (p308oi.a) r24
            r10.Y(r0)
            int r1 = r4 << 15
            r29 = r1 & r16
            r21 = 0
            r26 = 0
            r16 = 0
            r19 = 0
            r20 = 0
            r30 = 3072(0xc00, float:4.305E-42)
            r31 = 456(0x1c8, float:6.39E-43)
            r22 = r41
            r14 = r5
            r28 = r10
            Vb.D.a(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            r10.Y(r0)
            goto L3e4
        L350:
            r21 = r18
            r4 = -970262513(0xffffffffc62af80f, float:-10942.015)
            r10.P(r4)
            java.lang.String r16 = r1.getTitle()
            r4 = 942479606(0x382d18f6, float:4.126966E-5)
            r10.P(r4)
            java.lang.String r4 = p300oa.g.b(r1)
            if (r4 != 0) goto L3aa
            r4 = -233105471(0xfffffffff21b17c1, float:-3.0719292E30)
            r10.P(r4)
            java.lang.String r4 = r1.getSubtitle()
            if (r4 != 0) goto L3a7
            r4 = 1922064422(0x72906026, float:5.719306E30)
            r10.P(r4)
            boolean r4 = r1 instanceof com.apple.android.music.mediaapi.models.RadioStation
            if (r4 == 0) goto L382
            r4 = r1
            com.apple.android.music.mediaapi.models.RadioStation r4 = (com.apple.android.music.mediaapi.models.RadioStation) r4
            goto L384
        L382:
            r4 = r20
        L384:
            if (r4 == 0) goto L391
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r4.getAttributes()
            if (r4 == 0) goto L391
            java.lang.String r4 = r4.getStreamingRadioSubType()
            goto L393
        L391:
            r4 = r20
        L393:
            if (r4 == 0) goto L39b
            int r4 = r4.length()
            if (r4 != 0) goto L3a2
        L39b:
            r4 = 2132019290(0x7f14085a, float:1.967691E38)
            java.lang.String r20 = O1.q.s(r10, r4)
        L3a2:
            r10.J()
            r4 = r20
        L3a7:
            r10.J()
        L3aa:
            r17 = r4
            r10.J()
            java.lang.String r19 = r1.getImageUrl()
            float r22 = r1.getImageAspectRatio()
            int r26 = com.apple.android.music.utils.C4170q0.c(r1)
            boolean r24 = r1.isExplicit()
            boolean r25 = r1.isFavorite()
            r31 = 0
            r33 = 0
            r14 = 0
            r15 = 0
            r18 = 0
            r20 = 0
            r23 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r34 = 0
            r35 = 509094(0x7c4a6, float:7.13393E-40)
            r32 = r10
            Vb.x0.a(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            r10.Y(r0)
        L3e4:
            r10.Y(r0)
            goto L406
        L3e8:
            r1 = -969570934(0xffffffffc635858a, float:-11617.385)
            r10.P(r1)
            r1 = 2147483646(0x7ffffffe, float:NaN)
            r1 = r1 & r4
            r4 = r11
            r11 = r1
            r1 = r4
            r4 = r40
            r5 = r41
            r6 = r42
            r7 = r43
            r13 = r0
            r0 = r36
            super.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r10.Y(r13)
        L406:
            z0.S0 r13 = r10.a0()
            if (r13 == 0) goto L428
            com.apple.android.music.profiles.m0 r0 = new com.apple.android.music.profiles.m0
            r1 = r36
            r2 = r37
            r3 = r38
            r4 = r39
            r5 = r40
            r6 = r41
            r7 = r42
            r8 = r43
            r9 = r44
            r10 = r45
            r11 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r13.f85921d = r0
        L428:
            return
    }
}
