package p418U;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p293O.InterfaceC4172O0;
import p295O1.InterfaceC4289c;
import p457W.C7341n0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: U.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.lazy.LazyListState$animateScrollToItem$2", m24904f = "LazyListState.kt", m24905l = {583}, m24906m = "invokeSuspend", m24907v = 1)
public final class C6506I extends AbstractC18781i implements InterfaceC21237p<InterfaceC4172O0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f21866a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f21867b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6509L f21868c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f21869d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6506I(C6509L c6509l, int i10, Continuation continuation) {
        super(2, continuation);
        this.f21868c = c6509l;
        this.f21869d = i10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C6506I c6506i = new C6506I(this.f21868c, this.f21869d, continuation);
        c6506i.f21867b = obj;
        return c6506i;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4172O0 interfaceC4172O0, Continuation<? super Unit> continuation) {
        return ((C6506I) create(interfaceC4172O0, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f21866a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4172O0 interfaceC4172O0 = (InterfaceC4172O0) this.f21867b;
            C6509L c6509l = this.f21868c;
            C6504G c6504g = new C6504G(interfaceC4172O0, c6509l);
            InterfaceC4289c interfaceC4289c = ((C6540z) c6509l.f21878f.getValue()).f22006i;
            this.f21866a = 1;
            if (C7341n0.m9786a(c6504g, this.f21869d, 100, interfaceC4289c, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
