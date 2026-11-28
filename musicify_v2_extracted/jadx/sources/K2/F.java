package K2;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F extends kotlin.jvm.internal.n implements p308oi.l<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1585m<Object> f9912a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(C1585m<Object> c1585m) {
        super(1);
        this.f9912a = c1585m;
    }

    @Override // p308oi.l
    public final Unit invoke(Throwable th2) {
        Throwable th3 = th2;
        C1585m<Object> c1585m = this.f9912a;
        if (th3 != null) {
            c1585m.f10054h.b(new W(th3));
        }
        if (c1585m.f10056j.isInitialized()) {
            ((l0) c1585m.f10056j.getValue()).close();
        }
        return Unit.f62964a;
    }
}
