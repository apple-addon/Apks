package p984z0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: z0.x1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$3$1", m24904f = "ProduceState.kt", m24905l = {141}, m24906m = "invokeSuspend", m24907v = 1)
public final class C25636x1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f88127a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f88128b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21237p<InterfaceC25539M0<Object>, Continuation<? super Unit>, Object> f88129c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0<Object> f88130d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C25636x1(InterfaceC21237p<? super InterfaceC25539M0<Object>, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, InterfaceC25623t0<Object> interfaceC25623t0, Continuation<? super C25636x1> continuation) {
        super(2, continuation);
        this.f88129c = interfaceC21237p;
        this.f88130d = interfaceC25623t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C25636x1 c25636x1 = new C25636x1(this.f88129c, this.f88130d, continuation);
        c25636x1.f88128b = obj;
        return c25636x1;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C25636x1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f88127a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C25541N0 c25541n0 = new C25541N0(this.f88130d, ((InterfaceC4052G) this.f88128b).getCoroutineContext());
            this.f88127a = 1;
            if (this.f88129c.invoke(c25541n0, this) == enumC18475a) {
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
