package p905v0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2075R0;
import p170I.C2098c;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: v0.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material.ripple.StateLayer$handleInteraction$2", m24904f = "Ripple.kt", m24905l = {484}, m24906m = "invokeSuspend", m24907v = 1)
public final class C23620j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f78892a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23621k f78893b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2075R0 f78894c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23620j(C23621k c23621k, C2075R0 c2075r0, Continuation continuation) {
        super(2, continuation);
        this.f78893b = c23621k;
        this.f78894c = c2075r0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C23620j(this.f78893b, this.f78894c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C23620j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f78892a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C23621k c23621k = this.f78893b;
            Float f10 = new Float(0.0f);
            this.f78892a = 1;
            if (C2098c.m3480c(c23621k.f78897c, f10, this.f78894c, null, this, 12) == enumC18475a) {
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
