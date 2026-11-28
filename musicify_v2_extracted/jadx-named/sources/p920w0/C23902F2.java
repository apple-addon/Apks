package p920w0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: w0.F2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$4$1", m24904f = "ModalBottomSheet.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C23902F2 extends AbstractC18781i implements InterfaceC21238q<InterfaceC4052G, Float, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ float f79933a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<Float, Unit> f79934b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C23902F2(InterfaceC21233l<? super Float, Unit> interfaceC21233l, Continuation<? super C23902F2> continuation) {
        super(3, continuation);
        this.f79934b = interfaceC21233l;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(InterfaceC4052G interfaceC4052G, Float f10, Continuation<? super Unit> continuation) {
        float fFloatValue = f10.floatValue();
        C23902F2 c23902f2 = new C23902F2(this.f79934b, continuation);
        c23902f2.f79933a = fFloatValue;
        return c23902f2.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        this.f79934b.invoke(new Float(this.f79933a));
        return Unit.f64582a;
    }
}
