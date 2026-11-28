package com.apple.mediaservices.amskit.purchase.google;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;", "<anonymous>", "(LNj/G;)Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1", f = "GooglePurchaseTask.kt", l = {294, 299}, m = "invokeSuspend")
public final class GooglePurchaseTask$runPurchase$2$purchaseToken$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.purchase.google.PurchaseToken>, java.lang.Object> {
    final /* synthetic */ android.app.Activity $activity;
    final /* synthetic */ com.android.billingclient.api.e $productDetails;
    final /* synthetic */ com.android.billingclient.api.e.d $subscriptionOfferDetails;
    private /* synthetic */ java.lang.Object L$0;
    int label;
    final /* synthetic */ com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask this$0;

    public GooglePurchaseTask$runPurchase$2$purchaseToken$1(com.android.billingclient.api.e r1, com.android.billingclient.api.e.d r2, com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r3, android.app.Activity r4, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1> r5) {
            r0 = this;
            r0.$productDetails = r1
            r0.$subscriptionOfferDetails = r2
            r0.this$0 = r3
            r0.$activity = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1 r0 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1
            com.android.billingclient.api.e r1 = r6.$productDetails
            com.android.billingclient.api.e$d r2 = r6.$subscriptionOfferDetails
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r3 = r6.this$0
            android.app.Activity r4 = r6.$activity
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r0.L$0 = r7
            return r0
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.purchase.google.PurchaseToken> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1 r0 = (com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.purchase.google.PurchaseToken> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 0
            r3 = 1
            r4 = 2
            if (r1 == 0) goto L23
            if (r1 == r3) goto L1a
            if (r1 != r4) goto L12
            p020ai.r.b(r11)
            goto Lc5
        L12:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1a:
            java.lang.Object r1 = r10.L$0
            Nj.N r1 = (Nj.N) r1
            p020ai.r.b(r11)
            goto Lae
        L23:
            p020ai.r.b(r11)
            java.lang.Object r11 = r10.L$0
            Nj.G r11 = (Nj.G) r11
            com.android.billingclient.api.c$a r1 = new com.android.billingclient.api.c$a
            r1.<init>()
            com.android.billingclient.api.c$c$a r5 = new com.android.billingclient.api.c$c$a
            r5.<init>()
            r6 = 0
            r5.f37671c = r6
            r5.f37670b = r3
            r1.f37662b = r5
            com.android.billingclient.api.c$b$a r5 = new com.android.billingclient.api.c$b$a
            r5.<init>()
            com.android.billingclient.api.e r6 = r10.$productDetails
            r5.f37665a = r6
            com.android.billingclient.api.e$a r7 = r6.a()
            if (r7 == 0) goto L5b
            com.android.billingclient.api.e$a r7 = r6.a()
            r7.getClass()
            com.android.billingclient.api.e$a r6 = r6.a()
            java.lang.String r6 = r6.f37692d
            if (r6 == 0) goto L5b
            r5.f37666b = r6
        L5b:
            com.android.billingclient.api.e$d r6 = r10.$subscriptionOfferDetails
            java.lang.String r6 = r6.f37705c
            boolean r7 = android.text.TextUtils.isEmpty(r6)
            if (r7 != 0) goto L114
            r5.f37666b = r6
            com.android.billingclient.api.e r6 = r5.f37665a
            if (r6 == 0) goto L10c
            com.android.billingclient.api.c$b r6 = new com.android.billingclient.api.c$b
            r6.<init>(r5)
            java.util.List r5 = Bd.c.l(r6)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>(r5)
            r1.f37661a = r6
            com.android.billingclient.api.c r1 = r1.a()
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r5 = r10.this$0
            Pj.h r5 = com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.access$getPurchaseResults$p(r5)
            r5.B()
            Nj.I r5 = Nj.I.UNDISPATCHED
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1$resultDeferred$1 r6 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1$resultDeferred$1
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r7 = r10.this$0
            r6.<init>(r7, r2)
            Nj.O r11 = Nj.C1699g.a(r11, r2, r5, r6, r3)
            Oj.e r5 = Uj.q.f22955a
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1 r6 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r7 = r10.this$0
            android.app.Activity r8 = r10.$activity
            r6.<init>(r7, r8, r1, r2)
            r10.L$0 = r11
            r10.label = r3
            java.lang.Object r1 = Nj.C1699g.f(r5, r6, r10)
            if (r1 != r0) goto Lab
            goto Lc4
        Lab:
            r9 = r1
            r1 = r11
            r11 = r9
        Lae:
            java.lang.String r3 = "withContext(...)"
            kotlin.jvm.internal.l.f(r11, r3)
            com.android.billingclient.api.d r11 = (com.android.billingclient.api.d) r11
            java.lang.String r3 = "launchBillingFlow"
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTaskKt.access$requireSuccessfulBillingResult(r11, r3)
            r10.L$0 = r2
            r10.label = r4
            java.lang.Object r11 = r1.l(r10)
            if (r11 != r0) goto Lc5
        Lc4:
            return r0
        Lc5:
            kotlin.Pair r11 = (kotlin.Pair) r11
            java.lang.Object r10 = r11.component1()
            com.android.billingclient.api.d r10 = (com.android.billingclient.api.d) r10
            java.lang.Object r11 = r11.component2()
            java.util.List r11 = (java.util.List) r11
            java.lang.String r0 = "purchase"
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTaskKt.access$requireSuccessfulBillingResult(r10, r0)
            if (r11 == 0) goto L100
            java.lang.Object r10 = p042bi.v.d0(r11)
            s6.k r10 = (p377s6.C6267k) r10
            if (r10 == 0) goto Lf4
            java.lang.String r10 = r10.a()
            java.lang.String r11 = "getPurchaseToken(...)"
            kotlin.jvm.internal.l.f(r10, r11)
            java.lang.String r10 = com.apple.mediaservices.amskit.purchase.google.PurchaseToken.m336constructorimpl(r10)
            com.apple.mediaservices.amskit.purchase.google.PurchaseToken r10 = com.apple.mediaservices.amskit.purchase.google.PurchaseToken.m335boximpl(r10)
            return r10
        Lf4:
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError r0 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError
            r2 = 0
            r3 = 0
            java.lang.String r1 = "Purchases list is empty"
            r4 = 6
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
        L100:
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError r1 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError
            r3 = 0
            r4 = 0
            java.lang.String r2 = "null purchase list"
            r5 = 6
            r6 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            throw r1
        L10c:
            java.lang.NullPointerException r10 = new java.lang.NullPointerException
            java.lang.String r11 = "ProductDetails is required for constructing ProductDetailsParams."
            r10.<init>(r11)
            throw r10
        L114:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "offerToken can not be empty"
            r10.<init>(r11)
            throw r10
    }
}
