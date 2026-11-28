package p426uj;

import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class q0 extends AbstractC6333z {
    @Override // p426uj.AbstractC6333z
    public final boolean I0() {
        return L0().I0();
    }

    @Override // p426uj.AbstractC6333z
    public final o0 K0() {
        AbstractC6333z abstractC6333zL0 = L0();
        while (abstractC6333zL0 instanceof q0) {
            abstractC6333zL0 = ((q0) abstractC6333zL0).L0();
        }
        l.e(abstractC6333zL0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        return (o0) abstractC6333zL0;
    }

    public abstract AbstractC6333z L0();

    public boolean M0() {
        return true;
    }

    @Override // p426uj.AbstractC6333z
    public final W U() {
        return L0().U();
    }

    @Override // p426uj.AbstractC6333z
    public final p288nj.l l() {
        return L0().l();
    }

    @Override // p426uj.AbstractC6333z
    public final Y n0() {
        return L0().n0();
    }

    public final String toString() {
        return M0() ? L0().toString() : "<Not computed yet>";
    }

    @Override // p426uj.AbstractC6333z
    public final List<d0> y() {
        return L0().y();
    }
}
