package Z2;

import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Z2.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidgetReceiver$doUpdate$2$1", f = "GlanceAppWidgetReceiver.kt", l = {124}, m = "invokeSuspend", v = 1)
public final class C2778s0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.glance.appwidget.a f27897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f27898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f27899d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2778s0(androidx.glance.appwidget.a aVar, Context context, int i10, Continuation<? super C2778s0> continuation) {
        super(2, continuation);
        this.f27897b = aVar;
        this.f27898c = context;
        this.f27899d = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2778s0(this.f27897b, this.f27898c, this.f27899d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C2778s0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f27896a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            AbstractC2753f0 f51576c = this.f27897b.getF51574c();
            this.f27896a = 1;
            if (AbstractC2753f0.g(f51576c, this.f27898c, this.f27899d, this) == aVar) {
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
