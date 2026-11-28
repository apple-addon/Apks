package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$CoverArtItem$2$imageModifier$2$1$1", f = "PlaylistEditCoverFragment.kt", l = {568}, m = "invokeSuspend")
public final class C3304n0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X.C2677d f39225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f39226c;

    public C3304n0(X.C2677d r1, int r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f39225b = r1
            r0.f39226c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.collection.mediaapi.fragment.n0 r2 = new com.apple.android.music.collection.mediaapi.fragment.n0
            X.d r0 = r1.f39225b
            int r1 = r1.f39226c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.collection.mediaapi.fragment.n0 r0 = (com.apple.android.music.collection.mediaapi.fragment.C3304n0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f39224a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L25
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            r3.f39224a = r2
            X.d r4 = r3.f39225b
            int r1 = r3.f39226c
            java.lang.Object r3 = X.U.g(r4, r1, r3)
            if (r3 != r0) goto L25
            return r0
        L25:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
