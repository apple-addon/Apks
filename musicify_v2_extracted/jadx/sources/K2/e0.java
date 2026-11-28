package K2;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends kotlin.jvm.internal.n implements p308oi.l<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F f9982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g0<Object> f9983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ G f9984c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(F f10, g0 g0Var, G g10) {
        super(1);
        this.f9982a = f10;
        this.f9983b = g0Var;
        this.f9984c = g10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Unit invoke(Throwable th2) {
        Unit unit;
        Throwable th3 = th2;
        this.f9982a.invoke(th3);
        g0<Object> g0Var = this.f9983b;
        g0Var.f9997c.h(th3, false);
        do {
            Object objB = Pj.l.b(g0Var.f9997c.B());
            if (objB != null) {
                this.f9984c.invoke(objB, th3);
                unit = Unit.f62964a;
            } else {
                unit = null;
            }
        } while (unit != null);
        return Unit.f62964a;
    }
}
