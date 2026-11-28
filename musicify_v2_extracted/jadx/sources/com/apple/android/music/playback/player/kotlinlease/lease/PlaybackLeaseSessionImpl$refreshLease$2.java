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
@e(c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$refreshLease$2", f = "PlaybackLeaseSessionImpl.kt", l = {573}, m = "invokeSuspend")
public final class PlaybackLeaseSessionImpl$refreshLease$2 extends i implements p<G, Continuation<? super LeasePlaybackResponse>, Object> {
    int label;
    final /* synthetic */ PlaybackLeaseSessionImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackLeaseSessionImpl$refreshLease$2(PlaybackLeaseSessionImpl playbackLeaseSessionImpl, Continuation<? super PlaybackLeaseSessionImpl$refreshLease$2> continuation) {
        super(2, continuation);
        this.this$0 = playbackLeaseSessionImpl;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlaybackLeaseSessionImpl$refreshLease$2(this.this$0, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super LeasePlaybackResponse> continuation) {
        return ((PlaybackLeaseSessionImpl$refreshLease$2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
        LeaseAction leaseAction = LeaseAction.Renew;
        this.label = 1;
        Object objExecuteLeaseRequest$default = PlaybackLeaseSessionImpl.executeLeaseRequest$default(playbackLeaseSessionImpl, null, leaseAction, null, this, 4, null);
        return objExecuteLeaseRequest$default == aVar ? aVar : objExecuteLeaseRequest$default;
    }
}
