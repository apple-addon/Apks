package p984z0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: z0.v1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$1$1", m24904f = "ProduceState.kt", m24905l = {80}, m24906m = "invokeSuspend", m24907v = 1)
public final class C25630v1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f88112a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f88113b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21237p<InterfaceC25539M0<Object>, Continuation<? super Unit>, Object> f88114c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0<Object> f88115d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C25630v1(InterfaceC21237p<? super InterfaceC25539M0<Object>, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, InterfaceC25623t0<Object> interfaceC25623t0, Continuation<? super C25630v1> continuation) {
        super(2, continuation);
        this.f88114c = interfaceC21237p;
        this.f88115d = interfaceC25623t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C25630v1 c25630v1 = new C25630v1(this.f88114c, this.f88115d, continuation);
        c25630v1.f88113b = obj;
        return c25630v1;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C25630v1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f88112a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C25541N0 c25541n0 = new C25541N0(this.f88115d, ((InterfaceC4052G) this.f88113b).getCoroutineContext());
            this.f88112a = 1;
            if (this.f88114c.invoke(c25541n0, this) == enumC18475a) {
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
