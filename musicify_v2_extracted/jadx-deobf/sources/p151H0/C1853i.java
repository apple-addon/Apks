package p151H0;

import ai.InterfaceC8529f;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p984z0.C25550S0;
import p984z0.InterfaceC25547Q0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: H0.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1853i {

    /* JADX INFO: renamed from: a */
    public static final Object f5991a = new Object();

    /* JADX INFO: renamed from: a */
    public static final int m3071a(int i10, int i11) {
        return i10 << (((i11 % 10) * 3) + 1);
    }

    /* JADX INFO: renamed from: b */
    public static final C1852h m3072b(InterfaceC25604n interfaceC25604n, int i10, AbstractC19983n abstractC19983n) {
        C1852h c1852h;
        interfaceC25604n.mo31800F(Integer.rotateLeft(i10, 1), f5991a);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (objMo31795A == InterfaceC25604n.a.f87992a) {
            c1852h = new C1852h(i10, abstractC19983n, true);
            interfaceC25604n.mo31830t(c1852h);
        } else {
            C19981l.m26523e(objMo31795A, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl");
            c1852h = (C1852h) objMo31795A;
            c1852h.m3068h(abstractC19983n);
        }
        interfaceC25604n.mo31807M();
        return c1852h;
    }

    /* JADX INFO: renamed from: c */
    public static final C1852h m3073c(int i10, boolean z10, InterfaceC8529f interfaceC8529f, InterfaceC25604n interfaceC25604n) {
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C1852h(i10, interfaceC8529f, z10);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        C1852h c1852h = (C1852h) objMo31795A;
        c1852h.m3068h(interfaceC8529f);
        return c1852h;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m3074d(InterfaceC25547Q0 interfaceC25547Q0, InterfaceC25547Q0 interfaceC25547Q1) {
        if (interfaceC25547Q0 == null) {
            return true;
        }
        if (!(interfaceC25547Q0 instanceof C25550S0) || !(interfaceC25547Q1 instanceof C25550S0)) {
            return false;
        }
        C25550S0 c25550s0 = (C25550S0) interfaceC25547Q0;
        return !c25550s0.m31706b() || interfaceC25547Q0.equals(interfaceC25547Q1) || C19981l.m26521c(c25550s0.f87826c, ((C25550S0) interfaceC25547Q1).f87826c);
    }
}
