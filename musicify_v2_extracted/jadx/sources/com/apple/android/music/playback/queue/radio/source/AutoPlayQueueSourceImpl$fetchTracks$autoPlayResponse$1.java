package com.apple.android.music.playback.queue.radio.source;

import Nj.G;
import com.apple.android.music.mediaapi.models.AutoPlayRequestBody;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiAutoPlayResponse;
import com.apple.android.music.playback.BR;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.D;
import p020ai.r;
import p042bi.H;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p455w9.InterfaceC6589a;
import p455w9.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1", f = "AutoPlayQueueSourceImpl.kt", l = {BR.footnote}, m = "invokeSuspend")
public final class AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1 extends i implements p<G, Continuation<? super MediaApiAutoPlayResponse>, Object> {
    final /* synthetic */ D $numOfItemsToFetch;
    final /* synthetic */ AutoPlayRequestBody $requestData;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1(AutoPlayRequestBody autoPlayRequestBody, D d10, Continuation<? super AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1> continuation) {
        super(2, continuation);
        this.$requestData = autoPlayRequestBody;
        this.$numOfItemsToFetch = d10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1(this.$requestData, this.$numOfItemsToFetch, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super MediaApiAutoPlayResponse> continuation) {
        return ((AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
        AutoPlayRequestBody autoPlayRequestBody = this.$requestData;
        Map mapS = H.s(new Pair("with", "tracks"), new Pair("limit[results:tracks]", String.valueOf(this.$numOfItemsToFetch.f62967a)), new Pair("extend[albums]", "editorialVideo"), new Pair("include[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY));
        this.label = 1;
        Serializable serializableU0 = ((Q) interfaceC6589aH).u0(autoPlayRequestBody, mapS, this);
        return serializableU0 == aVar ? aVar : serializableU0;
    }
}
