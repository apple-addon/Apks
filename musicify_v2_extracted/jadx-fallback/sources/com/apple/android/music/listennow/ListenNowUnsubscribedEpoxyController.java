package com.apple.android.music.listennow;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00172\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00040\u0001:\u0001\u0018B\u0015\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0014\u001a\u00020\u00102\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "", "Lcom/apple/android/music/mediaapi/models/MarketingItems;", "", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "mCtx", "<init>", "(Ljava/lang/ref/WeakReference;)V", "Landroid/view/View;", "view", "context", "Lcom/apple/android/music/mediaapi/models/internals/Offer;", "offer", "isCarrier", "", "callOfferLink", "(Landroid/view/View;Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/internals/Offer;Z)V", "data", "buildModels", "(Ljava/util/List;Z)V", "Ljava/lang/ref/WeakReference;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ListenNowUnsubscribedEpoxyController extends com.airbnb.epoxy.Typed2EpoxyController<java.util.List<? extends com.apple.android.music.mediaapi.models.MarketingItems>, java.lang.Boolean> {
    public static final int $stable = 8;
    public static final com.apple.android.music.listennow.ListenNowUnsubscribedEpoxyController.a Companion = null;
    private static final java.lang.String TAG = "ListenNowUnsubscribedEpoxyController";
    private final java.lang.ref.WeakReference<android.content.Context> mCtx;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            com.apple.android.music.listennow.ListenNowUnsubscribedEpoxyController$a r0 = new com.apple.android.music.listennow.ListenNowUnsubscribedEpoxyController$a
            r0.<init>()
            com.apple.android.music.listennow.ListenNowUnsubscribedEpoxyController.Companion = r0
            return
    }

    public ListenNowUnsubscribedEpoxyController(java.lang.ref.WeakReference<android.content.Context> r2) {
            r1 = this;
            java.lang.String r0 = "mCtx"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.mCtx = r2
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.listennow.ListenNowUnsubscribedEpoxyController r0, android.content.Context r1, com.apple.android.music.mediaapi.models.internals.Offer r2, boolean r3, android.view.View r4) {
            buildModels$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9(r0, r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ void b(boolean r0, com.apple.android.music.C4193x0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            buildModels$lambda$7$lambda$2(r0, r1, r2, r3)
            return
    }

    private static final void buildModels$lambda$13$lambda$12$lambda$11(android.content.Context r2, com.apple.android.music.listennow.ListenNowUnsubscribedEpoxyController r3, com.apple.android.music.mediaapi.models.internals.Offer r4, boolean r5, com.apple.android.music.H1 r6, com.airbnb.epoxy.AbstractC3235l.a r7, int r8) {
            r6 = 0
            if (r7 == 0) goto L6
            androidx.databinding.ViewDataBinding r7 = r7.f37500a
            goto L7
        L6:
            r7 = r6
        L7:
            boolean r8 = r7 instanceof p338q8.Cf
            if (r8 == 0) goto Le
            q8.Cf r7 = (p338q8.Cf) r7
            goto Lf
        Le:
            r7 = r6
        Lf:
            if (r7 == 0) goto L3e
            r8 = 2131232331(0x7f08064b, float:1.8080768E38)
            android.graphics.drawable.Drawable r8 = Bj.a.f(r2, r8)
            android.content.res.Resources r0 = r2.getResources()
            r1 = 2131166635(0x7f0705ab, float:1.794752E38)
            float r0 = r0.getDimension(r1)
            int r0 = (int) r0
            com.apple.android.music.common.views.CustomTextView r1 = r7.f69736X
            r1.setCompoundDrawablePadding(r0)
            r1.setCompoundDrawablesRelativeWithIntrinsicBounds(r6, r6, r8, r6)
            com.apple.android.music.listennow.Q r6 = new com.apple.android.music.listennow.Q
            r6.<init>(r2, r3, r4, r5)
            r1.setOnClickListener(r6)
            com.apple.android.music.listennow.S r6 = new com.apple.android.music.listennow.S
            r6.<init>(r2, r3, r4, r5)
            com.apple.android.music.common.CustomImageView r2 = r7.f69741c0
            r2.setOnClickListener(r6)
        L3e:
            return
    }

    private static final void buildModels$lambda$13$lambda$12$lambda$11$lambda$10$lambda$8(com.apple.android.music.listennow.ListenNowUnsubscribedEpoxyController r0, android.content.Context r1, com.apple.android.music.mediaapi.models.internals.Offer r2, boolean r3, android.view.View r4) {
            kotlin.jvm.internal.l.d(r4)
            r0.callOfferLink(r4, r1, r2, r3)
            return
    }

    private static final void buildModels$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9(com.apple.android.music.listennow.ListenNowUnsubscribedEpoxyController r0, android.content.Context r1, com.apple.android.music.mediaapi.models.internals.Offer r2, boolean r3, android.view.View r4) {
            kotlin.jvm.internal.l.d(r4)
            r0.callOfferLink(r4, r1, r2, r3)
            return
    }

    private static final void buildModels$lambda$7$lambda$2(boolean r0, com.apple.android.music.C4193x0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            androidx.databinding.ViewDataBinding r1 = r2.f37500a
            boolean r2 = r1 instanceof p338q8.S8
            if (r2 == 0) goto L9
            q8.S8 r1 = (p338q8.S8) r1
            goto La
        L9:
            r1 = 0
        La:
            if (r1 == 0) goto L41
            if (r0 == 0) goto L41
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f71088X
            int r2 = r0.getHeight()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = 2131363972(0x7f0a0884, float:1.8347768E38)
            r0.setTag(r3, r2)
            java.lang.String r2 = "headerPageCListenNowContainer"
            kotlin.jvm.internal.l.f(r0, r2)
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            if (r2 == 0) goto L39
            android.view.View r1 = r1.f30564d
            android.content.Context r1 = r1.getContext()
            int r1 = com.apple.android.music.utils.f1.d(r1)
            r2.height = r1
            r0.setLayoutParams(r2)
            return
        L39:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
            r0.<init>(r1)
            throw r0
        L41:
            return
    }

    private static final void buildModels$lambda$7$lambda$6(boolean r1, com.apple.android.music.C4193x0 r2, com.airbnb.epoxy.AbstractC3235l.a r3) {
            androidx.databinding.ViewDataBinding r2 = r3.f37500a
            boolean r3 = r2 instanceof p338q8.S8
            r0 = 0
            if (r3 == 0) goto La
            q8.S8 r2 = (p338q8.S8) r2
            goto Lb
        La:
            r2 = r0
        Lb:
            if (r2 == 0) goto L3e
            if (r1 == 0) goto L3e
            r1 = 2131363972(0x7f0a0884, float:1.8347768E38)
            androidx.constraintlayout.widget.ConstraintLayout r2 = r2.f71088X
            java.lang.Object r1 = r2.getTag(r1)
            boolean r3 = r1 instanceof java.lang.Integer
            if (r3 == 0) goto L1f
            r0 = r1
            java.lang.Integer r0 = (java.lang.Integer) r0
        L1f:
            if (r0 == 0) goto L3e
            int r1 = r0.intValue()
            java.lang.String r3 = "headerPageCListenNowContainer"
            kotlin.jvm.internal.l.f(r2, r3)
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            if (r3 == 0) goto L36
            r3.height = r1
            r2.setLayoutParams(r3)
            return
        L36:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
            r1.<init>(r2)
            throw r1
        L3e:
            return
    }

    public static /* synthetic */ void c(boolean r0, com.apple.android.music.C4193x0 r1, com.airbnb.epoxy.AbstractC3235l.a r2) {
            buildModels$lambda$7$lambda$6(r0, r1, r2)
            return
    }

    private final void callOfferLink(android.view.View r23, android.content.Context r24, com.apple.android.music.mediaapi.models.internals.Offer r25, boolean r26) {
            r22 = this;
            r0 = r23
            r1 = r24
            r2 = r26
            java.lang.String r3 = com.apple.android.music.listennow.ListenNowUnsubscribedEpoxyController.TAG
            java.lang.String r4 = r25.getUrl()
            java.lang.String r5 = r25.getProductCode()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "carrier? "
            r6.<init>(r7)
            r6.append(r2)
            java.lang.String r7 = " offer url "
            r6.append(r7)
            r6.append(r4)
            java.lang.String r4 = " context "
            r6.append(r4)
            r6.append(r1)
            java.lang.String r4 = " productCode = "
            r6.append(r4)
            r6.append(r5)
            java.lang.String r4 = r6.toString()
            com.google.android.exoplayer2.util.Log.i(r3, r4)
            java.lang.String r4 = r25.getUrl()
            if (r4 == 0) goto L142
            boolean r4 = r1 instanceof androidx.fragment.app.ActivityC2871t
            if (r4 == 0) goto L142
            M9.p r4 = M9.p.f12358a
            r4.getClass()
            r4 = 1
            O4.w r5 = M9.p.f(r0, r4)
            if (r5 != 0) goto L66
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "callOfferLink: no NavController for view "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = " — skipping offer navigation"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.google.android.exoplayer2.util.Log.w(r3, r0)
            return
        L66:
            java.lang.String r0 = r25.getProductCode()
            p202ja.a1.l(r0)
            boolean r0 = com.apple.android.music.utils.C4153i.v(r1)
            if (r0 == 0) goto L8c
            if (r2 != 0) goto L8c
            java.lang.String r0 = r25.getProductCode()
            if (r0 != 0) goto L8c
            java.lang.String r0 = "callOfferLink: loading PANAMA"
            com.google.android.exoplayer2.util.Log.d(r3, r0)
            r8 = 0
            r9 = 0
            r6 = 2131363937(0x7f0a0861, float:1.8347697E38)
            r7 = 0
            r10 = 14
            M9.p.p(r5, r6, r7, r8, r9, r10)
            goto Lb0
        L8c:
            java.lang.String r0 = "callOfferLink:  loading non panama"
            com.google.android.exoplayer2.util.Log.d(r3, r0)
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            java.lang.String r0 = "url"
            java.lang.String r2 = r25.getUrl()
            r7.putString(r0, r2)
            java.lang.String r0 = "fragment_requestcode"
            r2 = 1001(0x3e9, float:1.403E-42)
            r7.putInt(r0, r2)
            r8 = 0
            r9 = 0
            r6 = 2131364443(0x7f0a0a5b, float:1.8348723E38)
            r10 = 12
            M9.p.p(r5, r6, r7, r8, r9, r10)
        Lb0:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            com.apple.android.music.mediaapi.models.internals.Metrics r2 = r25.getMetrics()
            if (r2 == 0) goto Lc6
            java.lang.String r2 = r2.getPlacementType()
            if (r2 == 0) goto Lc6
            java.lang.String r3 = "placementType"
            r0.put(r3, r2)
        Lc6:
            com.apple.android.music.mediaapi.models.internals.Metrics r2 = r25.getMetrics()
            if (r2 == 0) goto Ld7
            java.lang.String r2 = r2.getPlacement()
            if (r2 == 0) goto Ld7
            java.lang.String r3 = "placement"
            r0.put(r3, r2)
        Ld7:
            com.apple.android.music.mediaapi.models.internals.Metrics r2 = r25.getMetrics()
            if (r2 == 0) goto Le8
            java.lang.String r2 = r2.getChannelPartner()
            if (r2 == 0) goto Le8
            java.lang.String r3 = "channelPartner"
            r0.put(r3, r2)
        Le8:
            java.lang.String r2 = "upsellType"
            java.lang.String r3 = "generic"
            r0.put(r2, r3)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            com.apple.android.music.mediaapi.models.internals.Metrics r3 = r25.getMetrics()
            r4 = 0
            if (r3 == 0) goto L100
            java.lang.String r3 = r3.getMarketingItemId()
            goto L101
        L100:
            r3 = r4
        L101:
            java.lang.String r5 = "marketingItemId"
            r2.put(r5, r3)
            com.apple.android.music.mediaapi.models.internals.Metrics r3 = r25.getMetrics()
            if (r3 == 0) goto L117
            java.lang.String r3 = r3.getMessageId()
            if (r3 == 0) goto L117
            java.lang.String r5 = "messageId"
            r2.put(r5, r3)
        L117:
            java.lang.String r3 = "marketing"
            r0.put(r3, r2)
            boolean r2 = r1 instanceof N8.q
            if (r2 == 0) goto L142
            r11 = r1
            N8.q r11 = (N8.q) r11
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r12 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.posterItem
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r13 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
            com.apple.android.music.mediaapi.models.internals.Metrics r1 = r25.getMetrics()
            if (r1 == 0) goto L131
            java.lang.String r4 = r1.getTargetId()
        L131:
            r14 = r4
            r18 = 0
            r19 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r21 = 496(0x1f0, float:6.95E-43)
            r20 = r0
            com.apple.android.music.metrics.c.h(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
        L142:
            return
    }

    public static /* synthetic */ void d(com.apple.android.music.listennow.ListenNowUnsubscribedEpoxyController r0, android.content.Context r1, com.apple.android.music.mediaapi.models.internals.Offer r2, boolean r3, android.view.View r4) {
            buildModels$lambda$13$lambda$12$lambda$11$lambda$10$lambda$8(r0, r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ void e(android.content.Context r0, com.apple.android.music.listennow.ListenNowUnsubscribedEpoxyController r1, com.apple.android.music.mediaapi.models.internals.Offer r2, boolean r3, com.apple.android.music.H1 r4, com.airbnb.epoxy.AbstractC3235l.a r5, int r6) {
            buildModels$lambda$13$lambda$12$lambda$11(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(java.util.List<? extends com.apple.android.music.mediaapi.models.MarketingItems> r1, java.lang.Boolean r2) {
            r0 = this;
            java.util.List r1 = (java.util.List) r1
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r0.buildModels(r1, r2)
            return
    }

    public void buildModels(java.util.List<com.apple.android.music.mediaapi.models.MarketingItems> r9, boolean r10) {
            r8 = this;
            java.lang.String r0 = com.apple.android.music.listennow.ListenNowUnsubscribedEpoxyController.TAG
            java.lang.String r1 = "BUILD Models!!"
            com.google.android.exoplayer2.util.Log.i(r0, r1)
            java.lang.ref.WeakReference<android.content.Context> r0 = r8.mCtx
            java.lang.Object r0 = r0.get()
            android.content.Context r0 = (android.content.Context) r0
            if (r0 != 0) goto L17
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
        L17:
            android.content.res.Resources r1 = r0.getResources()
            r2 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r1 = r1.getBoolean(r2)
            com.apple.android.music.x0 r2 = new com.apple.android.music.x0
            r2.<init>()
            java.lang.String r3 = "header"
            r2.p(r3)
            r3 = 0
            if (r1 != 0) goto L37
            r4 = 2132018727(0x7f140627, float:1.9675769E38)
            java.lang.String r4 = r0.getString(r4)
            goto L38
        L37:
            r4 = r3
        L38:
            r2.t()
            r2.f51687y = r4
            com.apple.android.music.listennow.T r4 = new com.apple.android.music.listennow.T
            r4.<init>(r1)
            r2.t()
            r2.f51685k = r4
            com.apple.android.music.listennow.f r4 = new com.apple.android.music.listennow.f
            r5 = 1
            r4.<init>(r1, r5)
            r2.t()
            r2.l = r4
            r8.add(r2)
            if (r9 == 0) goto L126
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
        L5d:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto L126
            java.lang.Object r1 = r9.next()
            com.apple.android.music.mediaapi.models.MarketingItems r1 = (com.apple.android.music.mediaapi.models.MarketingItems) r1
            com.apple.android.music.H1 r2 = new com.apple.android.music.H1
            r2.<init>()
            java.lang.String r4 = r1.getId()
            r2.p(r4)
            boolean r4 = com.apple.android.music.utils.f1.j(r0)
            if (r4 == 0) goto L7e
            java.lang.String r4 = "superHeroWide"
            goto L80
        L7e:
            java.lang.String r4 = "superHeroTall"
        L80:
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r1.getAttributes()
            if (r5 == 0) goto L99
            java.util.Map r5 = r5.getMarketingArtwork()
            if (r5 == 0) goto L99
            java.lang.Object r4 = r5.get(r4)
            com.apple.android.music.mediaapi.models.internals.Artwork r4 = (com.apple.android.music.mediaapi.models.internals.Artwork) r4
            if (r4 == 0) goto L99
            java.lang.String r4 = r4.getUrl()
            goto L9a
        L99:
            r4 = r3
        L9a:
            r2.t()
            r2.l = r4
            java.lang.String r4 = r1.getTitle()
            r2.t()
            r2.f38014x = r4
            java.lang.String r4 = r1.getSubtitle()
            r2.t()
            r2.f38015y = r4
            java.lang.String r4 = com.apple.android.music.listennow.ListenNowUnsubscribedEpoxyController.TAG
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r1.getAttributes()
            if (r5 == 0) goto Lbe
            java.lang.String r5 = r5.getCampaignId()
            goto Lbf
        Lbe:
            r5 = r3
        Lbf:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "marketingItem.attributes?.campaignId? "
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            com.google.android.exoplayer2.util.Log.i(r4, r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "campaign id contains carrier? "
            r5.<init>(r6)
            r5.append(r10)
            java.lang.String r5 = r5.toString()
            com.google.android.exoplayer2.util.Log.i(r4, r5)
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r1.getAttributes()
            if (r1 == 0) goto Lf6
            java.util.Map r1 = r1.getOffers()
            if (r1 == 0) goto Lf6
            java.lang.String r5 = "link"
            java.lang.Object r1 = r1.get(r5)
            com.apple.android.music.mediaapi.models.internals.Offer r1 = (com.apple.android.music.mediaapi.models.internals.Offer) r1
            goto Lf7
        Lf6:
            r1 = r3
        Lf7:
            if (r1 == 0) goto L121
            java.lang.String r5 = r1.getCallToActionLabel()
            r2.t()
            r2.f38012H = r5
            java.lang.String r5 = r1.getCallToActionLabel()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Offer cta "
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            com.google.android.exoplayer2.util.Log.i(r4, r5)
            com.apple.android.music.listennow.U r4 = new com.apple.android.music.listennow.U
            r4.<init>(r0, r8, r1, r10)
            r2.t()
            r2.f38013k = r4
        L121:
            r8.add(r2)
            goto L5d
        L126:
            return
    }
}
