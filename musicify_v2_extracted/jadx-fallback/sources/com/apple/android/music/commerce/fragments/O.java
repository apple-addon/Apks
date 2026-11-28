package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.fragments.StorePageFragment$continueWithPurchase$1", f = "StorePageFragment.kt", l = {1618}, m = "invokeSuspend")
public final class O extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.commerce.fragments.StorePageFragment f40096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.commerce.fragments.StorePageFragment f40098c;

    public O(com.apple.android.music.commerce.fragments.StorePageFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.fragments.O> r2) {
            r0 = this;
            r0.f40098c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.commerce.fragments.O r1 = new com.apple.android.music.commerce.fragments.O
            com.apple.android.music.commerce.fragments.StorePageFragment r0 = r0.f40098c
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.commerce.fragments.O r0 = (com.apple.android.music.commerce.fragments.O) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f40097b
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            com.apple.android.music.commerce.fragments.StorePageFragment r5 = r5.f40096a
            p020ai.r.b(r6)
            goto L39
        Lf:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L17:
            p020ai.r.b(r6)
            com.apple.android.music.commerce.fragments.StorePageFragment r6 = r5.f40098c
            com.apple.android.music.commerce.WebViewModel r1 = r6.A1()
            java.lang.String r1 = r1.getBuyParams()
            if (r1 == 0) goto L3e
            Qb.a r3 = Qb.a.f15781a
            r5.f40096a = r6
            r5.f40097b = r2
            r3.getClass()
            java.lang.Object r5 = Qb.a.l(r1, r5)
            if (r5 != r0) goto L36
            return r0
        L36:
            r4 = r6
            r6 = r5
            r5 = r4
        L39:
            Qb.g r6 = (Qb.g) r6
            com.apple.android.music.commerce.fragments.StorePageFragment.l1(r5, r6)
        L3e:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
