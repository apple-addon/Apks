package Qb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.subscription.SubscriptionCoordinator$initiateSubscriptionPurchase$2", f = "SubscriptionCoordinator.kt", l = {222, 264}, m = "invokeSuspend")
public final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super Qb.g>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Qb.a f15806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f15808c;

    public d(java.lang.String r1, kotlin.coroutines.Continuation<? super Qb.d> r2) {
            r0 = this;
            r0.f15808c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            Qb.d r1 = new Qb.d
            java.lang.String r0 = r0.f15808c
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super Qb.g> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Qb.d r0 = (Qb.d) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f15807b
            r2 = 2
            r3 = 0
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L28
            if (r1 == r5) goto L24
            if (r1 != r2) goto L1c
            Qb.a r9 = r9.f15806a
            p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            goto Ldf
        L16:
            r9 = move-exception
            goto L131
        L19:
            r9 = move-exception
            goto L115
        L1c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L24:
            p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            goto L49
        L28:
            p020ai.r.b(r10)
            Qb.a.f15783c = r5
            Qb.a r10 = Qb.a.f15781a
            r10.getClass()
            Qb.a.f15787g = r3
            Qb.a.f15786f = r6
            D1.v.e()     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            java.lang.String r10 = r9.f15808c     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            r9.f15807b = r5     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            byte[] r10 = Hb.v.a(r10)     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            java.lang.Object r10 = Hb.v.c(r10, r9)     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            if (r10 != r0) goto L49
            goto Ldd
        L49:
            com.apple.android.music.storeapi.model.responses.PurchaseStatus r10 = (com.apple.android.music.storeapi.model.responses.PurchaseStatus) r10     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            Qb.a r1 = Qb.a.f15781a     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            r10.getStatus()     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            r10.getFailureType()     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            r10.getCancelPurchaseBatch()     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            r10.getCustomerMessage()     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            r10.getErrorCode()     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            r10.getTriggerDownload()     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            Qb.a r1 = Qb.a.f15781a     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            java.lang.String r7 = r10.getFailureType()     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            if (r7 == 0) goto L72
            java.lang.Long r7 = Gj.v.r(r7)     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            if (r7 == 0) goto L72
            long r7 = r7.longValue()     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            goto L73
        L72:
            r7 = r3
        L73:
            r1.getClass()     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            Qb.a.f15787g = r7     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            r10.getCustomerMessage()     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            java.lang.Boolean r7 = r10.getCancelPurchaseBatch()     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            java.lang.Boolean r8 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            if (r7 == 0) goto L8f
            r10.getCustomerMessage()     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            Qb.g r9 = Qb.g.CANCELLED     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            Qb.a.f15783c = r6
            return r9
        L8f:
            long r7 = Qb.a.f15787g     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            int r3 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r3 == 0) goto L9d
            r10.getCustomerMessage()     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            Qb.g r9 = Qb.g.FAILED     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            Qb.a.f15783c = r6
            return r9
        L9d:
            java.lang.Integer r3 = r10.getStatus()     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            if (r3 == 0) goto Lb1
            int r3 = r3.intValue()     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            if (r3 == 0) goto Lb1
            r10.getCustomerMessage()     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            Qb.g r9 = Qb.g.FAILED     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            Qb.a.f15783c = r6
            return r9
        Lb1:
            java.util.Map r10 = r10.getMetrics()     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            if (r10 == 0) goto Lc9
            boolean r3 = r10.isEmpty()     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            if (r3 == 0) goto Lbe
            goto Lc9
        Lbe:
            com.apple.android.music.figarometrics.events.BuyConfirmedEvent r3 = new com.apple.android.music.figarometrics.events.BuyConfirmedEvent     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type r4 = com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type.SUBSCRIPTION_PURCHASE     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            r3.<init>(r4, r10)     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            com.apple.android.music.metrics.b.s(r3)     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            goto Ld3
        Lc9:
            com.apple.android.music.figarometrics.events.BuyConfirmedEvent r10 = new com.apple.android.music.figarometrics.events.BuyConfirmedEvent     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type r3 = com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type.SUBSCRIPTION_PURCHASE     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            r10.<init>(r3, r6)     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            com.apple.android.music.metrics.b.s(r10)     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
        Ld3:
            r9.f15806a = r1     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            r9.f15807b = r2     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            java.lang.Object r10 = Qb.a.c(r5, r5, r9)     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            if (r10 != r0) goto Lde
        Ldd:
            return r0
        Lde:
            r9 = r1
        Ldf:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r10 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatus) r10     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            r9.getClass()     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            Qb.a.f15788h = r10     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            Qb.a r9 = Qb.a.f15781a     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            r9.getClass()     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r9 = Qb.a.f15788h     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            if (r9 == 0) goto Lfa
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r9 = r9.getMusic()     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            if (r9 == 0) goto Lfa
            com.apple.android.music.model.subscription.MusicStatus r9 = com.apple.android.music.model.subscription.MusicEnumsKt.toMusicStatus(r9)     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            goto Lfb
        Lfa:
            r9 = 0
        Lfb:
            com.apple.android.music.model.subscription.MusicStatus r10 = com.apple.android.music.model.subscription.MusicStatus.ENABLED     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            if (r9 != r10) goto L102
            Qb.g r9 = Qb.g.SUCCESS     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
            goto L104
        L102:
            Qb.g r9 = Qb.g.FAILED     // Catch: java.lang.Throwable -> L16 p400tb.g -> L19 java.io.IOException -> L107 p457wb.t -> L10e
        L104:
            Qb.a.f15783c = r6
            return r9
        L107:
            Qb.a r9 = Qb.a.f15781a     // Catch: java.lang.Throwable -> L16
            Qb.g r9 = Qb.g.FAILED     // Catch: java.lang.Throwable -> L16
            Qb.a.f15783c = r6
            return r9
        L10e:
            Qb.a r9 = Qb.a.f15781a     // Catch: java.lang.Throwable -> L16
            Qb.g r9 = Qb.g.CANCELLED     // Catch: java.lang.Throwable -> L16
            Qb.a.f15783c = r6
            return r9
        L115:
            Qb.a r10 = Qb.a.f15781a     // Catch: java.lang.Throwable -> L16
            int r10 = r9.f76212a     // Catch: java.lang.Throwable -> L16
            com.apple.android.music.figarometrics.events.BuyConfirmedEvent r0 = new com.apple.android.music.figarometrics.events.BuyConfirmedEvent     // Catch: java.lang.Throwable -> L16
            com.apple.android.music.figarometrics.events.BuyConfirmedEvent$Type r1 = com.apple.android.music.figarometrics.events.BuyConfirmedEvent.Type.SUBSCRIPTION_PURCHASE     // Catch: java.lang.Throwable -> L16
            r0.<init>(r1, r10)     // Catch: java.lang.Throwable -> L16
            com.apple.android.music.metrics.b.s(r0)     // Catch: java.lang.Throwable -> L16
            Qb.a r10 = Qb.a.f15781a     // Catch: java.lang.Throwable -> L16
            int r9 = r9.f76212a     // Catch: java.lang.Throwable -> L16
            r10.getClass()     // Catch: java.lang.Throwable -> L16
            Qb.a.f15786f = r9     // Catch: java.lang.Throwable -> L16
            Qb.g r9 = Qb.g.FAILED     // Catch: java.lang.Throwable -> L16
            Qb.a.f15783c = r6
            return r9
        L131:
            Qb.a.f15783c = r6
            throw r9
    }
}
