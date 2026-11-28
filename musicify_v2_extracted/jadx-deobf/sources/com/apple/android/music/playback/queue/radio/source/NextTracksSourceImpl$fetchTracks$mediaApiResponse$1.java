package com.apple.android.music.playback.queue.radio.source;

import ai.C8541r;
import bi.C10075n;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import p087E.C0911a;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p929w9.C24445Q;
import p929w9.InterfaceC24474a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl$fetchTracks$mediaApiResponse$1", m24904f = "NextTracksSourceImpl.kt", m24905l = {78, 83}, m24906m = "invokeSuspend")
public final class NextTracksSourceImpl$fetchTracks$mediaApiResponse$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MediaApiResponse>, Object> {
    final /* synthetic */ boolean $continuePlayback;
    final /* synthetic */ C19964F<Integer> $requestCount;
    final /* synthetic */ String $requestStationId;
    final /* synthetic */ C19964F<String> $stationIdToFetch;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NextTracksSourceImpl$fetchTracks$mediaApiResponse$1(boolean z10, String str, C19964F<String> c19964f, C19964F<Integer> c19964f2, Continuation<? super NextTracksSourceImpl$fetchTracks$mediaApiResponse$1> continuation) {
        super(2, continuation);
        this.$continuePlayback = z10;
        this.$requestStationId = str;
        this.$stationIdToFetch = c19964f;
        this.$requestCount = c19964f2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NextTracksSourceImpl$fetchTracks$mediaApiResponse$1(this.$continuePlayback, this.$requestStationId, this.$stationIdToFetch, this.$requestCount, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MediaApiResponse> continuation) {
        return ((NextTracksSourceImpl$fetchTracks$mediaApiResponse$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006b A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
    
        if (r5 == r0) goto L27;
     */
    /* JADX WARN: Type inference failed for: r5v12, types: [T, java.lang.String] */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objM30645y0;
        MediaEntity[] data;
        MediaEntity mediaEntity;
        ?? id2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            if (this.$continuePlayback) {
                InterfaceC24474a interfaceC24474aM1576h = C0911a.m1576h();
                String str = this.$stationIdToFetch.f64587a;
                Integer num = this.$requestCount.f64587a;
                this.label = 2;
                objM30645y0 = ((C24445Q) interfaceC24474aM1576h).m30645y0(str, num, this);
                if (objM30645y0 != enumC18475a) {
                    return objM30645y0;
                }
            } else {
                InterfaceC24474a interfaceC24474aM1576h2 = C0911a.m1576h();
                String str2 = this.$requestStationId;
                this.label = 1;
                obj = ((C24445Q) interfaceC24474aM1576h2).m30634s0(str2, this);
            }
            return enumC18475a;
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
        if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null && (mediaEntity = (MediaEntity) C10075n.m14357Q(data)) != null && (id2 = mediaEntity.getId()) != 0) {
            this.$stationIdToFetch.f64587a = id2;
        }
        InterfaceC24474a interfaceC24474aM1576h3 = C0911a.m1576h();
        String str3 = this.$stationIdToFetch.f64587a;
        Integer num2 = this.$requestCount.f64587a;
        this.label = 2;
        objM30645y0 = ((C24445Q) interfaceC24474aM1576h3).m30645y0(str3, num2, this);
        if (objM30645y0 != enumC18475a) {
            return enumC18475a;
        }
        return objM30645y0;
    }
}
