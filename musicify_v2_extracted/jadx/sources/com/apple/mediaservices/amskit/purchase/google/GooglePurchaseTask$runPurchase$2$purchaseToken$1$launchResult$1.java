package com.apple.mediaservices.amskit.purchase.google;

import Nj.G;
import android.app.Activity;
import com.android.billingclient.api.d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LNj/G;", "Lcom/android/billingclient/api/d;", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(LNj/G;)Lcom/android/billingclient/api/d;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1", f = "GooglePurchaseTask.kt", l = {}, m = "invokeSuspend")
public final class GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1 extends i implements p<G, Continuation<? super d>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ com.android.billingclient.api.c $flowParams;
    int label;
    final /* synthetic */ GooglePurchaseTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1(GooglePurchaseTask googlePurchaseTask, Activity activity, com.android.billingclient.api.c cVar, Continuation<? super GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1> continuation) {
        super(2, continuation);
        this.this$0 = googlePurchaseTask;
        this.$activity = activity;
        this.$flowParams = cVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1(this.this$0, this.$activity, this.$flowParams, continuation);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r.b(obj);
        return this.this$0.billingClient.c(this.$activity, this.$flowParams);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super d> continuation) {
        return ((GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }
}
