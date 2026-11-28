package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p419U0.C6543c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.d1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$2", m24904f = "Scrollable.kt", m24905l = {579}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4205d1 extends AbstractC18781i implements InterfaceC21237p<C6543c, Continuation<? super C6543c>, Object> {

    /* JADX INFO: renamed from: a */
    public int f14158a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ long f14159b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4196a1 f14160c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4205d1(C4196a1 c4196a1, Continuation<? super C4205d1> continuation) {
        super(2, continuation);
        this.f14160c = c4196a1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4205d1 c4205d1 = new C4205d1(this.f14160c, continuation);
        c4205d1.f14159b = ((C6543c) obj).f22019a;
        return c4205d1;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(C6543c c6543c, Continuation<? super C6543c> continuation) {
        long j10 = c6543c.f22019a;
        C4205d1 c4205d1 = new C4205d1(this.f14160c, continuation);
        c4205d1.f14159b = j10;
        return c4205d1.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f14158a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        long j10 = this.f14159b;
        C4232m1 c4232m1 = this.f14160c.f14112p0;
        this.f14158a = 1;
        Object objM6326a = C4177R0.m6326a(c4232m1, j10, this);
        return objM6326a == enumC18475a ? enumC18475a : objM6326a;
    }
}
