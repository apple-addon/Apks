package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionCallbacks$onCustomCommand$2", f = "MediaSessionCallbacks.kt", l = {}, m = "invokeSuspend")
public final class C3889d0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.C3891e0 f46356b;

    public C3889d0(int r1, com.apple.android.music.player.C3891e0 r2, kotlin.coroutines.Continuation<? super com.apple.android.music.player.C3889d0> r3) {
            r0 = this;
            r0.f46355a = r1
            r0.f46356b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.player.d0 r2 = new com.apple.android.music.player.d0
            int r0 = r1.f46355a
            com.apple.android.music.player.e0 r1 = r1.f46356b
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.d0 r0 = (com.apple.android.music.player.C3889d0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r3)
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.String r0 = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_IS_CONTINUOUS_PLAYBACK_ON"
            int r1 = r2.f46355a
            r3.putInt(r0, r1)
            com.apple.android.music.player.e0 r2 = r2.f46356b
            com.apple.android.music.player.m0 r2 = r2.f46374a
            r2.j(r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
