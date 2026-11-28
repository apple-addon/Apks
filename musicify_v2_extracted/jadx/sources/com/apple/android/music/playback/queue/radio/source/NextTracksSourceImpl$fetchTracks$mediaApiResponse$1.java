package com.apple.android.music.playback.queue.radio.source;

import Nj.G;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.F;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl$fetchTracks$mediaApiResponse$1", f = "NextTracksSourceImpl.kt", l = {78, 83}, m = "invokeSuspend")
public final class NextTracksSourceImpl$fetchTracks$mediaApiResponse$1 extends i implements p<G, Continuation<? super MediaApiResponse>, Object> {
    final /* synthetic */ boolean $continuePlayback;
    final /* synthetic */ F<Integer> $requestCount;
    final /* synthetic */ String $requestStationId;
    final /* synthetic */ F<String> $stationIdToFetch;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NextTracksSourceImpl$fetchTracks$mediaApiResponse$1(boolean z10, String str, F<String> f10, F<Integer> f11, Continuation<? super NextTracksSourceImpl$fetchTracks$mediaApiResponse$1> continuation) {
        super(2, continuation);
        this.$continuePlayback = z10;
        this.$requestStationId = str;
        this.$stationIdToFetch = f10;
        this.$requestCount = f11;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NextTracksSourceImpl$fetchTracks$mediaApiResponse$1(this.$continuePlayback, this.$requestStationId, this.$stationIdToFetch, this.$requestCount, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super MediaApiResponse> continuation) {
        return ((NextTracksSourceImpl$fetchTracks$mediaApiResponse$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006b A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
    
        if (r5 == r0) goto L27;
     */
    /* JADX WARN: Type inference failed for: r5v12, types: [T, java.lang.String] */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r5)
            return r5
        L10:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L18:
            p020ai.r.b(r5)
            goto L34
        L1c:
            p020ai.r.b(r5)
            boolean r5 = r4.$continuePlayback
            if (r5 != 0) goto L50
            w9.a r5 = E.a.h()
            java.lang.String r1 = r4.$requestStationId
            r4.label = r3
            w9.Q r5 = (p455w9.Q) r5
            java.lang.Object r5 = r5.s0(r1, r4)
            if (r5 != r0) goto L34
            goto L6a
        L34:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
            if (r5 == 0) goto L50
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getData()
            if (r5 == 0) goto L50
            java.lang.Object r5 = p042bi.n.Q(r5)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            if (r5 == 0) goto L50
            java.lang.String r5 = r5.getId()
            if (r5 == 0) goto L50
            kotlin.jvm.internal.F<java.lang.String> r1 = r4.$stationIdToFetch
            r1.f62969a = r5
        L50:
            w9.a r5 = E.a.h()
            kotlin.jvm.internal.F<java.lang.String> r1 = r4.$stationIdToFetch
            T r1 = r1.f62969a
            java.lang.String r1 = (java.lang.String) r1
            kotlin.jvm.internal.F<java.lang.Integer> r3 = r4.$requestCount
            T r3 = r3.f62969a
            java.lang.Integer r3 = (java.lang.Integer) r3
            r4.label = r2
            w9.Q r5 = (p455w9.Q) r5
            java.lang.Object r4 = r5.y0(r1, r3, r4)
            if (r4 != r0) goto L6b
        L6a:
            return r0
        L6b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl$fetchTracks$mediaApiResponse$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
