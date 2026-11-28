package p920w0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: w0.I4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.SliderKt$SliderImpl$drag$1$1", m24904f = "Slider.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C23925I4 extends AbstractC18781i implements InterfaceC21238q<InterfaceC4052G, Float, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23953M4 f80064a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23925I4(C23953M4 c23953m4, Continuation<? super C23925I4> continuation) {
        super(3, continuation);
        this.f80064a = c23953m4;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(InterfaceC4052G interfaceC4052G, Float f10, Continuation<? super Unit> continuation) {
        f10.floatValue();
        return new C23925I4(this.f80064a, continuation).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws NoSuchMethodException, ClassNotFoundException {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        this.f80064a.f80175o.invoke();
        return Unit.f64582a;
    }
}
