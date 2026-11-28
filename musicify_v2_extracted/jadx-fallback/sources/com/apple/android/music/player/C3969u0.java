package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionManager$switchToWranglerPlayerController$1", f = "MediaSessionManager.kt", l = {511}, m = "invokeSuspend")
public final class C3969u0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.C3946m0 f47094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y9.f f47095c;

    public C3969u0(com.apple.android.music.player.C3946m0 r1, Y9.f r2, kotlin.coroutines.Continuation<? super com.apple.android.music.player.C3969u0> r3) {
            r0 = this;
            r0.f47094b = r1
            r0.f47095c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.player.u0 r2 = new com.apple.android.music.player.u0
            com.apple.android.music.player.m0 r0 = r1.f47094b
            Y9.f r1 = r1.f47095c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.u0 r0 = (com.apple.android.music.player.C3969u0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f47093a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L2d
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            com.apple.android.music.player.m0 r5 = r4.f47094b
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r5.f46992h
            com.apple.android.music.playback.RecentlyPlayedMediaProvider r3 = r5.f46995k
            r1.removeListener(r3)
            r4.f47093a = r2
            Y9.f r1 = r4.f47095c
            r2 = 0
            java.lang.Object r4 = r5.h(r1, r2, r4)
            if (r4 != r0) goto L2d
            return r0
        L2d:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
