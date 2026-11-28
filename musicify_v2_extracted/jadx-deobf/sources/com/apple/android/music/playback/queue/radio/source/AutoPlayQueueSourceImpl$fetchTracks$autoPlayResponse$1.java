package com.apple.android.music.playback.queue.radio.source;

import ai.C8541r;
import bi.C10056H;
import com.apple.android.music.mediaapi.models.AutoPlayRequestBody;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiAutoPlayResponse;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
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
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1", m24904f = "AutoPlayQueueSourceImpl.kt", m24905l = {C13449BR.footnote}, m24906m = "invokeSuspend")
public final class AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MediaApiAutoPlayResponse>, Object> {
    final /* synthetic */ C19962D $numOfItemsToFetch;
    final /* synthetic */ AutoPlayRequestBody $requestData;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1(AutoPlayRequestBody autoPlayRequestBody, C19962D c19962d, Continuation<? super AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1> continuation) {
        super(2, continuation);
        this.$requestData = autoPlayRequestBody;
        this.$numOfItemsToFetch = c19962d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1(this.$requestData, this.$numOfItemsToFetch, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MediaApiAutoPlayResponse> continuation) {
        return ((AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
        AutoPlayRequestBody autoPlayRequestBody = this.$requestData;
        Map mapM14324s = C10056H.m14324s(new Pair("with", "tracks"), new Pair("limit[results:tracks]", String.valueOf(this.$numOfItemsToFetch.f64585a)), new Pair("extend[albums]", "editorialVideo"), new Pair("include[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY));
        this.label = 1;
        Serializable serializableM30638u0 = ((C24445Q) interfaceC24474aM1576h).m30638u0(autoPlayRequestBody, mapM14324s, this);
        return serializableM30638u0 == enumC18475a ? enumC18475a : serializableM30638u0;
    }
}
