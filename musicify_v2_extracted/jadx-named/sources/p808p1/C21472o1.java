package p808p1;

import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9129A;
import androidx.lifecycle.InterfaceC9131C;

/* JADX INFO: renamed from: p1.o1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21472o1 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.B, p1.m1] */
    /* JADX INFO: renamed from: a */
    public static final C21469n1 m28195a(final AbstractC21428a abstractC21428a, AbstractC9187u abstractC9187u) {
        if (abstractC9187u.mo12770b().compareTo(AbstractC9187u.b.DESTROYED) > 0) {
            ?? r10 = new InterfaceC9129A() { // from class: p1.m1
                @Override // androidx.lifecycle.InterfaceC9129A
                /* JADX INFO: renamed from: i */
                public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
                    if (aVar == AbstractC9187u.a.ON_DESTROY) {
                        abstractC21428a.m28173d();
                    }
                }
            };
            abstractC9187u.mo12769a(r10);
            return new C21469n1(abstractC9187u, r10);
        }
        throw new IllegalStateException(("Cannot configure " + abstractC21428a + " to disposeComposition at Lifecycle ON_DESTROY: " + abstractC9187u + "is already destroyed").toString());
    }
}
