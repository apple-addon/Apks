package com.apple.android.music.playback.queue.radio.source;

import Nj.G;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.StoreMediaItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p080dc.f;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$fetchTracks$2$1", f = "RadioQueueSourceImpl.kt", l = {BR.height}, m = "invokeSuspend")
public final class RadioQueueSourceImpl$fetchTracks$2$1 extends i implements p<G, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<StoreMediaItem> $items;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadioQueueSourceImpl$fetchTracks$2$1(List<StoreMediaItem> list, Continuation<? super RadioQueueSourceImpl$fetchTracks$2$1> continuation) {
        super(2, continuation);
        this.$items = list;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RadioQueueSourceImpl$fetchTracks$2$1(this.$items, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((RadioQueueSourceImpl$fetchTracks$2$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            r.b(obj);
            f fVar = f.f56736a;
            List<StoreMediaItem> list = this.$items;
            this.label = 1;
            if (fVar.a(this, "songs", list) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
