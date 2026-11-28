package com.apple.android.music.commerce.billing.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.android.music.commerce.billing.repository.BillingDataRepository$ackPurchases$2$1", f = "BillingDataRepository.kt", l = {119}, m = "invokeSuspend")
public final class BillingDataRepository$ackPurchases$2$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ com.apple.android.music.commerce.model.AMPurchase $it;
    final /* synthetic */ kotlin.jvm.internal.B $purchasedAcked;
    int label;
    final /* synthetic */ com.apple.android.music.commerce.billing.repository.BillingDataRepository this$0;

    public BillingDataRepository$ackPurchases$2$1(com.apple.android.music.commerce.model.AMPurchase r1, com.apple.android.music.commerce.billing.repository.BillingDataRepository r2, kotlin.jvm.internal.B r3, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.repository.BillingDataRepository$ackPurchases$2$1> r4) {
            r0 = this;
            r0.$it = r1
            r0.this$0 = r2
            r0.$purchasedAcked = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.commerce.billing.repository.BillingDataRepository$ackPurchases$2$1 r3 = new com.apple.android.music.commerce.billing.repository.BillingDataRepository$ackPurchases$2$1
            com.apple.android.music.commerce.model.AMPurchase r0 = r2.$it
            com.apple.android.music.commerce.billing.repository.BillingDataRepository r1 = r2.this$0
            kotlin.jvm.internal.B r2 = r2.$purchasedAcked
            r3.<init>(r0, r1, r2, r4)
            return r3
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.commerce.billing.repository.BillingDataRepository$ackPurchases$2$1 r0 = (com.apple.android.music.commerce.billing.repository.BillingDataRepository$ackPurchases$2$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L2a
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            com.apple.android.music.commerce.model.AMPurchase r5 = r4.$it
            java.util.Objects.toString(r5)
            com.apple.android.music.commerce.billing.repository.BillingDataRepository r5 = r4.this$0
            com.apple.android.music.commerce.model.AMPurchase r1 = r4.$it
            r4.label = r2
            java.lang.Object r5 = r5.updatePurchaseToken(r1, r4)
            if (r5 != r0) goto L2a
            return r0
        L2a:
            com.apple.android.music.commerce.model.UpdateTokenResponse r5 = (com.apple.android.music.commerce.model.UpdateTokenResponse) r5
            r0 = 0
            if (r5 == 0) goto L34
            java.lang.String r1 = r5.getError()
            goto L35
        L34:
            r1 = r0
        L35:
            if (r1 != 0) goto L45
            if (r5 == 0) goto L3e
            J7.c[] r1 = r5.getErrors()
            goto L3f
        L3e:
            r1 = r0
        L3f:
            if (r1 == 0) goto L73
            int r1 = r1.length
            if (r1 != 0) goto L45
            goto L73
        L45:
            if (r5 == 0) goto L4a
            r5.getError()
        L4a:
            if (r5 == 0) goto L4f
            r5.getErrors()
        L4f:
            if (r5 == 0) goto L54
            r5.getResponseCode()
        L54:
            if (r5 == 0) goto L5a
            java.lang.Integer r0 = r5.getResponseCode()
        L5a:
            if (r0 == 0) goto L73
            com.apple.android.music.figarometrics.events.BuyConfirmedEvent r0 = new com.apple.android.music.figarometrics.events.BuyConfirmedEvent
            com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type r1 = com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type.SUBSCRIPTION_PURCHASE
            java.lang.Integer r5 = r5.getResponseCode()
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r5, r3)
            int r5 = r5.intValue()
            r0.<init>(r1, r5)
            com.apple.android.music.metrics.b.s(r0)
        L73:
            kotlin.jvm.internal.B r4 = r4.$purchasedAcked
            r4.f62965a = r2
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
