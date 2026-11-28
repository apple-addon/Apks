package com.apple.mediaservices.amskit.purchase.google;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LNj/G;", "Lcom/android/billingclient/api/d;", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(LNj/G;)Lcom/android/billingclient/api/d;"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1", f = "GooglePurchaseTask.kt", l = {}, m = "invokeSuspend")
public final class GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.android.billingclient.api.d>, java.lang.Object> {
    final /* synthetic */ android.app.Activity $activity;
    final /* synthetic */ com.android.billingclient.api.c $flowParams;
    int label;
    final /* synthetic */ com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask this$0;

    public GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1(com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r1, android.app.Activity r2, com.android.billingclient.api.c r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1> r4) {
            r0 = this;
            r0.this$0 = r1
            r0.$activity = r2
            r0.$flowParams = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1 r3 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r0 = r2.this$0
            android.app.Activity r1 = r2.$activity
            com.android.billingclient.api.c r2 = r2.$flowParams
            r3.<init>(r0, r1, r2, r4)
            return r3
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.android.billingclient.api.d> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1 r0 = (com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.android.billingclient.api.d> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r1.label
            if (r0 != 0) goto L18
            p020ai.r.b(r2)
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r2 = r1.this$0
            com.android.billingclient.api.a r2 = com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.access$getBillingClient$p(r2)
            android.app.Activity r0 = r1.$activity
            com.android.billingclient.api.c r1 = r1.$flowParams
            com.android.billingclient.api.d r1 = r2.c(r0, r1)
            return r1
        L18:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
    }
}
