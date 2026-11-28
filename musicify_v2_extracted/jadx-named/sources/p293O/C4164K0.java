package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19961C;
import p170I.C2156v0;
import p170I.InterfaceC2049E;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$2", m24904f = "ScrollExtensions.kt", m24905l = {41}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4164K0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4172O0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f13954a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f13955b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f13956c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC2049E f13957d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C19961C f13958e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4164K0(float f10, InterfaceC2049E interfaceC2049E, C19961C c19961c, Continuation continuation) {
        super(2, continuation);
        this.f13956c = f10;
        this.f13957d = interfaceC2049E;
        this.f13958e = c19961c;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4164K0 c4164k0 = new C4164K0(this.f13956c, this.f13957d, this.f13958e, continuation);
        c4164k0.f13955b = obj;
        return c4164k0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4172O0 interfaceC4172O0, Continuation<? super Unit> continuation) {
        return ((C4164K0) create(interfaceC4172O0, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f13954a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            final InterfaceC4172O0 interfaceC4172O0 = (InterfaceC4172O0) this.f13955b;
            final C19961C c19961c = this.f13958e;
            InterfaceC21237p interfaceC21237p = new InterfaceC21237p() { // from class: O.J0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    float fFloatValue = ((Float) obj2).floatValue();
                    ((Float) obj3).floatValue();
                    C19961C c19961c2 = c19961c;
                    float f10 = c19961c2.f64584a;
                    c19961c2.f64584a = interfaceC4172O0.mo6310c(fFloatValue - f10) + f10;
                    return Unit.f64582a;
                }
            };
            this.f13954a = 1;
            if (C2156v0.m3533c(0.0f, this.f13956c, this.f13957d, interfaceC21237p, this, 4) == enumC18475a) {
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
