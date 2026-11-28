package p920w0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p212K.C2974Q0;
import p212K.C2977S0;
import p212K.EnumC2970O0;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p293O.C4201c0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: w0.L4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.SliderState$drag$2", m24904f = "Slider.kt", m24905l = {2766}, m24906m = "invokeSuspend")
public final class C23946L4 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f80135a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23953M4 f80136b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ EnumC2970O0 f80137c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C4201c0 f80138d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23946L4(C23953M4 c23953m4, EnumC2970O0 enumC2970O0, C4201c0 c4201c0, Continuation continuation) {
        super(2, continuation);
        this.f80136b = c23953m4;
        this.f80137c = enumC2970O0;
        this.f80138d = c4201c0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C23946L4(this.f80136b, this.f80137c, this.f80138d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C23946L4) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f80135a;
        C23953M4 c23953m4 = this.f80136b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            c23953m4.f80174n.setValue(Boolean.TRUE);
            this.f80135a = 1;
            C4201c0 c4201c0 = this.f80138d;
            C2974Q0 c2974q0 = c23953m4.f80179s;
            c2974q0.getClass();
            if (C4054H.m6146e(new C2977S0(this.f80137c, c2974q0, c4201c0, c23953m4.f80178r, null), this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        c23953m4.f80174n.setValue(Boolean.FALSE);
        return Unit.f64582a;
    }
}
