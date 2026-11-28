package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$fetchBagParameters$1", f = "MediaPlaybackManager.kt", l = {1376}, m = "invokeSuspend")
public final class S extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f46210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f46211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f46212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f46213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f46214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.U f46215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext f46216g;

    public S(com.apple.android.music.player.U r1, com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f46215f = r1
            r0.f46216g = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.player.S r2 = new com.apple.android.music.player.S
            com.apple.android.music.player.U r0 = r1.f46215f
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$CancellationContext r1 = r1.f46216g
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.S r0 = (com.apple.android.music.player.S) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f46214e
            r2 = 1
            if (r1 == 0) goto L1d
            if (r1 != r2) goto L15
            java.lang.String r0 = r7.f46213d
            java.lang.String r1 = r7.f46212c
            java.lang.String r2 = r7.f46211b
            java.lang.String r3 = r7.f46210a
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L66 java.util.concurrent.CancellationException -> L70
            goto L43
        L15:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1d:
            p020ai.r.b(r8)
            java.lang.String r3 = "radio"
            java.lang.String r8 = "continue-listening"
            java.lang.String r1 = "max-queue-size-in-request"
            java.lang.String r4 = "max-upcoming-tracks-to-maintain"
            lb.b r5 = D1.v.e()     // Catch: java.lang.Exception -> L66 java.util.concurrent.CancellationException -> L70
            r7.f46210a = r3     // Catch: java.lang.Exception -> L66 java.util.concurrent.CancellationException -> L70
            r7.f46211b = r8     // Catch: java.lang.Exception -> L66 java.util.concurrent.CancellationException -> L70
            r7.f46212c = r1     // Catch: java.lang.Exception -> L66 java.util.concurrent.CancellationException -> L70
            r7.f46213d = r4     // Catch: java.lang.Exception -> L66 java.util.concurrent.CancellationException -> L70
            r7.f46214e = r2     // Catch: java.lang.Exception -> L66 java.util.concurrent.CancellationException -> L70
            r2 = 0
            r6 = 3
            java.lang.Object r2 = p243lb.b.b(r5, r2, r7, r6)     // Catch: java.lang.Exception -> L66 java.util.concurrent.CancellationException -> L70
            if (r2 != r0) goto L3f
            return r0
        L3f:
            r0 = r2
            r2 = r8
            r8 = r0
            r0 = r4
        L43:
            com.apple.android.music.storeapi.model.Bag r8 = (com.apple.android.music.storeapi.model.Bag) r8     // Catch: java.lang.Exception -> L66 java.util.concurrent.CancellationException -> L70
            java.lang.String[] r1 = new java.lang.String[]{r3, r2, r1}     // Catch: java.lang.Exception -> L66 java.util.concurrent.CancellationException -> L70
            r4 = 5
            int r1 = r8.intFromPath(r4, r1)     // Catch: java.lang.Exception -> L66 java.util.concurrent.CancellationException -> L70
            java.lang.String[] r0 = new java.lang.String[]{r3, r2, r0}     // Catch: java.lang.Exception -> L66 java.util.concurrent.CancellationException -> L70
            int r8 = r8.intFromPath(r4, r0)     // Catch: java.lang.Exception -> L66 java.util.concurrent.CancellationException -> L70
            com.apple.android.music.player.U r0 = r7.f46215f     // Catch: java.lang.Exception -> L66 java.util.concurrent.CancellationException -> L70
            java.lang.Integer r2 = new java.lang.Integer     // Catch: java.lang.Exception -> L66 java.util.concurrent.CancellationException -> L70
            r2.<init>(r1)     // Catch: java.lang.Exception -> L66 java.util.concurrent.CancellationException -> L70
            java.lang.Integer r1 = new java.lang.Integer     // Catch: java.lang.Exception -> L66 java.util.concurrent.CancellationException -> L70
            r1.<init>(r8)     // Catch: java.lang.Exception -> L66 java.util.concurrent.CancellationException -> L70
            r0.invoke(r2, r1)     // Catch: java.lang.Exception -> L66 java.util.concurrent.CancellationException -> L70
            goto L6d
        L66:
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$CancellationContext r7 = r7.f46216g
            if (r7 == 0) goto L6d
            r7.cancel()
        L6d:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L70:
            r7 = move-exception
            throw r7
    }
}
