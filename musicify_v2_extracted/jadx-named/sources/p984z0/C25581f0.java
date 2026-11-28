package p984z0;

import kotlin.Unit;
import p292Nj.C4111l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: z0.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25581f0 implements InterfaceC21233l<Throwable, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C25584g0 f87934a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4111l f87935b;

    public C25581f0(C25584g0 c25584g0, C4111l c4111l) {
        this.f87934a = c25584g0;
        this.f87935b = c4111l;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Throwable th2) {
        C25584g0 c25584g0 = this.f87934a;
        Object obj = c25584g0.f87937a;
        C4111l c4111l = this.f87935b;
        synchronized (obj) {
            c25584g0.f87938b.remove(c4111l);
        }
        return Unit.f64582a;
    }
}
