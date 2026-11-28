package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.LyricsCoroutinesKt$awaitPlaybackAndSeekTo$job$1", f = "LyricsCoroutines.kt", l = {243, 250}, m = "invokeSuspend")
public final class C4162m0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J4.C1483x f51334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f51335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f51336d;

    public C4162m0(J4.C1483x r1, java.lang.String r2, int r3, kotlin.coroutines.Continuation<? super com.apple.android.music.utils.C4162m0> r4) {
            r0 = this;
            r0.f51334b = r1
            r0.f51335c = r2
            r0.f51336d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.utils.m0 r3 = new com.apple.android.music.utils.m0
            java.lang.String r0 = r2.f51335c
            int r1 = r2.f51336d
            J4.x r2 = r2.f51334b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.utils.m0 r0 = (com.apple.android.music.utils.C4162m0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f51333a
            java.lang.String r2 = r6.f51335c
            J4.x r3 = r6.f51334b
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L20
            if (r1 == r5) goto L1c
            if (r1 != r4) goto L14
            p020ai.r.b(r7)
            goto L4e
        L14:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1c:
            p020ai.r.b(r7)
            goto L34
        L20:
            p020ai.r.b(r7)
            r6.f51333a = r5
            Rb.k r7 = new Rb.k
            r1 = 4
            r7.<init>(r1)
            java.lang.String r1 = "com.apple.android.music.playback.event.QUEUE_ITEMS_ADDED"
            java.lang.Object r7 = com.apple.android.music.common.views.G.f(r1, r7, r6)
            if (r7 != r0) goto L34
            goto L4d
        L34:
            z3.w r7 = r3.c()
            if (r7 == 0) goto L3d
            java.lang.String r7 = r7.f86989a
            goto L3e
        L3d:
            r7 = 0
        L3e:
            boolean r1 = r2.equals(r7)
            if (r1 == 0) goto L45
            goto L50
        L45:
            r6.f51333a = r4
            java.lang.Object r7 = com.apple.android.music.common.views.G.a(r3, r6)
            if (r7 != r0) goto L4e
        L4d:
            return r0
        L4e:
            java.lang.String r7 = (java.lang.String) r7
        L50:
            boolean r7 = r2.equals(r7)
            if (r7 == 0) goto L5d
            int r6 = r6.f51336d
            long r6 = (long) r6
            r3.seekTo(r6)
            goto L68
        L5d:
            java.lang.String r6 = "LyricsCoroutines"
            java.lang.String r7 = "awaitPlaybackAndSeekTo(): received playbackId DOESN'T match shared lyrics song adamId. Unable to skip ahead to lyric snippet start point!"
            int r6 = android.util.Log.w(r6, r7)
            Nj.K.c(r6)
        L68:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
