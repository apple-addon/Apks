package R1;

import T0.G;
import T0.J;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.F;
import p252m1.InterfaceC5477w0;
import p291o1.AbstractC5575m;
import p291o1.C5574l0;
import p291o1.InterfaceC5565h;
import p291o1.InterfaceC5572k0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n extends AbstractC5575m implements InterfaceC5572k0, InterfaceC5565h {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final J f16417Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public InterfaceC5477w0.a f16418T;

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a extends C5267k implements p308oi.p<G, G, Unit> {
        @Override // p308oi.p
        public final Unit invoke(G g10, G g11) {
            boolean zA;
            G g12 = g10;
            G g13 = g11;
            n nVar = (n) this.receiver;
            if (nVar.f14366H && (zA = g13.a()) != g12.a()) {
                if (zA) {
                    F f10 = new F();
                    C5574l0.a(nVar, new o(f10, nVar));
                    InterfaceC5477w0 interfaceC5477w0 = (InterfaceC5477w0) f10.f62969a;
                    nVar.f16418T = interfaceC5477w0 != null ? interfaceC5477w0.a() : null;
                } else {
                    InterfaceC5477w0.a aVar = nVar.f16418T;
                    if (aVar != null) {
                        aVar.release();
                    }
                    nVar.f16418T = null;
                }
            }
            return Unit.f62964a;
        }
    }

    public n() {
        J j10 = new J(0, new a(2, this, n.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0), 9);
        r2(j10);
        this.f16417Q = j10;
    }

    @Override // p291o1.InterfaceC5572k0
    public final void u0() {
        F f10 = new F();
        C5574l0.a(this, new o(f10, this));
        InterfaceC5477w0 interfaceC5477w0 = (InterfaceC5477w0) f10.f62969a;
        if (this.f16417Q.H().a()) {
            InterfaceC5477w0.a aVar = this.f16418T;
            if (aVar != null) {
                aVar.release();
            }
            this.f16418T = interfaceC5477w0 != null ? interfaceC5477w0.a() : null;
        }
    }
}
