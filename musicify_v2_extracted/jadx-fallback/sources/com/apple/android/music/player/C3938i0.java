package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionManager$CastSessionManagerListener$onSessionEnded$1", f = "MediaSessionManager.kt", l = {}, m = "invokeSuspend")
public final class C3938i0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.C3946m0 f46954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.C3946m0.a f46955b;

    public C3938i0(com.apple.android.music.player.C3946m0.a r1, com.apple.android.music.player.C3946m0 r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f46954a = r2
            r0.f46955b = r1
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.player.i0 r2 = new com.apple.android.music.player.i0
            com.apple.android.music.player.m0 r0 = r1.f46954a
            com.apple.android.music.player.m0$a r1 = r1.f46955b
            r2.<init>(r1, r0, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.i0 r0 = (com.apple.android.music.player.C3938i0) r0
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
            com.apple.android.music.player.m0 r0 = r2.f46954a
            J4.A1$b r1 = r0.f46986b
            if (r1 == 0) goto L19
            J4.G2 r1 = r1.f8937a
            android.os.Bundle r1 = r1.f8076D
            if (r1 == 0) goto L19
            r3.putAll(r1)
        L19:
            java.lang.String r1 = "com.apple.android.music.CAST_CONNECTION"
            r3.remove(r1)
            J4.A1$b r1 = r0.f46986b
            if (r1 == 0) goto L25
            r1.e(r3)
        L25:
            com.apple.android.music.player.m0$a r2 = r2.f46955b
            boolean r2 = r2.f47010b
            r2 = r2 ^ 1
            com.apple.android.music.player.C3946m0.i(r0, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
