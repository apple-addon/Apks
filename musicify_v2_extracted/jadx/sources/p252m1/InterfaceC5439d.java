package p252m1;

import O1.b;
import kotlin.jvm.internal.l;
import p291o1.AbstractC5558d0;
import p291o1.B;
import p291o1.EnumC5568i0;
import p291o1.EnumC5570j0;
import p291o1.N;

/* JADX INFO: renamed from: m1.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC5439d extends B {
    default int D1(InterfaceC5437c interfaceC5437c, InterfaceC5472u interfaceC5472u, int i10) {
        AbstractC5558d0 abstractC5558d0 = g().f14374h;
        l.d(abstractC5558d0);
        N nL1 = abstractC5558d0.l1();
        l.d(nL1);
        if (!nL1.u0()) {
            return interfaceC5472u.x(i10);
        }
        EnumC5568i0 enumC5568i0 = EnumC5568i0.Min;
        EnumC5570j0 enumC5570j0 = EnumC5570j0.Width;
        b.b(0, i10, 7);
        interfaceC5437c.getLayoutDirection();
        return O().g();
    }

    default int G(InterfaceC5437c interfaceC5437c, InterfaceC5472u interfaceC5472u, int i10) {
        AbstractC5558d0 abstractC5558d0 = g().f14374h;
        l.d(abstractC5558d0);
        N nL1 = abstractC5558d0.l1();
        l.d(nL1);
        if (!nL1.u0()) {
            return interfaceC5472u.v(i10);
        }
        EnumC5568i0 enumC5568i0 = EnumC5568i0.Min;
        EnumC5570j0 enumC5570j0 = EnumC5570j0.Width;
        b.b(0, i10, 7);
        interfaceC5437c.getLayoutDirection();
        return O().g();
    }

    default int N1(InterfaceC5437c interfaceC5437c, InterfaceC5472u interfaceC5472u, int i10) {
        AbstractC5558d0 abstractC5558d0 = g().f14374h;
        l.d(abstractC5558d0);
        N nL1 = abstractC5558d0.l1();
        l.d(nL1);
        if (!nL1.u0()) {
            return interfaceC5472u.o(i10);
        }
        EnumC5568i0 enumC5568i0 = EnumC5568i0.Min;
        EnumC5570j0 enumC5570j0 = EnumC5570j0.Width;
        b.b(i10, 0, 13);
        interfaceC5437c.getLayoutDirection();
        return O().e();
    }

    InterfaceC5436b0 O();

    default int S1(InterfaceC5437c interfaceC5437c, InterfaceC5472u interfaceC5472u, int i10) {
        AbstractC5558d0 abstractC5558d0 = g().f14374h;
        l.d(abstractC5558d0);
        N nL1 = abstractC5558d0.l1();
        l.d(nL1);
        if (!nL1.u0()) {
            return interfaceC5472u.f(i10);
        }
        EnumC5568i0 enumC5568i0 = EnumC5568i0.Min;
        EnumC5570j0 enumC5570j0 = EnumC5570j0.Width;
        b.b(i10, 0, 13);
        interfaceC5437c.getLayoutDirection();
        return O().e();
    }

    boolean l1();
}
