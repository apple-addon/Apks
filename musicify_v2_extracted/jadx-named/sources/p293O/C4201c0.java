package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.DraggableNode$drag$2", m24904f = "Draggable.kt", m24905l = {317}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4201c0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4188X, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f14135a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f14136b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC4180T.b.a f14137c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C4204d0 f14138d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4201c0(AbstractC4180T.b.a aVar, C4204d0 c4204d0, Continuation continuation) {
        super(2, continuation);
        this.f14137c = aVar;
        this.f14138d = c4204d0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4201c0 c4201c0 = new C4201c0(this.f14137c, this.f14138d, continuation);
        c4201c0.f14136b = obj;
        return c4201c0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4188X interfaceC4188X, Continuation<? super Unit> continuation) {
        return ((C4201c0) create(interfaceC4188X, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f14135a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4198b0 c4198b0 = new C4198b0((InterfaceC4188X) this.f14136b, 0, this.f14138d);
            this.f14135a = 1;
            if (this.f14137c.invoke(c4198b0, this) == enumC18475a) {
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
