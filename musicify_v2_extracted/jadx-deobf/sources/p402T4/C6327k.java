package p402T4;

import ai.C8541r;
import androidx.paging.C9302W;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: T4.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.CachedPagingDataKt$cachedIn$5", m24904f = "CachedPagingData.kt", m24905l = {111}, m24906m = "invokeSuspend")
public final class C6327k extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super C9302W<Object>>, Throwable, Continuation<? super Unit>, Object> {
    @Override // p803oi.InterfaceC21238q
    public final Object invoke(InterfaceC4866h<? super C9302W<Object>> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
        return new C6327k(3, continuation).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        return Unit.f64582a;
    }
}
