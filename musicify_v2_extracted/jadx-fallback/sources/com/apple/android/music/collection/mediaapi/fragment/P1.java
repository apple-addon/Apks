package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$initSearchAppBar$2", f = "PlaylistFragment.kt", l = {409}, m = "invokeSuspend")
public final class P1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f38839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment f38840c;

    public P1(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.fragment.P1> r2) {
            r0 = this;
            r0.f38840c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.collection.mediaapi.fragment.P1 r0 = new com.apple.android.music.collection.mediaapi.fragment.P1
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1 = r1.f38840c
            r0.<init>(r1, r3)
            r0.f38839b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.collection.mediaapi.fragment.P1 r0 = (com.apple.android.music.collection.mediaapi.fragment.P1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f38838a
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r2 = r8.f38840c
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L1c
            if (r1 != r4) goto L14
            java.lang.Object r8 = r8.f38839b
            Nj.G r8 = (Nj.G) r8
            p020ai.r.b(r9)
            goto L49
        L14:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1c:
            p020ai.r.b(r9)
            java.lang.Object r9 = r8.f38839b
            Nj.G r9 = (Nj.G) r9
            com.apple.android.music.K r1 = new com.apple.android.music.K
            r1.<init>()
            java.lang.String r5 = "Header"
            r1.p(r5)
            long r5 = r1.f37592a
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r1 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r1 = r2.f38936e
            if (r1 == 0) goto L72
            androidx.recyclerview.widget.RecyclerView$f r1 = r1.getAdapter()
            if (r1 == 0) goto L4c
            r8.f38839b = r9
            r8.f38838a = r4
            java.lang.Object r8 = com.apple.android.music.common.views.G.c(r1, r5, r8)
            if (r8 != r0) goto L46
            return r0
        L46:
            r7 = r9
            r9 = r8
            r8 = r7
        L49:
            java.lang.Integer r9 = (java.lang.Integer) r9
            goto L4e
        L4c:
            r8 = r9
            r9 = r3
        L4e:
            if (r9 == 0) goto L65
            q8.tb r8 = r2.f38934d
            if (r8 == 0) goto L5f
            com.google.android.material.appbar.AppBarLayout r8 = r8.f73566b0
            java.lang.String r9 = "collapsingSearchAppBar"
            kotlin.jvm.internal.l.f(r8, r9)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.N1(r8, r4)
            goto L6f
        L5f:
            java.lang.String r8 = "mBinding"
            kotlin.jvm.internal.l.m(r8)
            throw r3
        L65:
            java.util.concurrent.CancellationException r9 = new java.util.concurrent.CancellationException
            java.lang.String r0 = "recyclerView adapter is null. This should never happen!"
            r9.<init>(r0)
            Nj.H.d(r8, r9)
        L6f:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L72:
            java.lang.String r8 = "recyclerView"
            kotlin.jvm.internal.l.m(r8)
            throw r3
    }
}
