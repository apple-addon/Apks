package com.apple.mediaservices.amskit.purchase.google;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Ls6/i;", "<anonymous>", "(LNj/G;)Ls6/i;"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$showInAppMessages$3$1", f = "GooglePurchaseTask.kt", l = {582}, m = "invokeSuspend")
public final class GooglePurchaseTask$showInAppMessages$3$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super p377s6.C6265i>, java.lang.Object> {
    final /* synthetic */ android.app.Activity $activity;
    final /* synthetic */ p377s6.C6263g $params;
    java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    int label;
    final /* synthetic */ com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask this$0;

    public GooglePurchaseTask$showInAppMessages$3$1(com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r1, android.app.Activity r2, p377s6.C6263g r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$showInAppMessages$3$1> r4) {
            r0 = this;
            r0.this$0 = r1
            r0.$activity = r2
            r0.$params = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$showInAppMessages$3$1 r3 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$showInAppMessages$3$1
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r0 = r2.this$0
            android.app.Activity r1 = r2.$activity
            s6.g r2 = r2.$params
            r3.<init>(r0, r1, r2, r4)
            return r3
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super p377s6.C6265i> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$showInAppMessages$3$1 r0 = (com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$showInAppMessages$3$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super p377s6.C6265i> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.label
            r2 = 1
            if (r1 == 0) goto L21
            if (r1 != r2) goto L19
            java.lang.Object r0 = r12.L$2
            s6.g r0 = (p377s6.C6263g) r0
            java.lang.Object r0 = r12.L$1
            android.app.Activity r0 = (android.app.Activity) r0
            java.lang.Object r12 = r12.L$0
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r12 = (com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask) r12
            p020ai.r.b(r13)
            return r13
        L19:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L21:
            p020ai.r.b(r13)
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask r13 = r12.this$0
            android.app.Activity r1 = r12.$activity
            s6.g r3 = r12.$params
            r12.L$0 = r13
            r12.L$1 = r1
            r12.L$2 = r3
            r12.label = r2
            Nj.l r4 = new Nj.l
            kotlin.coroutines.Continuation r12 = com.apple.android.music.library3.W.c(r12)
            r4.<init>(r2, r12)
            r4.s()
            com.android.billingclient.api.a r12 = com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.access$getBillingClient$p(r13)
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$showInAppMessages$3$1$1$launchResult$1 r13 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$showInAppMessages$3$1$1$launchResult$1
            r13.<init>(r4)
            com.android.billingclient.api.b r12 = (com.android.billingclient.api.b) r12
            boolean r2 = r12.H()
            r5 = 5
            java.lang.String r6 = "BillingClient"
            if (r2 != 0) goto L5b
            int r12 = com.google.android.gms.internal.play_billing.C.f53942a
            android.util.Log.isLoggable(r6, r5)
            com.android.billingclient.api.d r12 = com.android.billingclient.api.i.f37737j
            goto Le3
        L5b:
            boolean r2 = r12.f37648q
            if (r2 != 0) goto L68
            int r12 = com.google.android.gms.internal.play_billing.C.f53942a
            android.util.Log.isLoggable(r6, r5)
            com.android.billingclient.api.d r12 = com.android.billingclient.api.i.f37746t
            goto Le3
        L68:
            r2 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r2 = r1.findViewById(r2)
            android.os.IBinder r7 = r2.getWindowToken()
            if (r7 != 0) goto L7a
            int r8 = com.google.android.gms.internal.play_billing.C.f53942a
            android.util.Log.isLoggable(r6, r5)
        L7a:
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>()
            r2.getGlobalVisibleRect(r5)
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r6 = "KEY_WINDOW_TOKEN"
            r2.putBinder(r6, r7)
            int r6 = r5.left
            java.lang.String r7 = "KEY_DIMEN_LEFT"
            r2.putInt(r7, r6)
            int r6 = r5.top
            java.lang.String r7 = "KEY_DIMEN_TOP"
            r2.putInt(r7, r6)
            int r6 = r5.right
            java.lang.String r7 = "KEY_DIMEN_RIGHT"
            r2.putInt(r7, r6)
            int r5 = r5.bottom
            java.lang.String r6 = "KEY_DIMEN_BOTTOM"
            r2.putInt(r6, r5)
            java.lang.String r5 = r12.f37635c
            java.lang.String r6 = "playBillingLibraryVersion"
            r2.putString(r6, r5)
            java.lang.String r5 = r12.f37636d
            if (r5 == 0) goto Lb8
            java.lang.String r6 = "playBillingLibraryWrapperVersion"
            r2.putString(r6, r5)
        Lb8:
            java.util.ArrayList r3 = r3.f75285a
            java.lang.String r5 = "KEY_CATEGORY_IDS"
            r2.putIntegerArrayList(r5, r3)
            r3 = 0
            boolean r5 = android.text.TextUtils.isEmpty(r3)
            if (r5 != 0) goto Lcb
            java.lang.String r5 = "accountName"
            r2.putString(r5, r3)
        Lcb:
            android.os.Handler r10 = r12.f37637e
            s6.A r3 = new s6.A
            r3.<init>(r12, r10, r13)
            s6.x r6 = new s6.x
            r6.<init>(r12, r2, r1, r3)
            java.util.concurrent.ExecutorService r11 = r12.g()
            r7 = 5000(0x1388, double:2.4703E-320)
            r9 = 0
            com.android.billingclient.api.b.h(r6, r7, r9, r10, r11)
            com.android.billingclient.api.d r12 = com.android.billingclient.api.i.f37736i
        Le3:
            java.lang.String r13 = "showInAppMessages(...)"
            kotlin.jvm.internal.l.f(r12, r13)
            java.lang.String r13 = "showInAppMessages"
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTaskKt.access$requireSuccessfulBillingResult(r12, r13)
            java.lang.Object r12 = r4.r()
            if (r12 != r0) goto Lf4
            return r0
        Lf4:
            return r12
    }
}
