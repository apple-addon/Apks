package p402T4;

import ai.C8541r;
import androidx.paging.AbstractC9281C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: T4.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.MulticastedPagingData$asPagingData$1", m24904f = "CachedPagingData.kt", m24905l = {51}, m24906m = "invokeSuspend")
public final class C6286E extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super AbstractC9281C<Object>>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6288G<Object> f21110a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6286E(C6288G<Object> c6288g, Continuation<? super C6286E> continuation) {
        super(2, continuation);
        this.f21110a = c6288g;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6286E(this.f21110a, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4866h<? super AbstractC9281C<Object>> interfaceC4866h, Continuation<? super Unit> continuation) {
        return ((C6286E) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        this.f21110a.getClass();
        return Unit.f64582a;
    }
}
