package com.apple.android.music.playback.queue.radio.parser;

import D1.v;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import Xj.b;
import Xj.c;
import com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.android.music.playback.queue.radio.parser.RadioPlaybackResponseParser$peekStream$result$1", f = "RadioPlaybackResponseParser.kt", l = {224}, m = "invokeSuspend")
public final class RadioPlaybackResponseParser$peekStream$result$1 extends i implements p<G, Continuation<? super StreamPeekResult>, Object> {
    final /* synthetic */ int $peekLength;
    final /* synthetic */ String $streamUrl;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadioPlaybackResponseParser$peekStream$result$1(String str, int i10, Continuation<? super RadioPlaybackResponseParser$peekStream$result$1> continuation) {
        super(2, continuation);
        this.$streamUrl = str;
        this.$peekLength = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RadioPlaybackResponseParser$peekStream$result$1(this.$streamUrl, this.$peekLength, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super StreamPeekResult> continuation) {
        return ((RadioPlaybackResponseParser$peekStream$result$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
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
        v.e();
        String str = this.$streamUrl;
        int i11 = this.$peekLength;
        this.label = 1;
        c cVar = Y.f13596a;
        Object objF = C1699g.f(b.f26480b, new Ib.e(str, i11, null), this);
        return objF == aVar ? aVar : objF;
    }
}
