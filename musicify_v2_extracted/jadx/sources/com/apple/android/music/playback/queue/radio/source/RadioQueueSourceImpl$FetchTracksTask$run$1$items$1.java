package com.apple.android.music.playback.queue.radio.source;

import Nj.G;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.StoreMediaItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.D;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LNj/G;", "", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "<anonymous>", "(LNj/G;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$FetchTracksTask$run$1$items$1", f = "RadioQueueSourceImpl.kt", l = {BR.likeCount}, m = "invokeSuspend")
public final class RadioQueueSourceImpl$FetchTracksTask$run$1$items$1 extends i implements p<G, Continuation<? super List<? extends StoreMediaItem>>, Object> {
    final /* synthetic */ D $numItemsFetched;
    final /* synthetic */ D $numItemsToFetch;
    int label;
    final /* synthetic */ RadioQueueSourceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadioQueueSourceImpl$FetchTracksTask$run$1$items$1(RadioQueueSourceImpl radioQueueSourceImpl, D d10, D d11, Continuation<? super RadioQueueSourceImpl$FetchTracksTask$run$1$items$1> continuation) {
        super(2, continuation);
        this.this$0 = radioQueueSourceImpl;
        this.$numItemsToFetch = d10;
        this.$numItemsFetched = d11;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RadioQueueSourceImpl$FetchTracksTask$run$1$items$1(this.this$0, this.$numItemsToFetch, this.$numItemsFetched, continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(G g10, Continuation<? super List<StoreMediaItem>> continuation) {
        return ((RadioQueueSourceImpl$FetchTracksTask$run$1$items$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Exception {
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
        RadioQueueSourceImpl radioQueueSourceImpl = this.this$0;
        int reasonType = radioQueueSourceImpl.configInformation.getReasonType();
        int i11 = this.$numItemsToFetch.f62967a - this.$numItemsFetched.f62967a;
        this.label = 1;
        Object objFetchTracks = radioQueueSourceImpl.fetchTracks(reasonType, i11, this);
        return objFetchTracks == aVar ? aVar : objFetchTracks;
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ Object invoke(G g10, Continuation<? super List<? extends StoreMediaItem>> continuation) {
        return invoke2(g10, (Continuation<? super List<StoreMediaItem>>) continuation);
    }
}
