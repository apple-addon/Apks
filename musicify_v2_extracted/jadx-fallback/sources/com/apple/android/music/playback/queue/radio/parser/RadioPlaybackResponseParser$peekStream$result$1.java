package com.apple.android.music.playback.queue.radio.parser;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.android.music.playback.queue.radio.parser.RadioPlaybackResponseParser$peekStream$result$1", f = "RadioPlaybackResponseParser.kt", l = {224}, m = "invokeSuspend")
public final class RadioPlaybackResponseParser$peekStream$result$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult>, java.lang.Object> {
    final /* synthetic */ int $peekLength;
    final /* synthetic */ java.lang.String $streamUrl;
    int label;

    public RadioPlaybackResponseParser$peekStream$result$1(java.lang.String r1, int r2, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.queue.radio.parser.RadioPlaybackResponseParser$peekStream$result$1> r3) {
            r0 = this;
            r0.$streamUrl = r1
            r0.$peekLength = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.playback.queue.radio.parser.RadioPlaybackResponseParser$peekStream$result$1 r2 = new com.apple.android.music.playback.queue.radio.parser.RadioPlaybackResponseParser$peekStream$result$1
            java.lang.String r0 = r1.$streamUrl
            int r1 = r1.$peekLength
            r2.<init>(r0, r1, r3)
            return r2
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.playback.queue.radio.parser.RadioPlaybackResponseParser$peekStream$result$1 r0 = (com.apple.android.music.playback.queue.radio.parser.RadioPlaybackResponseParser$peekStream$result$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            return r6
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            D1.v.e()
            java.lang.String r6 = r5.$streamUrl
            int r1 = r5.$peekLength
            r5.label = r2
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            Ib.e r3 = new Ib.e
            r4 = 0
            r3.<init>(r6, r1, r4)
            java.lang.Object r5 = Nj.C1699g.f(r2, r3, r5)
            if (r5 != r0) goto L32
            return r0
        L32:
            return r5
    }
}
