package com.apple.android.music.playback.queue.radio.parser;

import ai.C8541r;
import com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p067D1.C0767v;
import p182Ib.C2355e;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.android.music.playback.queue.radio.parser.RadioPlaybackResponseParser$peekStream$result$1", m24904f = "RadioPlaybackResponseParser.kt", m24905l = {224}, m24906m = "invokeSuspend")
public final class RadioPlaybackResponseParser$peekStream$result$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super StreamPeekResult>, Object> {
    final /* synthetic */ int $peekLength;
    final /* synthetic */ String $streamUrl;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadioPlaybackResponseParser$peekStream$result$1(String str, int i10, Continuation<? super RadioPlaybackResponseParser$peekStream$result$1> continuation) {
        super(2, continuation);
        this.$streamUrl = str;
        this.$peekLength = i10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RadioPlaybackResponseParser$peekStream$result$1(this.$streamUrl, this.$peekLength, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super StreamPeekResult> continuation) {
        return ((RadioPlaybackResponseParser$peekStream$result$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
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
        C0767v.m1394e();
        String str = this.$streamUrl;
        int i11 = this.$peekLength;
        this.label = 1;
        C7858c c7858c = C4087Y.f13770a;
        Object objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C2355e(str, i11, null), this);
        return objM6224f == enumC18475a ? enumC18475a : objM6224f;
    }
}
