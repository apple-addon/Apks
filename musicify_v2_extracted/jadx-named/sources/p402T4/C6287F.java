package p402T4;

import ai.C8541r;
import androidx.paging.AbstractC9281C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: T4.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.MulticastedPagingData$asPagingData$2", m24904f = "CachedPagingData.kt", m24905l = {53}, m24906m = "invokeSuspend")
public final class C6287F extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super AbstractC9281C<Object>>, Throwable, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6288G<Object> f21111a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6287F(C6288G<Object> c6288g, Continuation<? super C6287F> continuation) {
        super(3, continuation);
        this.f21111a = c6288g;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(InterfaceC4866h<? super AbstractC9281C<Object>> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
        return new C6287F(this.f21111a, continuation).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        this.f21111a.getClass();
        return Unit.f64582a;
    }
}
