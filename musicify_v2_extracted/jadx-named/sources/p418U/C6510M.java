package p418U;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p293O.InterfaceC4172O0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: U.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.lazy.LazyListState$scrollToItem$2", m24904f = "LazyListState.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
public final class C6510M extends AbstractC18781i implements InterfaceC21237p<InterfaceC4172O0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6509L f21903a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f21904b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f21905c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6510M(C6509L c6509l, int i10, int i11, Continuation<? super C6510M> continuation) {
        super(2, continuation);
        this.f21903a = c6509l;
        this.f21904b = i10;
        this.f21905c = i11;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6510M(this.f21903a, this.f21904b, this.f21905c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4172O0 interfaceC4172O0, Continuation<? super Unit> continuation) {
        return ((C6510M) create(interfaceC4172O0, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        this.f21903a.m8761l(this.f21904b, this.f21905c, true);
        return Unit.f64582a;
    }
}
