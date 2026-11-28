package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionManager$endCastSession$1", f = "MediaSessionManager.kt", l = {}, m = "invokeSuspend")
public final class C3956n0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.C3946m0 f47035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f47036b;

    public C3956n0(com.apple.android.music.player.C3946m0 r1, boolean r2, kotlin.coroutines.Continuation<? super com.apple.android.music.player.C3956n0> r3) {
            r0 = this;
            r0.f47035a = r1
            r0.f47036b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.player.n0 r2 = new com.apple.android.music.player.n0
            com.apple.android.music.player.m0 r0 = r1.f47035a
            boolean r1 = r1.f47036b
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.n0 r0 = (com.apple.android.music.player.C3956n0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r3)
            com.apple.android.music.player.m0 r3 = r2.f47035a
            ce.b r0 = r3.f46989e
            if (r0 == 0) goto L2d
            ce.j r0 = r0.c()
            if (r0 == 0) goto L2d
            ce.e r0 = r0.c()
            if (r0 == 0) goto L2d
            boolean r0 = r0.c()
            r1 = 1
            if (r0 != r1) goto L2d
            ce.b r3 = r3.f46989e
            if (r3 == 0) goto L2d
            ce.j r3 = r3.c()
            if (r3 == 0) goto L2d
            boolean r2 = r2.f47036b
            r3.b(r2)
        L2d:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
