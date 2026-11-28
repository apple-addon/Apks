package com.apple.mediaservices.amskit.purchase.google;

import Nj.G;
import android.app.Activity;
import com.apple.android.music.playback.BR;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;", "<anonymous>", "(LNj/G;)Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1", f = "GooglePurchaseTask.kt", l = {BR.moduleFcKind, BR.needsInputCode}, m = "invokeSuspend")
public final class GooglePurchaseTask$runPurchase$2$purchaseToken$1 extends i implements p<G, Continuation<? super PurchaseToken>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ com.android.billingclient.api.e $productDetails;
    final /* synthetic */ com.android.billingclient.api.e.d $subscriptionOfferDetails;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ GooglePurchaseTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GooglePurchaseTask$runPurchase$2$purchaseToken$1(com.android.billingclient.api.e eVar, com.android.billingclient.api.e.d dVar, GooglePurchaseTask googlePurchaseTask, Activity activity, Continuation<? super GooglePurchaseTask$runPurchase$2$purchaseToken$1> continuation) {
        super(2, continuation);
        this.$productDetails = eVar;
        this.$subscriptionOfferDetails = dVar;
        this.this$0 = googlePurchaseTask;
        this.$activity = activity;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GooglePurchaseTask$runPurchase$2$purchaseToken$1 googlePurchaseTask$runPurchase$2$purchaseToken$1 = new GooglePurchaseTask$runPurchase$2$purchaseToken$1(this.$productDetails, this.$subscriptionOfferDetails, this.this$0, this.$activity, continuation);
        googlePurchaseTask$runPurchase$2$purchaseToken$1.L$0 = obj;
        return googlePurchaseTask$runPurchase$2$purchaseToken$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00c2, code lost:
    
        if (r11 == r0) goto L25;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super PurchaseToken> continuation) {
        return ((GooglePurchaseTask$runPurchase$2$purchaseToken$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }
}
