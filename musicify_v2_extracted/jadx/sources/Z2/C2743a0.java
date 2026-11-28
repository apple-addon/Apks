package Z2;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Z2.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidget$deleted$2", f = "GlanceAppWidget.kt", l = {140}, m = "invokeSuspend", v = 1)
public final class C2743a0 extends p150gi.i implements p308oi.p<p195j3.t, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f27719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2758i f27720c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2743a0(C2758i c2758i, Continuation<? super C2743a0> continuation) {
        super(2, continuation);
        this.f27720c = c2758i;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2743a0 c2743a0 = new C2743a0(this.f27720c, continuation);
        c2743a0.f27719b = obj;
        return c2743a0;
    }

    @Override // p308oi.p
    public final Object invoke(p195j3.t tVar, Continuation<? super Unit> continuation) {
        return ((C2743a0) create(tVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f27718a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            p195j3.t tVar = (p195j3.t) this.f27719b;
            String strA = C2781u.a(this.f27720c.f27770a);
            this.f27718a = 1;
            if (tVar.a(strA) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
