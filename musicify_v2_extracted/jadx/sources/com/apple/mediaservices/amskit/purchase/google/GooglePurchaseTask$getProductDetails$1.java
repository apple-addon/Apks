package com.apple.mediaservices.amskit.purchase.google;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask", f = "GooglePurchaseTask.kt", l = {121, 584}, m = "getProductDetails-7I980sI")
public final class GooglePurchaseTask$getProductDetails$1 extends p150gi.c {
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

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m317getProductDetails7I980sI(null, this);
    }
}
