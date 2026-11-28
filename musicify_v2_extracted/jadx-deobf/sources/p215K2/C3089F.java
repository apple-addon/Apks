package p215K2;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: K2.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3089F extends AbstractC19983n implements InterfaceC21233l<Throwable, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3133m<Object> f10024a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3089F(C3133m<Object> c3133m) {
        super(1);
        this.f10024a = c3133m;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Throwable th2) {
        Throwable th3 = th2;
        C3133m<Object> c3133m = this.f10024a;
        if (th3 != null) {
            c3133m.f10166h.m4901b(new C3105W(th3));
        }
        if (c3133m.f10168j.isInitialized()) {
            ((InterfaceC3132l0) c3133m.f10168j.getValue()).close();
        }
        return Unit.f64582a;
    }
}
