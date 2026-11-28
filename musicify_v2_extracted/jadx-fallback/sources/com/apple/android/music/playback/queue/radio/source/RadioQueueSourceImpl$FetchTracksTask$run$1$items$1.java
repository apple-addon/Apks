package com.apple.android.music.playback.queue.radio.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LNj/G;", "", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "<anonymous>", "(LNj/G;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$FetchTracksTask$run$1$items$1", f = "RadioQueueSourceImpl.kt", l = {269}, m = "invokeSuspend")
public final class RadioQueueSourceImpl$FetchTracksTask$run$1$items$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.util.List<? extends com.apple.android.music.playback.model.StoreMediaItem>>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.internal.D $numItemsFetched;
    final /* synthetic */ kotlin.jvm.internal.D $numItemsToFetch;
    int label;
    final /* synthetic */ com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl this$0;

    public RadioQueueSourceImpl$FetchTracksTask$run$1$items$1(com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl r1, kotlin.jvm.internal.D r2, kotlin.jvm.internal.D r3, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$FetchTracksTask$run$1$items$1> r4) {
            r0 = this;
            r0.this$0 = r1
            r0.$numItemsToFetch = r2
            r0.$numItemsFetched = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$FetchTracksTask$run$1$items$1 r3 = new com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$FetchTracksTask$run$1$items$1
            com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl r0 = r2.this$0
            kotlin.jvm.internal.D r1 = r2.$numItemsToFetch
            kotlin.jvm.internal.D r2 = r2.$numItemsFetched
            r3.<init>(r0, r1, r2, r4)
            return r3
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.playback.model.StoreMediaItem>> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$FetchTracksTask$run$1$items$1 r0 = (com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$FetchTracksTask$run$1$items$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.util.List<? extends com.apple.android.music.playback.model.StoreMediaItem>> r2) {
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
            com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl r6 = r5.this$0
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r1 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$getConfigInformation$p(r6)
            int r1 = r1.getReasonType()
            kotlin.jvm.internal.D r3 = r5.$numItemsToFetch
            int r3 = r3.f62967a
            kotlin.jvm.internal.D r4 = r5.$numItemsFetched
            int r4 = r4.f62967a
            int r3 = r3 - r4
            r5.label = r2
            java.lang.Object r5 = r6.fetchTracks(r1, r3, r5)
            if (r5 != r0) goto L34
            return r0
        L34:
            return r5
    }
}
