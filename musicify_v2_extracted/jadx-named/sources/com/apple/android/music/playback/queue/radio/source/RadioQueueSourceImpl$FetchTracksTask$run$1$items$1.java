package com.apple.android.music.playback.queue.radio.source;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.StoreMediaItem;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19962D;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"LNj/G;", "", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "<anonymous>", "(LNj/G;)Ljava/util/List;"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$FetchTracksTask$run$1$items$1", m24904f = "RadioQueueSourceImpl.kt", m24905l = {C13449BR.likeCount}, m24906m = "invokeSuspend")
public final class RadioQueueSourceImpl$FetchTracksTask$run$1$items$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super List<? extends StoreMediaItem>>, Object> {
    final /* synthetic */ C19962D $numItemsFetched;
    final /* synthetic */ C19962D $numItemsToFetch;
    int label;
    final /* synthetic */ RadioQueueSourceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadioQueueSourceImpl$FetchTracksTask$run$1$items$1(RadioQueueSourceImpl radioQueueSourceImpl, C19962D c19962d, C19962D c19962d2, Continuation<? super RadioQueueSourceImpl$FetchTracksTask$run$1$items$1> continuation) {
        super(2, continuation);
        this.this$0 = radioQueueSourceImpl;
        this.$numItemsToFetch = c19962d;
        this.$numItemsFetched = c19962d2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RadioQueueSourceImpl$FetchTracksTask$run$1$items$1(this.this$0, this.$numItemsToFetch, this.$numItemsFetched, continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(InterfaceC4052G interfaceC4052G, Continuation<? super List<StoreMediaItem>> continuation) {
        return ((RadioQueueSourceImpl$FetchTracksTask$run$1$items$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Exception {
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
        RadioQueueSourceImpl radioQueueSourceImpl = this.this$0;
        int reasonType = radioQueueSourceImpl.configInformation.getReasonType();
        int i11 = this.$numItemsToFetch.f64585a - this.$numItemsFetched.f64585a;
        this.label = 1;
        Object objFetchTracks = radioQueueSourceImpl.fetchTracks(reasonType, i11, this);
        return objFetchTracks == enumC18475a ? enumC18475a : objFetchTracks;
    }

    @Override // p803oi.InterfaceC21237p
    public /* bridge */ /* synthetic */ Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super List<? extends StoreMediaItem>> continuation) {
        return invoke2(interfaceC4052G, (Continuation<? super List<StoreMediaItem>>) continuation);
    }
}
