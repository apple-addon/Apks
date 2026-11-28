package com.apple.android.music.playback.player.kotlinlease.lease;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$getAsset$2", f = "PlaybackLeaseSessionImpl.kt", l = {555}, m = "invokeSuspend")
public final class PlaybackLeaseSessionImpl$getAsset$2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse>, java.lang.Object> {
    final /* synthetic */ com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseMessage $message;
    int label;
    final /* synthetic */ com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl this$0;

    public PlaybackLeaseSessionImpl$getAsset$2(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r1, com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseMessage r2, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$getAsset$2> r3) {
            r0 = this;
            r0.this$0 = r1
            r0.$message = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$getAsset$2 r2 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$getAsset$2
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r0 = r1.this$0
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseMessage r1 = r1.$message
            r2.<init>(r0, r1, r3)
            return r2
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$getAsset$2 r0 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$getAsset$2) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.label
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r9)
            return r9
        Ld:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L15:
            p020ai.r.b(r9)
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r1 = r8.this$0
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseMessage r9 = r8.$message
            java.lang.Long r9 = r9.getItemId()
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction r3 = com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction.Begin
            r8.label = r2
            r4 = 0
            r6 = 4
            r7 = 0
            r5 = r8
            r2 = r9
            java.lang.Object r8 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.executeLeaseRequest$default(r1, r2, r3, r4, r5, r6, r7)
            if (r8 != r0) goto L30
            return r0
        L30:
            return r8
    }
}
