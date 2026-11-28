package Ga;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends Ga.e implements com.apple.android.music.common.S0 {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final com.apple.android.music.common.BaseActivityFragment f5237W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public java.util.Map<java.lang.String, java.lang.String> f5238X;

    public c(com.apple.android.music.common.BaseActivityFragment r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            r1.f5237W = r2
            return
    }

    @Override // com.apple.android.music.common.S0
    public final void A(com.apple.android.music.mediaapi.models.MediaEntity r1, android.view.View r2) {
            r0 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 0
            r1.toCollectionItemView(r0)
            return
    }

    public final void A0(boolean r2) {
            r1 = this;
            com.apple.android.music.common.BaseActivityFragment r1 = r1.f5237W
            boolean r0 = r1 instanceof com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment
            if (r0 == 0) goto L17
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r1 = (com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment) r1
            androidx.lifecycle.d0 r1 = r1.f48839b
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.search.SearchViewModel r1 = (com.apple.android.music.search.SearchViewModel) r1
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.setShowSearchKeyboardAutomatically(r2)
        L17:
            return
    }

    @Override // com.apple.android.music.common.r
    public final java.util.ArrayList L(int r8, com.apple.android.music.model.CollectionItemView r9) {
            r7 = this;
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r7
            r2 = r8
            r1 = r9
            java.util.ArrayList r7 = r0.N(r1, r2, r3, r4, r5, r6)
            return r7
    }

    @Override // com.apple.android.music.common.S0
    public final void a(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.S0
    public final void g(com.apple.android.music.mediaapi.models.MediaEntity r8, android.view.View r9, int r10) {
            r7 = this;
            java.lang.String r9 = "item"
            kotlin.jvm.internal.l.g(r8, r9)
            java.lang.String r9 = r8.getType()
            com.apple.android.music.mediaapi.models.Type r10 = com.apple.android.music.mediaapi.models.Type.MARKETING_ITEMS
            java.lang.String r10 = r10.getType()
            boolean r9 = kotlin.jvm.internal.l.c(r9, r10)
            if (r9 == 0) goto L68
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r8.getAttributes()
            r10 = 0
            if (r9 == 0) goto L2c
            com.apple.android.music.mediaapi.models.internals.Title r9 = r9.getTitle()
            if (r9 == 0) goto L2c
            java.lang.String r9 = r9.getStringForDisplay()
            goto L2d
        L2c:
            r9 = r10
        L2d:
            java.lang.String r0 = "title"
            r5.put(r0, r9)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.String r9 = "id"
            java.lang.String r0 = "DismissX"
            java.util.HashMap r9 = J3.B.b(r9, r0)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.platter
            java.lang.String r0 = "locationType"
            r9.put(r0, r1)
            com.apple.android.music.mediaapi.models.internals.Attributes r8 = r8.getAttributes()
            if (r8 == 0) goto L56
            com.apple.android.music.mediaapi.models.internals.Title r8 = r8.getTitle()
            if (r8 == 0) goto L56
            java.lang.String r10 = r8.getStringForDisplay()
        L56:
            java.lang.String r8 = "name"
            r9.put(r8, r10)
            r4.add(r9)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DISMISS
            r6 = 0
            com.apple.android.music.common.BaseActivityFragment r0 = r7.f5237W
            java.lang.String r3 = "DismissX"
            com.apple.android.music.metrics.b.w(r0, r1, r2, r3, r4, r5, r6)
        L68:
            return
    }

    @Override // com.apple.android.music.common.S0
    public final void j(com.apple.android.music.mediaapi.models.MediaEntity r19, android.view.View r20, int r21, android.os.Bundle r22) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            java.lang.String r4 = "item"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r4 = "view"
            kotlin.jvm.internal.l.g(r2, r4)
            int r4 = r1.getContentType()
            r5 = 26
            r6 = 1
            r7 = 0
            r8 = 0
            if (r4 == r5) goto L4b
            r5 = 27
            if (r4 == r5) goto L4b
            r5 = 30
            if (r4 == r5) goto L4b
            r5 = 33
            if (r4 == r5) goto L4b
            r5 = 37
            if (r4 == r5) goto L4b
            r5 = 42
            if (r4 == r5) goto L47
            switch(r4) {
                case 1: goto L47;
                case 2: goto L47;
                case 3: goto L4b;
                case 4: goto L4b;
                case 5: goto L4b;
                case 6: goto L4b;
                default: goto L34;
            }
        L34:
            switch(r4) {
                case 8: goto L4b;
                case 9: goto L47;
                case 10: goto L4b;
                case 11: goto L4b;
                case 12: goto L4b;
                default: goto L37;
            }
        L37:
            switch(r4) {
                case 14: goto L47;
                case 15: goto L4b;
                case 16: goto L3f;
                default: goto L3a;
            }
        L3a:
            r1.getContentType()
            r10 = r8
            goto L51
        L3f:
            com.apple.android.music.model.CollectionItemView r1 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r1, r8, r6, r8)
            r0.z(r3, r2, r1)
            return
        L47:
            com.apple.android.music.figarometrics.events.SearchEvent$ActionType r4 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.play
        L49:
            r10 = r4
            goto L51
        L4b:
            r0.A0(r7)
            com.apple.android.music.figarometrics.events.SearchEvent$ActionType r4 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.navigate
            goto L49
        L51:
            if (r10 == 0) goto L110
            boolean r4 = r2 instanceof androidx.appcompat.widget.SearchView
            if (r4 != 0) goto L110
            com.apple.android.music.figarometrics.events.SearchEvent$TargetType r11 = com.apple.android.music.figarometrics.events.SearchEvent.TargetType.Category
            java.lang.String r12 = r1.catalogId()
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.lang.String r5 = r1.getId()
            java.lang.String r9 = "id"
            r4.put(r9, r5)
            java.lang.String r5 = "category"
            java.lang.String r13 = "locationType"
            r4.put(r13, r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            java.lang.String r15 = "locationPosition"
            r4.put(r15, r5)
            java.lang.String r5 = r1.getShortName()
            if (r5 == 0) goto L92
            int r5 = r5.length()
            if (r5 != 0) goto L8d
            goto L92
        L8d:
            java.lang.String r5 = r1.getShortName()
            goto La4
        L92:
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r1.getAttributes()
            if (r5 == 0) goto La3
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r5 = r5.getEditorialNotes()
            if (r5 == 0) goto La3
            java.lang.String r5 = r5.getName()
            goto La4
        La3:
            r5 = r8
        La4:
            java.lang.String r8 = "name"
            r4.put(r8, r5)
            N8.c$c r5 = N8.c.Companion
            int r16 = r1.getContentType()
            r5.getClass()
            java.lang.String r5 = N8.c.C0128c.a(r16)
            r17 = r7
            java.lang.String r7 = "kind"
            r4.put(r7, r5)
            r14.add(r4)
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.util.Map<java.lang.String, java.lang.String> r5 = r0.f5238X
            if (r5 == 0) goto Ld4
            java.lang.String r7 = r1.getId()
            java.lang.Object r5 = r5.get(r7)
            java.lang.String r5 = (java.lang.String) r5
            goto Ld5
        Ld4:
            r5 = 0
        Ld5:
            r4.put(r9, r5)
            java.lang.String r5 = "shelf"
            r4.put(r13, r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r17)
            r4.put(r15, r5)
            java.lang.String r5 = "Browse Categories"
            r4.put(r8, r5)
            com.apple.android.music.mediaapi.models.internals.Meta r5 = r1.getMeta()
            if (r5 == 0) goto Lfa
            com.apple.android.music.mediaapi.models.internals.Metrics r5 = r5.getMetrics()
            if (r5 == 0) goto Lfa
            java.lang.String r5 = r5.getRecoId()
            goto Lfb
        Lfa:
            r5 = 0
        Lfb:
            java.lang.String r7 = "data.reco.dataSetId"
            r4.put(r7, r5)
            r14.add(r4)
            java.lang.String r16 = r1.getId()
            com.apple.android.music.common.BaseActivityFragment r9 = r0.f5237W
            java.lang.String r13 = "Category"
            r15 = 0
            com.apple.android.music.metrics.b.I(r9, r10, r11, r12, r13, r14, r15, r16)
            goto L112
        L110:
            r17 = r7
        L112:
            boolean r4 = r2 instanceof androidx.appcompat.widget.SearchView
            if (r4 == 0) goto L129
            r0.A0(r6)
            O4.w r7 = O4.Q.a(r2)
            r10 = 0
            r11 = 0
            r8 = 2131364144(0x7f0a0930, float:1.8348117E38)
            r9 = 0
            r12 = 14
            M9.p.p(r7, r8, r9, r10, r11, r12)
            return
        L129:
            boolean r4 = r1 instanceof com.apple.android.music.mediaapi.models.EditorialItem
            if (r4 == 0) goto L136
            r4 = r17
            r0.A0(r4)
            r18.x0(r19)
            return
        L136:
            r4 = 0
            com.apple.android.music.model.CollectionItemView r1 = r1.toCollectionItemView(r4)
            r0.z(r3, r2, r1)
            return
    }

    @Override // com.apple.android.music.common.r
    public final boolean p0() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.S0
    public final boolean q(com.apple.android.music.mediaapi.models.MediaEntity r1, android.view.View r2, int r3, android.os.Bundle r4) {
            r0 = this;
            java.lang.String r4 = "item"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r4 = "view"
            kotlin.jvm.internal.l.g(r2, r4)
            r4 = 0
            com.apple.android.music.model.CollectionItemView r1 = r1.toCollectionItemView(r4)
            boolean r0 = r0.s(r3, r2, r1)
            return r0
    }

    @Override // com.apple.android.music.common.S0
    public final void u(com.apple.android.music.mediaapi.models.MediaEntity r1, android.view.View r2, int r3) {
            r0 = this;
            return
    }

    public final void z0(com.apple.android.music.mediaapi.models.MediaEntity r22, android.view.View r23, android.os.Bundle r24) {
            r21 = this;
            r0 = r21
            r1 = r24
            java.lang.String r2 = "item"
            r3 = r22
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = r3.getType()
            com.apple.android.music.mediaapi.models.Type r4 = com.apple.android.music.mediaapi.models.Type.MARKETING_ITEMS
            java.lang.String r4 = r4.getType()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
            if (r2 == 0) goto L1aa
            java.lang.String r2 = "offer"
            java.lang.Object r4 = r1.get(r2)
            java.lang.String r5 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.Offer"
            kotlin.jvm.internal.l.e(r4, r5)
            com.apple.android.music.mediaapi.models.internals.Offer r4 = (com.apple.android.music.mediaapi.models.internals.Offer) r4
            java.lang.String r5 = "offerType"
            java.lang.Object r5 = r1.get(r5)
            java.lang.String r6 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.l.e(r5, r6)
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r7 = "clickField"
            boolean r8 = r1.containsKey(r7)
            r9 = 1
            r10 = 0
            if (r8 != r9) goto L49
            java.lang.Object r7 = r1.get(r7)
            kotlin.jvm.internal.l.e(r7, r6)
            java.lang.String r7 = (java.lang.String) r7
            goto L4a
        L49:
            r7 = r10
        L4a:
            com.apple.android.music.common.BaseActivityFragment r6 = r0.f5237W
            if (r6 == 0) goto L1aa
            boolean r1 = r1.containsKey(r2)
            if (r1 == 0) goto L1aa
            java.lang.String r1 = "buy"
            boolean r1 = r5.equals(r1)
            java.lang.String r2 = "name"
            java.lang.String r6 = "locationType"
            java.lang.String r8 = "id"
            if (r1 == 0) goto L11a
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.String r5 = "buyParams"
            java.lang.String r9 = r4.getBuyParams()
            r1.put(r5, r9)
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            com.apple.android.music.mediaapi.models.internals.Metrics r9 = r4.getMetrics()
            if (r9 == 0) goto L80
            java.lang.String r9 = r9.getMarketingItemId()
            goto L81
        L80:
            r9 = r10
        L81:
            java.lang.String r11 = "marketing.marketingItemId"
            r5.put(r11, r9)
            com.apple.android.music.mediaapi.models.internals.Metrics r9 = r4.getMetrics()
            if (r9 == 0) goto L91
            java.lang.String r9 = r9.getOfferDecisionId()
            goto L92
        L91:
            r9 = r10
        L92:
            java.lang.String r11 = "marketing.offerDecisionId"
            r5.put(r11, r9)
            com.apple.android.music.mediaapi.models.internals.Metrics r9 = r4.getMetrics()
            if (r9 == 0) goto La2
            java.lang.String r9 = r9.getNotificationId()
            goto La3
        La2:
            r9 = r10
        La3:
            java.lang.String r11 = "marketing.notificationId"
            r5.put(r11, r9)
            com.apple.android.music.mediaapi.models.internals.Metrics r9 = r4.getMetrics()
            if (r9 == 0) goto Lb3
            java.lang.String r9 = r9.getItemId()
            goto Lb4
        Lb3:
            r9 = r10
        Lb4:
            java.lang.String r11 = "marketing.itemId"
            r5.put(r11, r9)
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            com.apple.android.music.mediaapi.models.internals.Metrics r11 = r4.getMetrics()
            if (r11 == 0) goto Lce
            java.lang.String r11 = r11.getTargetId()
            goto Lcf
        Lce:
            r11 = r10
        Lcf:
            r9.put(r8, r11)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r12 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.platter
            r9.put(r6, r12)
            java.lang.String r6 = "kind"
            java.lang.String r8 = "upsell"
            r9.put(r6, r8)
            java.lang.String r6 = "cta"
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto Leb
            java.lang.String r3 = r4.getCallToActionLabel()
            goto Lfd
        Leb:
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
            if (r3 == 0) goto Lfc
            com.apple.android.music.mediaapi.models.internals.Title r3 = r3.getTitle()
            if (r3 == 0) goto Lfc
            java.lang.String r3 = r3.getStringForDisplay()
            goto Lfd
        Lfc:
            r3 = r10
        Lfd:
            r9.put(r2, r3)
            r15.add(r9)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r13 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.BUY
            com.apple.android.music.mediaapi.models.internals.Metrics r2 = r4.getMetrics()
            if (r2 == 0) goto L10f
            java.lang.String r10 = r2.getTargetId()
        L10f:
            r14 = r10
            com.apple.android.music.common.BaseActivityFragment r11 = r0.f5237W
            r16 = r1
            r17 = r5
            com.apple.android.music.metrics.b.w(r11, r12, r13, r14, r15, r16, r17)
            return
        L11a:
            java.lang.String r1 = "link"
            boolean r1 = r5.equals(r1)
            if (r1 == 0) goto L1aa
            r4.getUrl()
            r4.getProductCode()
            java.lang.String r1 = r4.getUrl()
            if (r1 == 0) goto L1aa
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            if (r1 == 0) goto L1aa
            java.lang.String r1 = r4.getProductCode()
            p202ja.a1.l(r1)
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            boolean r1 = com.apple.android.music.utils.C4153i.v(r1)
            if (r1 == 0) goto L160
            java.lang.String r1 = r4.getProductCode()
            if (r1 != 0) goto L160
            O4.w r9 = O4.Q.a(r23)
            r12 = 0
            r13 = 0
            r10 = 2131363937(0x7f0a0861, float:1.8347697E38)
            r11 = 0
            r14 = 14
            M9.p.p(r9, r10, r11, r12, r13, r14)
            goto L187
        L160:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r3 = "url"
            java.lang.String r5 = r4.getUrl()
            r1.putString(r3, r5)
            java.lang.String r3 = "fragment_requestcode"
            r5 = 1001(0x3e9, float:1.403E-42)
            r1.putInt(r3, r5)
            O4.w r15 = O4.Q.a(r23)
            r18 = 0
            r19 = 0
            r16 = 2131364443(0x7f0a0a5b, float:1.8348723E38)
            r20 = 12
            r17 = r1
            M9.p.p(r15, r16, r17, r18, r19, r20)
        L187:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.String r3 = "SeeAllPlans"
            java.util.HashMap r5 = J3.B.b(r8, r3)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r7 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            r5.put(r6, r7)
            java.lang.String r4 = r4.getCallToActionLabel()
            r5.put(r2, r4)
            r1.add(r5)
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            com.apple.android.music.metrics.b.v(r0, r7, r2, r3, r1)
        L1aa:
            return
    }
}
