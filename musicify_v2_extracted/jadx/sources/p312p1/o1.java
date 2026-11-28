package p312p1;

import androidx.lifecycle.A;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o1 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.B, p1.m1] */
    public static final n1 a(final AbstractC5643a abstractC5643a, AbstractC2922u abstractC2922u) {
        if (abstractC2922u.b().compareTo(AbstractC2922u.b.DESTROYED) > 0) {
            ?? r10 = new A() { // from class: p1.m1
                @Override // androidx.lifecycle.A
                public final void i(C c10, AbstractC2922u.a aVar) {
                    if (aVar == AbstractC2922u.a.ON_DESTROY) {
                        abstractC5643a.d();
                    }
                }
            };
            abstractC2922u.a(r10);
            return new n1(abstractC2922u, r10);
        }
        throw new IllegalStateException(("Cannot configure " + abstractC5643a + " to disposeComposition at Lifecycle ON_DESTROY: " + abstractC2922u + "is already destroyed").toString());
    }
}
