package p516zb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.SubscriptionStatusRequestKt$getSubscriptionStatusWithServerRefresh$2", f = "SubscriptionStatusRequest.kt", l = {48}, m = "invokeSuspend")
public final class n extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.responses.SubscriptionStatus>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.storeapi.model.responses.SubscriptionStatus.Companion f87334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f87335b;

    public n() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
            r1 = this;
            zb.n r1 = new zb.n
            r0 = 1
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.responses.SubscriptionStatus> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            zb.n r0 = (p516zb.n) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f87335b
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus$Companion r6 = r6.f87334a
            p020ai.r.b(r7)
            goto L4f
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L17:
            p020ai.r.b(r7)
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus$Companion r7 = com.apple.android.music.storeapi.model.responses.SubscriptionStatus.Companion
            tb.c$a r1 = new tb.c$a
            r1.<init>()
            java.lang.String r3 = "getSubscriptionStatusSrv"
            r1.f76189a = r3
            P8.a r3 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r3 = r3.a()
            java.lang.String r3 = r3.a()
            java.lang.String r4 = "guid"
            r1.g(r4, r3)
            java.lang.String r3 = "refresh"
            java.lang.String r4 = "true"
            r1.g(r3, r4)
            tb.b r1 = r1.a()
            r6.f87334a = r7
            r6.f87335b = r2
            java.lang.Object r6 = p400tb.c.a(r1, r6)
            if (r6 != r0) goto L4c
            return r0
        L4c:
            r5 = r7
            r7 = r6
            r6 = r5
        L4f:
            tb.f r7 = (p400tb.f) r7
            H1.n.i(r7)
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r6 = r6.toSubscriptionStatus(r7)
            return r6
    }
}
