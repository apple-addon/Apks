package p920w0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: w0.V1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.IndicatorLineNode$update$1", m24904f = "TextField.kt", m24905l = {1537}, m24906m = "invokeSuspend")
public final class C24012V1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f80461a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23998T1 f80462b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24012V1(C23998T1 c23998t1, Continuation<? super C24012V1> continuation) {
        super(2, continuation);
        this.f80462b = c23998t1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C24012V1(this.f80462b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C24012V1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f80461a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f80461a = 1;
            if (C23998T1.m30328u2(this.f80462b, this) == enumC18475a) {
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
