package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.l1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.ScrollingLogic$scroll$2", m24904f = "Scrollable.kt", m24905l = {914}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4229l1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4172O0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f14259a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f14260b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4232m1 f14261c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC18781i f14262d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4229l1(C4232m1 c4232m1, InterfaceC21237p<? super InterfaceC4145B0, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super C4229l1> continuation) {
        super(2, continuation);
        this.f14261c = c4232m1;
        this.f14262d = (AbstractC18781i) interfaceC21237p;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4229l1 c4229l1 = new C4229l1(this.f14261c, this.f14262d, continuation);
        c4229l1.f14260b = obj;
        return c4229l1;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4172O0 interfaceC4172O0, Continuation<? super Unit> continuation) {
        return ((C4229l1) create(interfaceC4172O0, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f14259a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4172O0 interfaceC4172O0 = (InterfaceC4172O0) this.f14260b;
            C4232m1 c4232m1 = this.f14261c;
            c4232m1.f14278k = interfaceC4172O0;
            this.f14259a = 1;
            if (this.f14262d.invoke(c4232m1.f14279l, this) == enumC18475a) {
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
