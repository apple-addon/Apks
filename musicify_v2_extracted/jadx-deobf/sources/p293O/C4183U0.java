package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19961C;
import p170I.C2156v0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.U0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2", m24904f = "Scrollable.kt", m24905l = {1119}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4183U0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4145B0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f14067a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f14068b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4232m1 f14069c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f14070d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C19961C f14071e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4183U0(C4232m1 c4232m1, long j10, C19961C c19961c, Continuation<? super C4183U0> continuation) {
        super(2, continuation);
        this.f14069c = c4232m1;
        this.f14070d = j10;
        this.f14071e = c19961c;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4183U0 c4183u0 = new C4183U0(this.f14069c, this.f14070d, this.f14071e, continuation);
        c4183u0.f14068b = obj;
        return c4183u0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4145B0 interfaceC4145B0, Continuation<? super Unit> continuation) {
        return ((C4183U0) create(interfaceC4145B0, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f14067a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4145B0 interfaceC4145B0 = (InterfaceC4145B0) this.f14068b;
            C4232m1 c4232m1 = this.f14069c;
            float fM6392g = c4232m1.m6392g(this.f14070d);
            C4181T0 c4181t0 = new C4181T0(this.f14071e, c4232m1, interfaceC4145B0);
            this.f14067a = 1;
            if (C2156v0.m3533c(0.0f, fM6392g, null, c4181t0, this, 12) == enumC18475a) {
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
