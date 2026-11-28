package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class P implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19231c;

    public /* synthetic */ P(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f19229a = r2
            r0.f19230b = r1
            r0.f19231c = r3
            r0.<init>()
            return
    }

    public /* synthetic */ P(p308oi.p r2, com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.e.C0523e r3) {
            r1 = this;
            r0 = 2
            r1.f19229a = r0
            r1.<init>()
            r1.f19231c = r2
            r1.f19230b = r3
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r11) {
            r10 = this;
            r0 = 0
            java.lang.Object r1 = r10.f19231c
            java.lang.Object r2 = r10.f19230b
            int r10 = r10.f19229a
            switch(r10) {
                case 0: goto L293;
                case 1: goto L21c;
                case 2: goto L20d;
                case 3: goto L41;
                case 4: goto L32;
                default: goto La;
            }
        La:
            V0.M r11 = (V0.M) r11
            java.lang.String r10 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r11, r10)
            oi.a r2 = (p308oi.a) r2
            java.lang.Object r10 = r2.invoke()
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            r11.r(r10)
            oi.a r1 = (p308oi.a) r1
            java.lang.Object r10 = r1.invoke()
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            r11.F(r10)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L32:
            o5.a r11 = (p295o5.a) r11
            com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl r2 = (com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl) r2
            com.apple.android.music.data.emoji.db.entities.EmojiGroup r1 = (com.apple.android.music.data.emoji.db.entities.EmojiGroup) r1
            long r10 = com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl.i(r2, r1, r11)
            java.lang.Long r10 = java.lang.Long.valueOf(r10)
            return r10
        L41:
            com.apple.android.music.commerce.model.FuseSkuDetailsResponse r11 = (com.apple.android.music.commerce.model.FuseSkuDetailsResponse) r11
            com.apple.android.music.commerce.fragments.OffersFragment r2 = (com.apple.android.music.commerce.fragments.OffersFragment) r2
            boolean r10 = r2.f40108y
            r3 = 0
            if (r10 != 0) goto Lde
            r10 = 1
            r2.f40108y = r10
            android.os.Bundle r4 = r2.getArguments()
            if (r4 == 0) goto L5a
            java.lang.String r5 = "pageParams"
            java.io.Serializable r4 = r4.getSerializable(r5)
            goto L5b
        L5a:
            r4 = r3
        L5b:
            boolean r5 = r4 instanceof java.util.Map
            if (r5 == 0) goto L62
            java.util.Map r4 = (java.util.Map) r4
            goto L63
        L62:
            r4 = r3
        L63:
            if (r4 == 0) goto L6e
            java.lang.String r5 = "url"
            java.lang.Object r4 = r4.get(r5)
            java.lang.String r4 = (java.lang.String) r4
            goto L6f
        L6e:
            r4 = r3
        L6f:
            if (r4 == 0) goto L82
            android.net.Uri r4 = android.net.Uri.parse(r4)
            java.lang.String r5 = r2.f40099c
            java.lang.String r4 = r4.getQueryParameter(r5)
            java.lang.String r5 = r2.f40100d
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            goto L83
        L82:
            r4 = r0
        L83:
            if (r4 != 0) goto L97
            android.os.Bundle r4 = r2.getArguments()
            if (r4 == 0) goto L94
            java.lang.String r5 = "key_preselectfamilyplan"
            boolean r4 = r4.getBoolean(r5)
            if (r4 != r10) goto L94
            goto L95
        L94:
            r10 = r0
        L95:
            if (r10 == 0) goto Lde
        L97:
            java.util.List r10 = r11.getSkuList()
            if (r10 == 0) goto Lcc
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r10 = r10.iterator()
        La8:
            boolean r5 = r10.hasNext()
            if (r5 == 0) goto Lbf
            java.lang.Object r5 = r10.next()
            r6 = r5
            com.apple.android.music.commerce.model.FuseSkuDetails r6 = (com.apple.android.music.commerce.model.FuseSkuDetails) r6
            boolean r6 = r6.isFamily()
            if (r6 == 0) goto La8
            r4.add(r5)
            goto La8
        Lbf:
            java.lang.Object r10 = p042bi.v.e0(r0, r4)
            com.apple.android.music.commerce.model.FuseSkuDetails r10 = (com.apple.android.music.commerce.model.FuseSkuDetails) r10
            if (r10 == 0) goto Lcc
            java.lang.String r10 = r10.getSku()
            goto Lcd
        Lcc:
            r10 = r3
        Lcd:
            if (r10 == 0) goto Lde
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r4 = r2.n1()
            java.util.List r5 = r11.getSkuList()
            com.apple.android.music.commerce.model.FuseSkuDetails r10 = com.apple.android.music.commerce.fragments.OffersFragment.o1(r10, r5)
            r4.setSelectedOffer(r10)
        Lde:
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r10 = r2.n1()
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r4 = r2.n1()
            com.apple.android.music.commerce.model.FuseSkuDetails r4 = r4.getSelectedOffer()
            if (r4 == 0) goto L10f
            java.util.List r4 = r11.getSkuList()
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r5 = r2.n1()
            com.apple.android.music.commerce.model.FuseSkuDetails r5 = r5.getSelectedOffer()
            if (r5 == 0) goto Lff
            java.lang.String r5 = r5.getSku()
            goto L100
        Lff:
            r5 = r3
        L100:
            com.apple.android.music.commerce.model.FuseSkuDetails r4 = com.apple.android.music.commerce.fragments.OffersFragment.o1(r5, r4)
            if (r4 != 0) goto L11b
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r4 = r2.n1()
            com.apple.android.music.commerce.model.FuseSkuDetails r4 = r4.getSelectedOffer()
            goto L11b
        L10f:
            java.util.List r4 = r11.getSkuList()
            java.lang.String r5 = r11.getDefaultSkuId()
            com.apple.android.music.commerce.model.FuseSkuDetails r4 = com.apple.android.music.commerce.fragments.OffersFragment.o1(r5, r4)
        L11b:
            r10.setSelectedOffer(r4)
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r10 = r2.n1()
            com.apple.android.music.commerce.model.FuseSkuDetails r10 = r10.getSelectedOffer()
            if (r10 == 0) goto L136
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r10 = r2.n1()
            com.apple.android.music.commerce.model.FuseSkuDetails r10 = r10.getSelectedOffer()
            kotlin.jvm.internal.l.d(r10)
            r2.q1(r10)
        L136:
            java.util.List r10 = r11.getSkuList()
            r4 = r10
            java.util.Collection r4 = (java.util.Collection) r4
            if (r4 == 0) goto L1ac
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L146
            goto L1ac
        L146:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r5 = r10
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r6 = r5.iterator()
        L152:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L16f
            java.lang.Object r7 = r6.next()
            r8 = r7
            com.apple.android.music.commerce.model.FuseSkuDetails r8 = (com.apple.android.music.commerce.model.FuseSkuDetails) r8
            boolean r9 = r8.isFamily()
            if (r9 != 0) goto L152
            boolean r8 = r8.isStudent()
            if (r8 != 0) goto L152
            r4.add(r7)
            goto L152
        L16f:
            java.util.Iterator r6 = r5.iterator()
        L173:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L18a
            java.lang.Object r7 = r6.next()
            r8 = r7
            com.apple.android.music.commerce.model.FuseSkuDetails r8 = (com.apple.android.music.commerce.model.FuseSkuDetails) r8
            boolean r8 = r8.isFamily()
            if (r8 == 0) goto L173
            r4.add(r7)
            goto L173
        L18a:
            java.util.Iterator r5 = r5.iterator()
        L18e:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L1a5
            java.lang.Object r6 = r5.next()
            r7 = r6
            com.apple.android.music.commerce.model.FuseSkuDetails r7 = (com.apple.android.music.commerce.model.FuseSkuDetails) r7
            boolean r7 = r7.isStudent()
            if (r7 == 0) goto L18e
            r4.add(r6)
            goto L18e
        L1a5:
            r10.size()
            r4.toString()
            r10 = r4
        L1ac:
            com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController r1 = (com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController) r1
            r1.setData(r10)
            java.util.List r10 = r11.getSkuList()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r4 = r10
            java.util.Collection r4 = (java.util.Collection) r4
            if (r4 == 0) goto L1e0
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L1c6
            goto L1e0
        L1c6:
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r10 = r10.iterator()
        L1cc:
            boolean r4 = r10.hasNext()
            if (r4 == 0) goto L1e0
            java.lang.Object r4 = r10.next()
            com.apple.android.music.commerce.model.FuseSkuDetails r4 = (com.apple.android.music.commerce.model.FuseSkuDetails) r4
            java.lang.String r4 = r4.getId()
            r1.add(r4)
            goto L1cc
        L1e0:
            r2.f40101e = r1
            com.apple.android.music.metrics.b r10 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.metrics.c.i(r2, r3)
            com.apple.android.music.common.views.CustomTextButton r10 = r2.f40104h
            if (r10 == 0) goto L1f3
            com.apple.android.music.commerce.fragments.s r1 = new com.apple.android.music.commerce.fragments.s
            r1.<init>(r2, r0, r11)
            r10.setOnClickListener(r1)
        L1f3:
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r10 = r2.n1()
            boolean r10 = r10.getContinuePurchaseAfterAuth()
            if (r10 == 0) goto L207
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r10 = r2.n1()
            r10.setContinuePurchaseAfterAuth(r0)
            r2.p1(r11)
        L207:
            r2.showLoader(r0, r0)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L20d:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r10 = r11.booleanValue()
            oi.p r1 = (p308oi.p) r1
            com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$e$e r2 = (com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.e.C0523e) r2
            kotlin.Unit r10 = com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.a(r1, r2, r10)
            return r10
        L21c:
            X0.g r11 = (X0.g) r11
            java.lang.String r10 = "$this$colorBlob"
            kotlin.jvm.internal.l.g(r11, r10)
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r10 = r2.getFirst()
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            r0 = -1100585370(0xffffffffbe666666, float:-0.225)
            float r10 = r10 * r0
            java.lang.Object r0 = r2.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r3 = -1095552205(0xffffffffbeb33333, float:-0.35)
            float r0 = r0 * r3
            java.lang.Object r2 = r2.getSecond()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            Ta.f r1 = (Ta.C2381f) r1
            Ta.b r3 = r1.f21290c
            kotlin.Pair r3 = r3.b()
            java.lang.Object r3 = r3.getSecond()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            float r3 = -r3
            float r2 = r2 * r3
            float r2 = r2 + r0
            r11.a(r10, r2)
            Ta.b r10 = r1.f21289b
            kotlin.Pair r0 = r10.b()
            java.lang.Object r0 = r0.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r1 = 1055286886(0x3ee66666, float:0.45)
            float r0 = r0 * r1
            kotlin.Pair r10 = r10.b()
            java.lang.Object r10 = r10.getSecond()
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            r1 = 1041865114(0x3e19999a, float:0.15)
            float r10 = r10 * r1
            long r1 = r11.t()
            r11.b(r0, r10, r1)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L293:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r10 = r11.booleanValue()
            S9.e r2 = (S9.e) r2
            oi.p r1 = (p308oi.p) r1
            kotlin.Unit r10 = com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.c(r2, r1, r10)
            return r10
    }
}
