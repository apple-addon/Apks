package p215K2;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p334Pj.C4686l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: K2.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3118e0 extends AbstractC19983n implements InterfaceC21233l<Throwable, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3089F f10094a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3122g0<Object> f10095b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3090G f10096c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3118e0(C3089F c3089f, C3122g0 c3122g0, C3090G c3090g) {
        super(1);
        this.f10094a = c3089f;
        this.f10095b = c3122g0;
        this.f10096c = c3090g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Throwable th2) {
        Unit unit;
        Throwable th3 = th2;
        this.f10094a.invoke(th3);
        C3122g0<Object> c3122g0 = this.f10095b;
        c3122g0.f10109c.m6952h(th3, false);
        do {
            Object objM6973b = C4686l.m6973b(c3122g0.f10109c.mo6936B());
            if (objM6973b != null) {
                this.f10096c.invoke(objM6973b, th3);
                unit = Unit.f64582a;
            } else {
                unit = null;
            }
        } while (unit != null);
        return Unit.f64582a;
    }
}
