package com.apple.android.music.mediaapi.repository;

import Nj.G;
import com.apple.android.music.playback.BR;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1$socialSearchResponse$1", f = "MediaApiSearchSessionImpl.kt", l = {BR.hasNext}, m = "invokeSuspend")
public final class MediaApiSearchSessionImpl$searchStoreWithSocial$1$socialSearchResponse$1 extends i implements p<G, Continuation<? super MediaApiSearchResultsResponse>, Object> {
    final /* synthetic */ String $searchTerm;
    final /* synthetic */ Map<String, String> $socialQueryParams;
    long J$0;
    int label;
    final /* synthetic */ MediaApiSearchSessionImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaApiSearchSessionImpl$searchStoreWithSocial$1$socialSearchResponse$1(MediaApiSearchSessionImpl mediaApiSearchSessionImpl, String str, Map<String, String> map, Continuation<? super MediaApiSearchSessionImpl$searchStoreWithSocial$1$socialSearchResponse$1> continuation) {
        super(2, continuation);
        this.this$0 = mediaApiSearchSessionImpl;
        this.$searchTerm = str;
        this.$socialQueryParams = map;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaApiSearchSessionImpl$searchStoreWithSocial$1$socialSearchResponse$1(this.this$0, this.$searchTerm, this.$socialQueryParams, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super MediaApiSearchResultsResponse> continuation) {
        return ((MediaApiSearchSessionImpl$searchStoreWithSocial$1$socialSearchResponse$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        MediaApiSearchResultsResponse mediaApiSearchResultsResponse;
        p380s9.c cVar;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            r.b(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (A.b.g() && (cVar = this.this$0.mediaApiSharedPreferences) != null && cVar.d()) {
                InterfaceC6589a interfaceC6589a = this.this$0.mediaApi;
                String str = this.$searchTerm;
                Map<String, String> map = this.$socialQueryParams;
                this.J$0 = jCurrentTimeMillis;
                this.label = 1;
                obj = interfaceC6589a.e0(this, str, map);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                mediaApiSearchResultsResponse = null;
            }
            String unused = MediaApiSearchSessionImpl.TAG;
            System.currentTimeMillis();
            Thread.currentThread().getName();
            return mediaApiSearchResultsResponse;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r.b(obj);
        mediaApiSearchResultsResponse = (MediaApiSearchResultsResponse) obj;
        String unused2 = MediaApiSearchSessionImpl.TAG;
        System.currentTimeMillis();
        Thread.currentThread().getName();
        return mediaApiSearchResultsResponse;
    }
}
