package com.apple.mediaservices.amskit.purchase.google;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask", m24904f = "GooglePurchaseTask.kt", m24905l = {121, 584}, m24906m = "getProductDetails-7I980sI")
public final class GooglePurchaseTask$getProductDetails$1 extends AbstractC18775c {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GooglePurchaseTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GooglePurchaseTask$getProductDetails$1(GooglePurchaseTask googlePurchaseTask, Continuation<? super GooglePurchaseTask$getProductDetails$1> continuation) {
        super(continuation);
        this.this$0 = googlePurchaseTask;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m32622getProductDetails7I980sI(null, this);
    }
}
