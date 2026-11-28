package com.apple.mediaservices.amskit.purchase.google;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"LNj/G;", "Lkotlin/Pair;", "Lcom/android/billingclient/api/d;", "", "Ls6/k;", "<anonymous>", "(LNj/G;)Lkotlin/Pair;"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1$resultDeferred$1", f = "GooglePurchaseTask.kt", l = {292}, m = "invokeSuspend")
public final class GooglePurchaseTask$runPurchase$2$purchaseToken$1$resultDeferred$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Pair<? extends com.android.billingclient.api.d, ? extends java.util.List<? extends p377s6.C6267k>>>, java.lang.Object> {
    int label;
    final /* synthetic */ com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask this$0;

    public GooglePurchaseTask$runPurchase$2$purchaseToken$1$resultDeferred$1(com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1$resultDeferred$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1$resultDeferred$1 r1 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1$resultDeferred$1
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r0 = r0.this$0
            r1.<init>(r0, r2)
            return r1
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Pair<com.android.billingclient.api.d, ? extends java.util.List<? extends p377s6.C6267k>>> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1$resultDeferred$1 r0 = (com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1$resultDeferred$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Pair<? extends com.android.billingclient.api.d, ? extends java.util.List<? extends p377s6.C6267k>>> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.label
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            return r4
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r4 = r3.this$0
            Pj.h r4 = com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.access$getPurchaseResults$p(r4)
            r3.label = r2
            java.lang.Object r3 = r4.F(r3)
            if (r3 != r0) goto L27
            return r0
        L27:
            return r3
    }
}
