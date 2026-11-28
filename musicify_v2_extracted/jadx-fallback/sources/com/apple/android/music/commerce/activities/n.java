package com.apple.android.music.commerce.activities;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.activities.StoreBaseActivityKt$forceSubscriptionStatus$1", f = "StoreBaseActivityKt.kt", l = {264}, m = "invokeSuspend")
public final class n extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O4.C1813x f40013b;

    public n(O4.C1813x r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f40013b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.commerce.activities.n r1 = new com.apple.android.music.commerce.activities.n
            O4.x r0 = r0.f40013b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.commerce.activities.n r0 = (com.apple.android.music.commerce.activities.n) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f40012a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L27
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            Qb.a r4 = Qb.a.f15781a
            r3.f40012a = r2
            r4.getClass()
            r1 = 2
            java.lang.Object r4 = Qb.a.d(r4, r2, r3, r1)
            if (r4 != r0) goto L27
            return r0
        L27:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r4 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatus) r4
            if (r4 == 0) goto L30
            O4.x r3 = r3.f40013b
            r3.invoke(r4)
        L30:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
