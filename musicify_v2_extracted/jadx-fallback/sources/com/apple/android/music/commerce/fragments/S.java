package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.fragments.StorePageFragment$handleProtocolActionEvent$2", f = "StorePageFragment.kt", l = {1484}, m = "invokeSuspend")
public final class S extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f40132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.commerce.fragments.StorePageFragment f40133c;

    public S(com.apple.android.music.commerce.fragments.StorePageFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.fragments.S> r2) {
            r0 = this;
            r0.f40133c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.commerce.fragments.S r0 = new com.apple.android.music.commerce.fragments.S
            com.apple.android.music.commerce.fragments.StorePageFragment r1 = r1.f40133c
            r0.<init>(r1, r3)
            r0.f40132b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.commerce.fragments.S r0 = (com.apple.android.music.commerce.fragments.S) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f40131a
            r2 = 1
            com.apple.android.music.commerce.fragments.StorePageFragment r3 = r4.f40133c
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r4 = r4.f40132b
            com.apple.android.music.commerce.fragments.StorePageFragment r4 = (com.apple.android.music.commerce.fragments.StorePageFragment) r4
            p020ai.r.b(r5)
            goto L49
        L13:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L1b:
            p020ai.r.b(r5)
            java.lang.Object r5 = r4.f40132b
            Nj.G r5 = (Nj.G) r5
            boolean r1 = r3.G1()
            if (r1 == 0) goto L53
            java.util.Objects.toString(r5)
            r3.L1()
            com.apple.android.music.commerce.WebViewModel r5 = r3.A1()
            java.lang.String r5 = r5.getBuyParams()
            if (r5 == 0) goto L4e
            Qb.a r1 = Qb.a.f15781a
            r4.f40132b = r3
            r4.f40131a = r2
            r1.getClass()
            java.lang.Object r5 = Qb.a.l(r5, r4)
            if (r5 != r0) goto L48
            return r0
        L48:
            r4 = r3
        L49:
            Qb.g r5 = (Qb.g) r5
            com.apple.android.music.commerce.fragments.StorePageFragment.l1(r4, r5)
        L4e:
            r4 = 0
            r3.showLoader(r4)
            goto L5e
        L53:
            java.lang.String r4 = "StorePageFragment"
            java.lang.String r5 = "Purchase was not in process, Nothing to do"
            int r4 = android.util.Log.w(r4, r5)
            Nj.K.c(r4)
        L5e:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
