package p358R1;

import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19980k;
import p398T0.C6228J;
import p398T0.InterfaceC6225G;
import p757m1.InterfaceC20552w0;
import p786o1.AbstractC21012m;
import p786o1.C21011l0;
import p786o1.InterfaceC21002h;
import p786o1.InterfaceC21009k0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: R1.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4935n extends AbstractC21012m implements InterfaceC21009k0, InterfaceC21002h {

    /* JADX INFO: renamed from: Q */
    public final C6228J f16618Q;

    /* JADX INFO: renamed from: T */
    public InterfaceC20552w0.a f16619T;

    /* JADX INFO: renamed from: R1.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a extends C19980k implements InterfaceC21237p<InterfaceC6225G, InterfaceC6225G, Unit> {
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC6225G interfaceC6225G, InterfaceC6225G interfaceC6225G2) {
            boolean zMo8505a;
            InterfaceC6225G interfaceC6225G3 = interfaceC6225G;
            InterfaceC6225G interfaceC6225G4 = interfaceC6225G2;
            C4935n c4935n = (C4935n) this.receiver;
            if (c4935n.f14548H && (zMo8505a = interfaceC6225G4.mo8505a()) != interfaceC6225G3.mo8505a()) {
                if (zMo8505a) {
                    C19964F c19964f = new C19964F();
                    C21011l0.m27773a(c4935n, new C4936o(c19964f, c4935n));
                    InterfaceC20552w0 interfaceC20552w0 = (InterfaceC20552w0) c19964f.f64587a;
                    c4935n.f16619T = interfaceC20552w0 != null ? interfaceC20552w0.mo9778a() : null;
                } else {
                    InterfaceC20552w0.a aVar = c4935n.f16619T;
                    if (aVar != null) {
                        aVar.release();
                    }
                    c4935n.f16619T = null;
                }
            }
            return Unit.f64582a;
        }
    }

    public C4935n() {
        C6228J c6228j = new C6228J(0, new a(2, this, C4935n.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0), 9);
        m27774r2(c6228j);
        this.f16618Q = c6228j;
    }

    @Override // p786o1.InterfaceC21009k0
    /* JADX INFO: renamed from: u0 */
    public final void mo4796u0() {
        C19964F c19964f = new C19964F();
        C21011l0.m27773a(this, new C4936o(c19964f, this));
        InterfaceC20552w0 interfaceC20552w0 = (InterfaceC20552w0) c19964f.f64587a;
        if (this.f16618Q.mo8507H().mo8505a()) {
            InterfaceC20552w0.a aVar = this.f16619T;
            if (aVar != null) {
                aVar.release();
            }
            this.f16619T = interfaceC20552w0 != null ? interfaceC20552w0.mo9778a() : null;
        }
    }
}
