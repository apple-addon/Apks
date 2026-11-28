package p402T4;

import ai.C8541r;
import androidx.paging.C9302W;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: T4.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.CachedPagingDataKt$cachedIn$4", m24904f = "CachedPagingData.kt", m24905l = {109}, m24906m = "invokeSuspend")
public final class C6325j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super C9302W<Object>>, Continuation<? super Unit>, Object> {
    public C6325j() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6325j(2, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4866h<? super C9302W<Object>> interfaceC4866h, Continuation<? super Unit> continuation) {
        return ((C6325j) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        return Unit.f64582a;
    }
}
