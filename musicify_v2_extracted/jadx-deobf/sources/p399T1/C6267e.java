package p399T1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p533Zf.InterfaceFutureC8297q;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: T1.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6267e extends AbstractC19983n implements InterfaceC21233l<Throwable, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceFutureC8297q f21051a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6267e(InterfaceFutureC8297q interfaceFutureC8297q) {
        super(1);
        this.f21051a = interfaceFutureC8297q;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Throwable th2) {
        this.f21051a.cancel(false);
        return Unit.f64582a;
    }
}
