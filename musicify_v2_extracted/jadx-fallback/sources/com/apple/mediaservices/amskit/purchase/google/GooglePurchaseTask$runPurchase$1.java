package com.apple.mediaservices.amskit.purchase.google;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p150gi.e(c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask", f = "GooglePurchaseTask.kt", l = {243, 245, 247, 252, 273, 311, 338}, m = "runPurchase-nV0Vn4s")
public final class GooglePurchaseTask$runPurchase$1 extends p150gi.c {
    int I$0;
    java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    java.lang.Object L$3;
    java.lang.Object L$4;
    java.lang.Object L$5;
    java.lang.Object L$6;
    java.lang.Object L$7;
    java.lang.Object L$8;
    java.lang.Object L$9;
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask this$0;

    public GooglePurchaseTask$runPurchase$1(com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            r9.result = r10
            int r10 = r9.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r10 = r10 | r0
            r9.label = r10
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r0 = r9.this$0
            r6 = 0
            r7 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r8 = r9
            java.lang.Object r9 = com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.m312access$runPurchasenV0Vn4s(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
    }
}
