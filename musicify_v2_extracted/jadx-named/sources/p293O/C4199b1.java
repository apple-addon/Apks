package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.b1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.ScrollableNode$onWheelScrollStopped$1", m24904f = "Scrollable.kt", m24905l = {404}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4199b1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f14130a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4196a1 f14131b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f14132c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4199b1(C4196a1 c4196a1, long j10, Continuation<? super C4199b1> continuation) {
        super(2, continuation);
        this.f14131b = c4196a1;
        this.f14132c = j10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4199b1(this.f14131b, this.f14132c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C4199b1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f14130a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4232m1 c4232m1 = this.f14131b.f14112p0;
            this.f14130a = 1;
            if (c4232m1.m6387b(this.f14132c, true, this) == enumC18475a) {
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
