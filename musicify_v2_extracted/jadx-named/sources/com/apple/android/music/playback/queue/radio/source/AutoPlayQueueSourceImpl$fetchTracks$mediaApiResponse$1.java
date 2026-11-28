package com.apple.android.music.playback.queue.radio.source;

import ai.C8541r;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19962D;
import p087E.C0911a;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p929w9.C24445Q;
import p929w9.InterfaceC24474a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1", m24904f = "AutoPlayQueueSourceImpl.kt", m24905l = {124}, m24906m = "invokeSuspend")
public final class AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MediaApiResponse>, Object> {
    final /* synthetic */ C19962D $numOfItemsToFetch;
    final /* synthetic */ String $stationId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1(String str, C19962D c19962d, Continuation<? super AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1> continuation) {
        super(2, continuation);
        this.$stationId = str;
        this.$numOfItemsToFetch = c19962d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1(this.$stationId, this.$numOfItemsToFetch, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MediaApiResponse> continuation) {
        return ((AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        InterfaceC24474a interfaceC24474aM1576h = C0911a.m1576h();
        String str = this.$stationId;
        Integer num = new Integer(this.$numOfItemsToFetch.f64585a);
        this.label = 1;
        Object objM30645y0 = ((C24445Q) interfaceC24474aM1576h).m30645y0(str, num, this);
        return objM30645y0 == enumC18475a ? enumC18475a : objM30645y0;
    }
}
