package com.apple.android.music.playback.player.kotlinlease.lease;

import Nj.G;
import com.apple.android.music.playback.BR;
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
@e(c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$handleRequestLease$response$1", f = "PlaybackLeaseSessionImpl.kt", l = {BR.isSeeAllVisible}, m = "invokeSuspend")
public final class PlaybackLeaseSessionImpl$handleRequestLease$response$1 extends i implements p<G, Continuation<? super LeasePlaybackResponse>, Object> {
    final /* synthetic */ LeaseAction $action;
    int label;
    final /* synthetic */ PlaybackLeaseSessionImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackLeaseSessionImpl$handleRequestLease$response$1(PlaybackLeaseSessionImpl playbackLeaseSessionImpl, LeaseAction leaseAction, Continuation<? super PlaybackLeaseSessionImpl$handleRequestLease$response$1> continuation) {
        super(2, continuation);
        this.this$0 = playbackLeaseSessionImpl;
        this.$action = leaseAction;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlaybackLeaseSessionImpl$handleRequestLease$response$1(this.this$0, this.$action, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super LeasePlaybackResponse> continuation) {
        return ((PlaybackLeaseSessionImpl$handleRequestLease$response$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
        LeaseAction leaseAction = this.$action;
        this.label = 1;
        Object objExecuteLeaseRequest$default = PlaybackLeaseSessionImpl.executeLeaseRequest$default(playbackLeaseSessionImpl, null, leaseAction, null, this, 4, null);
        return objExecuteLeaseRequest$default == aVar ? aVar : objExecuteLeaseRequest$default;
    }
}
