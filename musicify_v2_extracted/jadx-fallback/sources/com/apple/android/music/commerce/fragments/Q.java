package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.fragments.StorePageFragment$handleProtocolActionEvent$1", f = "StorePageFragment.kt", l = {1469}, m = "invokeSuspend")
public final class Q extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f40129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.commerce.fragments.StorePageFragment f40130c;

    public Q(java.lang.String r1, com.apple.android.music.commerce.fragments.StorePageFragment r2, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.fragments.Q> r3) {
            r0 = this;
            r0.f40129b = r1
            r0.f40130c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.commerce.fragments.Q r2 = new com.apple.android.music.commerce.fragments.Q
            java.lang.String r0 = r1.f40129b
            com.apple.android.music.commerce.fragments.StorePageFragment r1 = r1.f40130c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.commerce.fragments.Q r0 = (com.apple.android.music.commerce.fragments.Q) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f40128a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L28
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            Qb.a r4 = Qb.a.f15781a
            r3.f40128a = r2
            java.lang.String r1 = r3.f40129b
            r4.getClass()
            java.lang.Object r4 = Qb.a.l(r1, r3)
            if (r4 != r0) goto L28
            return r0
        L28:
            Qb.g r4 = (Qb.g) r4
            com.apple.android.music.commerce.fragments.StorePageFragment r3 = r3.f40130c
            com.apple.android.music.commerce.fragments.StorePageFragment.l1(r3, r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
