package p170I;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: I.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.animation.core.Animatable$stop$2", m24904f = "Animatable.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
public final class C2101d extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2098c<Object, AbstractC2146s> f6794a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2101d(C2098c<Object, AbstractC2146s> c2098c, Continuation<? super C2101d> continuation) {
        super(1, continuation);
        this.f6794a = c2098c;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C2101d(this.f6794a, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C2101d) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C2098c.m3479b(this.f6794a);
        return Unit.f64582a;
    }
}
