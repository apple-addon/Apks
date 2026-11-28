package com.apple.android.music.playback.player.kotlinlease.lease;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$refreshLease$2", m24904f = "PlaybackLeaseSessionImpl.kt", m24905l = {573}, m24906m = "invokeSuspend")
public final class PlaybackLeaseSessionImpl$refreshLease$2 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super LeasePlaybackResponse>, Object> {
    int label;
    final /* synthetic */ PlaybackLeaseSessionImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackLeaseSessionImpl$refreshLease$2(PlaybackLeaseSessionImpl playbackLeaseSessionImpl, Continuation<? super PlaybackLeaseSessionImpl$refreshLease$2> continuation) {
        super(2, continuation);
        this.this$0 = playbackLeaseSessionImpl;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlaybackLeaseSessionImpl$refreshLease$2(this.this$0, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super LeasePlaybackResponse> continuation) {
        return ((PlaybackLeaseSessionImpl$refreshLease$2) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        PlaybackLeaseSessionImpl playbackLeaseSessionImpl = this.this$0;
        LeaseAction leaseAction = LeaseAction.Renew;
        this.label = 1;
        Object objExecuteLeaseRequest$default = PlaybackLeaseSessionImpl.executeLeaseRequest$default(playbackLeaseSessionImpl, null, leaseAction, null, this, 4, null);
        return objExecuteLeaseRequest$default == enumC18475a ? enumC18475a : objExecuteLeaseRequest$default;
    }
}
