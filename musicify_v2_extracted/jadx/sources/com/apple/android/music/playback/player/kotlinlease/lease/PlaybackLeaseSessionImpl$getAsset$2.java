package com.apple.android.music.playback.player.kotlinlease.lease;

import Nj.G;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$getAsset$2", f = "PlaybackLeaseSessionImpl.kt", l = {555}, m = "invokeSuspend")
public final class PlaybackLeaseSessionImpl$getAsset$2 extends i implements p<G, Continuation<? super LeasePlaybackResponse>, Object> {
    final /* synthetic */ PlaybackLeaseMessage $message;
    int label;
    final /* synthetic */ PlaybackLeaseSessionImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackLeaseSessionImpl$getAsset$2(PlaybackLeaseSessionImpl playbackLeaseSessionImpl, PlaybackLeaseMessage playbackLeaseMessage, Continuation<? super PlaybackLeaseSessionImpl$getAsset$2> continuation) {
        super(2, continuation);
        this.this$0 = playbackLeaseSessionImpl;
        this.$message = playbackLeaseMessage;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlaybackLeaseSessionImpl$getAsset$2(this.this$0, this.$message, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super LeasePlaybackResponse> continuation) {
        return ((PlaybackLeaseSessionImpl$getAsset$2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        PlaybackLeaseSessionImpl playbackLeaseSessionImpl = this.this$0;
        Long itemId = this.$message.getItemId();
        LeaseAction leaseAction = LeaseAction.Begin;
        this.label = 1;
        Object objExecuteLeaseRequest$default = PlaybackLeaseSessionImpl.executeLeaseRequest$default(playbackLeaseSessionImpl, itemId, leaseAction, null, this, 4, null);
        return objExecuteLeaseRequest$default == aVar ? aVar : objExecuteLeaseRequest$default;
    }
}
