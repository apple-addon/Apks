package com.apple.mediaservices.amskit.purchase.google;

import ai.C8541r;
import android.app.Activity;
import com.android.billingclient.api.C10475c;
import com.android.billingclient.api.C10476d;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"LNj/G;", "Lcom/android/billingclient/api/d;", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(LNj/G;)Lcom/android/billingclient/api/d;"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1", m24904f = "GooglePurchaseTask.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C10476d>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ C10475c $flowParams;
    int label;
    final /* synthetic */ GooglePurchaseTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1(GooglePurchaseTask googlePurchaseTask, Activity activity, C10475c c10475c, Continuation<? super GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1> continuation) {
        super(2, continuation);
        this.this$0 = googlePurchaseTask;
        this.$activity = activity;
        this.$flowParams = c10475c;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1(this.this$0, this.$activity, this.$flowParams, continuation);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        return this.this$0.billingClient.mo14999c(this.$activity, this.$flowParams);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C10476d> continuation) {
        return ((GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }
}
