package com.apple.android.music.mediaapi.repository;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1$storeSearchResponse$1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1$storeSearchResponse$1", m24904f = "MediaApiSearchSessionImpl.kt", m24905l = {C13449BR.footnote}, m24906m = "invokeSuspend")
public final class C13278x5225a9a0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MediaApiSearchResultsResponse>, Object> {
    final /* synthetic */ String $searchTerm;
    final /* synthetic */ Map<String, String> $storeQueryParams;
    long J$0;
    int label;
    final /* synthetic */ MediaApiSearchSessionImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13278x5225a9a0(MediaApiSearchSessionImpl mediaApiSearchSessionImpl, String str, Map<String, String> map, Continuation<? super C13278x5225a9a0> continuation) {
        super(2, continuation);
        this.this$0 = mediaApiSearchSessionImpl;
        this.$searchTerm = str;
        this.$storeQueryParams = map;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13278x5225a9a0(this.this$0, this.$searchTerm, this.$storeQueryParams, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MediaApiSearchResultsResponse> continuation) {
        return ((C13278x5225a9a0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            InterfaceC24474a interfaceC24474a = this.this$0.mediaApi;
            String str = this.$searchTerm;
            Map<String, String> map = this.$storeQueryParams;
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            obj = interfaceC24474a.mo30619k0(this, str, map);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        MediaApiSearchResultsResponse mediaApiSearchResultsResponse = (MediaApiSearchResultsResponse) obj;
        String unused = MediaApiSearchSessionImpl.TAG;
        System.currentTimeMillis();
        Thread.currentThread().getName();
        return mediaApiSearchResultsResponse;
    }
}
