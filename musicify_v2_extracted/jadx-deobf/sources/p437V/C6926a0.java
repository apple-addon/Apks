package p437V;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p293O.InterfaceC4172O0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: V.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.lazy.grid.LazyGridState$scrollToItem$2", m24904f = "LazyGridState.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
public final class C6926a0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4172O0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6924Z f23408a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f23409b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6926a0(C6924Z c6924z, int i10, Continuation continuation) {
        super(2, continuation);
        this.f23408a = c6924z;
        this.f23409b = i10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6926a0(this.f23408a, this.f23409b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4172O0 interfaceC4172O0, Continuation<? super Unit> continuation) {
        return ((C6926a0) create(interfaceC4172O0, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        this.f23408a.m9319j(this.f23409b, 0, true);
        return Unit.f64582a;
    }
}
