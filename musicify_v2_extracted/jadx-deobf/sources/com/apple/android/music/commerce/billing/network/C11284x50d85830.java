package com.apple.android.music.commerce.billing.network;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p721jk.C19575D;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V", "x9/e1"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiOkHttpUtils$executeApiRequest$3", m24904f = "MediaApiOkHttpUtils.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C11284x50d85830 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
    final /* synthetic */ C19575D $response;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11284x50d85830(C19575D c19575d, Continuation continuation) {
        super(2, continuation);
        this.$response = c19575d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11284x50d85830(this.$response, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11284x50d85830) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        C19575D c19575d = this.$response;
        if (c19575d == null) {
            return null;
        }
        c19575d.close();
        return Unit.f64582a;
    }
}
