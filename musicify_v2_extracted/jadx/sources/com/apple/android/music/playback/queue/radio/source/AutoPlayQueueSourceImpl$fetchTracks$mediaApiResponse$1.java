package com.apple.android.music.playback.queue.radio.source;

import Nj.G;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.D;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p455w9.InterfaceC6589a;
import p455w9.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1", f = "AutoPlayQueueSourceImpl.kt", l = {124}, m = "invokeSuspend")
public final class AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1 extends i implements p<G, Continuation<? super MediaApiResponse>, Object> {
    final /* synthetic */ D $numOfItemsToFetch;
    final /* synthetic */ String $stationId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1(String str, D d10, Continuation<? super AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1> continuation) {
        super(2, continuation);
        this.$stationId = str;
        this.$numOfItemsToFetch = d10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1(this.$stationId, this.$numOfItemsToFetch, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super MediaApiResponse> continuation) {
        return ((AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        InterfaceC6589a interfaceC6589aH = E.a.h();
        String str = this.$stationId;
        Integer num = new Integer(this.$numOfItemsToFetch.f62967a);
        this.label = 1;
        Object objY0 = ((Q) interfaceC6589aH).y0(str, num, this);
        return objY0 == aVar ? aVar : objY0;
    }
}
