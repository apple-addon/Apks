package Qb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.subscription.SubscriptionCoordinator$getSubscriptionOfferString$3", f = "SubscriptionCoordinator.kt", l = {654}, m = "invokeSuspend")
public final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f15805b;

    public c(java.lang.String r1, kotlin.coroutines.Continuation<? super Qb.c> r2) {
            r0 = this;
            r0.f15805b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            Qb.c r1 = new Qb.c
            java.lang.String r0 = r0.f15805b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Qb.c r0 = (Qb.c) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f15804a
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L16
            if (r1 != r3) goto Le
            p020ai.r.b(r5)
            goto L42
        Le:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L16:
            p020ai.r.b(r5)
            boolean r5 = p202ja.a1.d()
            if (r5 != 0) goto L20
            goto L76
        L20:
            ja.a1 r5 = p202ja.a1.f60659a
            r5.getClass()
            java.lang.String r5 = p202ja.a1.g()
            int r1 = r5.length()
            if (r1 <= 0) goto L34
            com.apple.android.music.mediaapi.models.internals.SubscriptionOffers r5 = com.apple.android.music.utils.N0.a(r5)
            goto L44
        L34:
            Qb.a r5 = Qb.a.f15781a
            r4.f15804a = r3
            r5.getClass()
            java.lang.Object r5 = Qb.a.g(r2, r4)
            if (r5 != r0) goto L42
            return r0
        L42:
            com.apple.android.music.mediaapi.models.internals.SubscriptionOffers r5 = (com.apple.android.music.mediaapi.models.internals.SubscriptionOffers) r5
        L44:
            java.util.List r0 = r5.getOffers()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L76
            java.util.List r5 = r5.getOffers()
            java.lang.Object r5 = r5.get(r2)
            com.apple.android.music.mediaapi.models.internals.Offer r5 = (com.apple.android.music.mediaapi.models.internals.Offer) r5
            if (r5 == 0) goto L76
            com.apple.android.music.utils.I0 r0 = com.apple.android.music.utils.I0.f51136a
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r4 = r4.f15805b
            r0.getClass()
            java.lang.String r4 = com.apple.android.music.utils.I0.j(r1, r4, r5, r2)
            if (r4 != 0) goto L75
            goto L76
        L75:
            return r4
        L76:
            java.lang.String r4 = ""
            return r4
    }
}
