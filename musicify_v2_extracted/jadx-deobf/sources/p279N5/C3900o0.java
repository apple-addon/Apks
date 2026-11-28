package p279N5;

import androidx.work.AbstractC9554c;
import kotlin.Unit;
import p533Zf.InterfaceFutureC8297q;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: N5.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3900o0 implements InterfaceC21233l<Throwable, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC9554c f13262a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceFutureC8297q<Object> f13263b;

    public C3900o0(AbstractC9554c abstractC9554c, InterfaceFutureC8297q<Object> interfaceFutureC8297q) {
        this.f13262a = abstractC9554c;
        this.f13263b = interfaceFutureC8297q;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Throwable th2) {
        Throwable th3 = th2;
        if (th3 instanceof C3878d0) {
            this.f13262a.stop(((C3878d0) th3).f13190a);
        }
        this.f13263b.cancel(false);
        return Unit.f64582a;
    }
}
