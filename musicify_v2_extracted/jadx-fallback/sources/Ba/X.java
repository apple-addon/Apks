package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class X implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1061b;

    public /* synthetic */ X(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f1060a = r2
            r0.f1061b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r22) {
            r21 = this;
            r0 = r21
            r1 = 3
            r2 = 1
            r3 = 0
            r4 = 0
            java.lang.Object r5 = r0.f1061b
            int r0 = r0.f1060a
            switch(r0) {
                case 0: goto L408;
                case 1: goto L3ee;
                case 2: goto L3bd;
                case 3: goto L397;
                case 4: goto L232;
                case 5: goto L1d3;
                case 6: goto L1c8;
                case 7: goto L1b7;
                case 8: goto L18c;
                case 9: goto L181;
                case 10: goto L4f;
                case 11: goto L1f;
                default: goto Ld;
            }
        Ld:
            r0 = r22
            w1.L r0 = (p447w1.L) r0
            kotlin.Pair r5 = (kotlin.Pair) r5
            java.lang.Object r1 = r5.getFirst()
            java.lang.String r1 = (java.lang.String) r1
            p447w1.H.h(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L1f:
            r0 = r22
            V0.M r0 = (V0.M) r0
            java.lang.String r2 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r0, r2)
            oi.a r5 = (p308oi.a) r5
            java.lang.Object r2 = r5.invoke()
            t7.b r2 = (p397t7.b) r2
            float r3 = r2.f76112c
            r0.r(r3)
            float r2 = r2.f76113d
            r3 = 0
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 <= 0) goto L49
            r3 = 50
            float r3 = (float) r3
            float r3 = r3 * r2
            float r2 = r0.A1(r3)
            V0.u r4 = new V0.u
            r4.<init>(r2, r2, r1)
        L49:
            r0.L(r4)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L4f:
            r0 = r22
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            int r1 = com.apple.android.music.profiles2.ArtistFragment.f47871f
            java.lang.String r1 = "it"
            kotlin.jvm.internal.l.g(r0, r1)
            com.apple.android.music.profiles2.ArtistFragment r5 = (com.apple.android.music.profiles2.ArtistFragment) r5
            boolean r1 = r5.isFragmentFinishing()
            if (r1 == 0) goto L64
            goto L17e
        L64:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r0.getAttributes()
            com.apple.android.music.mediaapi.models.MediaEntity r2 = p242la.C5335f0.c(r0)
            la.e0 r6 = p242la.C5332e0.f63924a
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = p242la.C5335f0.s(r0, r6)
            if (r6 == 0) goto L7b
            java.lang.Object r6 = p042bi.n.S(r6)
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            goto L7c
        L7b:
            r6 = r4
        L7c:
            la.U0 r7 = new la.U0
            java.lang.String r8 = r0.getId()
            java.lang.String r9 = r0.getTitle()
            ai.t r10 = r5.f47875d
            java.lang.Object r11 = r10.getValue()
            com.apple.android.music.collection.mediaapi.controller.b r11 = (com.apple.android.music.collection.mediaapi.controller.b) r11
            r11.getClass()
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r11 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.VIP_SQUARE
            r12 = 2
            com.apple.android.music.mediaapi.models.internals.Artwork r13 = com.apple.android.music.mediaapi.models.MediaEntity.getEditorialArtwork$default(r0, r11, r3, r12, r4)
            if (r13 != 0) goto La6
            com.apple.android.music.mediaapi.models.internals.Attributes r13 = r0.getAttributes()
            if (r13 == 0) goto La5
            com.apple.android.music.mediaapi.models.internals.Artwork r13 = r13.getHero()
            goto La6
        La5:
            r13 = r4
        La6:
            if (r13 == 0) goto Lad
            java.lang.String r13 = r13.getUrl()
            goto Lae
        Lad:
            r13 = r4
        Lae:
            if (r1 == 0) goto Lb5
            java.lang.String r14 = r1.getBornOrFormed()
            goto Lb6
        Lb5:
            r14 = r4
        Lb6:
            if (r1 == 0) goto Lbd
            java.lang.Boolean r15 = r1.isGroup()
            goto Lbe
        Lbd:
            r15 = r4
        Lbe:
            if (r1 == 0) goto Lc5
            java.lang.String r16 = r1.getOrigin()
            goto Lc7
        Lc5:
            r16 = r4
        Lc7:
            if (r1 == 0) goto Ld4
            java.lang.String[] r17 = r1.getGenreNames()
            if (r17 == 0) goto Ld4
            java.util.List r17 = p042bi.n.m0(r17)
            goto Ld6
        Ld4:
            r17 = r4
        Ld6:
            if (r2 == 0) goto Le9
            com.apple.android.music.mediaapi.models.internals.Attributes r18 = r2.getAttributes()
            if (r18 == 0) goto Le9
            com.apple.android.music.mediaapi.models.internals.Title r18 = r18.getTitle()
            if (r18 == 0) goto Le9
            java.lang.String r18 = r18.getStringForDisplay()
            goto Leb
        Le9:
            r18 = r4
        Leb:
            if (r2 == 0) goto Lf8
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
            if (r2 == 0) goto Lf8
            java.lang.String r2 = r2.getText()
            goto Lf9
        Lf8:
            r2 = r4
        Lf9:
            if (r6 == 0) goto L100
            java.lang.String r19 = r6.getArtworkBGColor()
            goto L102
        L100:
            r19 = r4
        L102:
            if (r6 == 0) goto L109
            java.lang.String r6 = r6.getImageUrl()
            goto L10a
        L109:
            r6 = r4
        L10a:
            java.lang.Object r10 = r10.getValue()
            com.apple.android.music.collection.mediaapi.controller.b r10 = (com.apple.android.music.collection.mediaapi.controller.b) r10
            r10.getClass()
            com.apple.android.music.mediaapi.models.internals.Artwork r3 = com.apple.android.music.mediaapi.models.MediaEntity.getEditorialArtwork$default(r0, r11, r3, r12, r4)
            if (r3 != 0) goto L125
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L124
            com.apple.android.music.mediaapi.models.internals.Artwork r3 = r0.getHero()
            goto L125
        L124:
            r3 = r4
        L125:
            if (r3 == 0) goto L12c
            java.lang.String r0 = r3.getBgColor()
            goto L12d
        L12c:
            r0 = r4
        L12d:
            if (r1 == 0) goto L147
            java.lang.String r1 = r1.getKeyColor()
            r20 = r1
        L135:
            r10 = r13
            r11 = r14
            r12 = r15
            r13 = r16
            r14 = r17
            r15 = r18
            r17 = r19
            r19 = r0
            r16 = r2
            r18 = r6
            goto L14a
        L147:
            r20 = r4
            goto L135
        L14a:
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            android.content.Context r0 = r5.getContext()
            if (r0 == 0) goto L15c
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r3 = "ArtistBiography"
            com.apple.android.music.metrics.b.v(r0, r1, r2, r3, r4)
        L15c:
            O4.w r8 = E1.M.g(r5)
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "artist_info_data"
            r0.<init>(r1, r7)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0}
            android.os.Bundle r10 = p352r2.c.a(r0)
            M9.n$a r12 = new M9.n$a
            M9.n$b r0 = M9.n.b.ADD
            r12.<init>(r0)
            r11 = 0
            r13 = 4
            r9 = 2131362058(0x7f0a010a, float:1.8343886E38)
            M9.p.p(r8, r9, r10, r11, r12, r13)
        L17e:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L181:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage$SFDrawable r5 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.SFDrawable) r5
            r0 = r22
            w1.L r0 = (p447w1.L) r0
            kotlin.Unit r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.SFDrawable.b(r5, r0)
            return r0
        L18c:
            r0 = r22
            O1.c r0 = (O1.c) r0
            java.lang.String r1 = "$this$offset"
            kotlin.jvm.internal.l.g(r0, r1)
            I.c r5 = (I.C1231c) r5
            java.lang.Object r0 = r5.d()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = p347qi.a.b(r0)
            long r0 = (long) r0
            r2 = 32
            long r0 = r0 << r2
            long r2 = (long) r3
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            long r0 = r0 | r2
            O1.j r2 = new O1.j
            r2.<init>(r0)
            return r2
        L1b7:
            r0 = r22
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "result"
            kotlin.jvm.internal.l.g(r0, r1)
            oi.l r5 = (p308oi.l) r5
            r5.invoke(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L1c8:
            N6.h$b r5 = (N6.h.b) r5
            r0 = r22
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            com.apple.android.medialibrary.results.l r0 = com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.b(r5, r0)
            return r0
        L1d3:
            r0 = r22
            U.E r0 = (U.E) r0
            java.lang.String r3 = "$this$LazyColumn"
            kotlin.jvm.internal.l.g(r0, r3)
            com.apple.android.music.library3.H r5 = (com.apple.android.music.library3.H) r5
            java.lang.String r3 = r5.f44341a
            if (r3 == 0) goto L1f9
            boolean r3 = Gj.A.Q(r3)
            if (r3 == 0) goto L1e9
            goto L1f9
        L1e9:
            com.apple.android.music.library3.v0$a r3 = new com.apple.android.music.library3.v0$a
            r3.<init>(r5)
            H0.h r6 = new H0.h
            r7 = 1069336872(0x3fbcc928, float:1.4748888)
            r6.<init>(r7, r3, r2)
            U.E.f(r0, r4, r6, r1)
        L1f9:
            java.lang.String r3 = r5.f44342b
            if (r3 == 0) goto L214
            boolean r3 = Gj.A.Q(r3)
            if (r3 == 0) goto L204
            goto L214
        L204:
            com.apple.android.music.library3.v0$b r3 = new com.apple.android.music.library3.v0$b
            r3.<init>(r5)
            H0.h r6 = new H0.h
            r7 = 1343848657(0x501980d1, float:1.0301425E10)
            r6.<init>(r7, r3, r2)
            U.E.f(r0, r4, r6, r1)
        L214:
            java.lang.String r3 = r5.f44344d
            if (r3 == 0) goto L22f
            int r3 = r3.length()
            if (r3 != 0) goto L21f
            goto L22f
        L21f:
            com.apple.android.music.library3.v0$c r3 = new com.apple.android.music.library3.v0$c
            r3.<init>(r5)
            H0.h r5 = new H0.h
            r6 = 998932912(0x3b8a81b0, float:0.0042268857)
            r5.<init>(r6, r3, r2)
            U.E.f(r0, r4, r5, r1)
        L22f:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L232:
            r0 = r22
            com.apple.android.music.commerce.model.FuseSkuDetailsResponse r0 = (com.apple.android.music.commerce.model.FuseSkuDetailsResponse) r0
            com.apple.android.music.commerce.fragments.PlayBillingFragment r5 = (com.apple.android.music.commerce.fragments.PlayBillingFragment) r5
            if (r0 == 0) goto L23f
            java.util.List r1 = r0.getSkuList()
            goto L240
        L23f:
            r1 = r4
        L240:
            r5.toString()
            java.util.Objects.toString(r0)
            java.util.Objects.toString(r1)
            android.os.Bundle r1 = r5.getArguments()
            if (r1 == 0) goto L256
            java.lang.String r2 = "pageParams"
            java.io.Serializable r1 = r1.getSerializable(r2)
            goto L257
        L256:
            r1 = r4
        L257:
            boolean r2 = r1 instanceof java.util.HashMap
            if (r2 == 0) goto L25e
            java.util.HashMap r1 = (java.util.HashMap) r1
            goto L25f
        L25e:
            r1 = r4
        L25f:
            java.lang.String r2 = "sku_to_buy"
            if (r1 == 0) goto L26a
            java.lang.Object r6 = r1.get(r2)
            java.lang.String r6 = (java.lang.String) r6
            goto L26b
        L26a:
            r6 = r4
        L26b:
            android.os.Bundle r7 = r5.getArguments()
            if (r7 == 0) goto L276
            java.lang.String r2 = r7.getString(r2)
            goto L277
        L276:
            r2 = r4
        L277:
            if (r0 == 0) goto L282
            java.util.List r7 = r0.getSkuList()
            if (r7 == 0) goto L282
            r7.size()
        L282:
            if (r6 == 0) goto L2d6
            if (r0 == 0) goto L311
            java.util.List r1 = r0.getSkuList()
            if (r1 == 0) goto L311
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L292:
            boolean r7 = r1.hasNext()
            if (r7 == 0) goto L311
            java.lang.Object r7 = r1.next()
            com.apple.android.music.commerce.model.FuseSkuDetails r7 = (com.apple.android.music.commerce.model.FuseSkuDetails) r7
            java.util.Objects.toString(r7)
            r7.getSku()
            java.lang.String r8 = "family"
            boolean r8 = r6.equals(r8)
            if (r8 == 0) goto L2b3
            boolean r8 = r7.isFamily()
            if (r8 == 0) goto L292
            goto L2d4
        L2b3:
            java.lang.String r8 = r0.getDefaultSkuId()
            java.lang.String r9 = r7.getSku()
            boolean r8 = Gj.w.y(r8, r9, r3)
            if (r8 == 0) goto L2c2
            goto L2d4
        L2c2:
            if (r2 == 0) goto L292
            java.lang.String r8 = r7.getSku()
            boolean r8 = r2.equals(r8)
            if (r8 == 0) goto L292
            r7.getSku()
            r7.toString()
        L2d4:
            r4 = r7
            goto L292
        L2d6:
            if (r1 == 0) goto L2e1
            java.lang.String r2 = "adamId_to_buy"
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            goto L2e2
        L2e1:
            r1 = r4
        L2e2:
            if (r0 == 0) goto L311
            java.util.List r0 = r0.getSkuList()
            if (r0 == 0) goto L311
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L2f0:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L311
            java.lang.Object r2 = r0.next()
            com.apple.android.music.commerce.model.FuseSkuDetails r2 = (com.apple.android.music.commerce.model.FuseSkuDetails) r2
            r2.getId()
            r2.getSku()
            java.lang.String r6 = r2.getId()
            boolean r6 = Gj.w.y(r6, r1, r3)
            if (r6 == 0) goto L2f0
            r2.getSku()
            r4 = r2
            goto L2f0
        L311:
            android.os.Bundle r0 = r5.getArguments()
            if (r0 == 0) goto L324
            java.lang.String r1 = "externa_offer_id"
            java.lang.String r0 = r0.getString(r1)
            if (r0 == 0) goto L324
            if (r4 == 0) goto L324
            r4.setExternalOfferId(r0)
        L324:
            if (r4 == 0) goto L329
            r4.getExternalOfferId()
        L329:
            java.util.Objects.toString(r4)
            if (r4 == 0) goto L331
            r4.getExternalOfferId()
        L331:
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r5.n1()
            com.apple.android.music.commerce.model.FuseSkuDetails r0 = r0.getSelectedOffer()
            if (r0 == 0) goto L33e
            r0.getSku()
        L33e:
            if (r4 == 0) goto L343
            r4.getProrationMode()
        L343:
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r5.n1()
            r0.setSelectedOffer(r4)
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r5.n1()
            com.apple.android.music.commerce.model.FuseSkuDetails r0 = r0.getSelectedOffer()
            java.util.Objects.toString(r0)
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r5.n1()
            com.apple.android.music.commerce.model.FuseSkuDetails r0 = r0.getSelectedOffer()
            if (r0 == 0) goto L391
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r5.n1()
            com.apple.android.music.commerce.model.FuseSkuDetails r0 = r0.getSelectedOffer()
            if (r0 == 0) goto L36c
            r0.getSku()
        L36c:
            if (r4 == 0) goto L371
            r4.getProrationMode()
        L371:
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r5.n1()
            androidx.fragment.app.t r1 = r5.requireActivity()
            java.lang.String r2 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r2 = r5.n1()
            com.apple.android.music.commerce.model.FuseSkuDetails r2 = r2.getSelectedOffer()
            kotlin.jvm.internal.l.d(r2)
            android.os.Bundle r3 = r5.getArguments()
            r0.launchBillingFlow(r1, r2, r3)
            goto L394
        L391:
            r5.j1(r3, r3)
        L394:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L397:
            r0 = r22
            com.apple.android.music.model.Link r0 = (com.apple.android.music.model.Link) r0
            java.lang.String r1 = "selectedGenre"
            kotlin.jvm.internal.l.g(r0, r1)
            com.apple.android.music.browse.TopChartsFragment r5 = (com.apple.android.music.browse.TopChartsFragment) r5
            com.apple.android.music.browse.TopChartViewModel r1 = r5.f38352d
            java.lang.String r2 = r0.getUrl()
            r1.setUrl(r2)
            com.apple.android.music.browse.TopChartViewModel r1 = r5.f38352d
            r1.setSelectedChartGenre(r0)
            com.apple.android.music.browse.TopChartViewModel r0 = r5.f38352d
            r0.invalidate()
            r5.f38357j = r4
            r5.reload()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L3bd:
            java.lang.String r5 = (java.lang.String) r5
            r0 = r22
            o5.a r0 = (p295o5.a) r0
            java.lang.String r1 = "_connection"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.String r1 = "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?"
            o5.c r1 = r0.J0(r1)
            r1.J(r2, r5)     // Catch: java.lang.Throwable -> L3e4
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3e4
            r0.<init>()     // Catch: java.lang.Throwable -> L3e4
        L3d6:
            boolean r2 = r1.H0()     // Catch: java.lang.Throwable -> L3e4
            if (r2 == 0) goto L3e6
            java.lang.String r2 = r1.y0(r3)     // Catch: java.lang.Throwable -> L3e4
            r0.add(r2)     // Catch: java.lang.Throwable -> L3e4
            goto L3d6
        L3e4:
            r0 = move-exception
            goto L3ea
        L3e6:
            r1.close()
            return r0
        L3ea:
            r1.close()
            throw r0
        L3ee:
            r0 = r22
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "key"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.String r1 = "source"
            android.os.Bundle r5 = (android.os.Bundle) r5
            kotlin.jvm.internal.l.g(r5, r1)
            boolean r0 = r5.containsKey(r0)
            r0 = r0 ^ r2
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L408:
            r0 = r22
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r0 = r0 ^ r2
            com.apple.android.music.viewmodel.FloatingElementsViewModel r5 = (com.apple.android.music.viewmodel.FloatingElementsViewModel) r5
            r5.setBottomGradientVisible(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
